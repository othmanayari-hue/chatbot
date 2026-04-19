package com.albaraka.assistant.service;

import com.albaraka.assistant.dto.BalanceAlertDto;
import com.albaraka.assistant.dto.BudgetComparisonDto;
import com.albaraka.assistant.dto.RoundUpResultDto;
import com.albaraka.assistant.dto.RoundUpSummaryDto;
import com.albaraka.assistant.models.Transaction;
import com.albaraka.assistant.models.TransactionType;
import com.albaraka.assistant.models.User;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

/**
 * Logique metier de l'assistant financier.
 */
@Service
public class FinancialLogicService {

    private static final int DAYS_IN_MONTH_APPROX = 30;

    public List<BudgetComparisonDto> compareBudgetByCategory(List<Transaction> transactions, LocalDate referenceDate) {
        YearMonthPair current = new YearMonthPair(referenceDate.getYear(), referenceDate.getMonthValue());
        YearMonthPair previous = current.previous();

        Map<String, Double> currentTotals = new HashMap<>();
        Map<String, Double> previousTotals = new HashMap<>();

        for (Transaction tx : transactions) {
            if (tx.transactionType() != TransactionType.DEBIT) {
                continue;
            }
            YearMonthPair txMonth = new YearMonthPair(tx.bookingDate().getYear(), tx.bookingDate().getMonthValue());
            if (txMonth.equals(current)) {
                currentTotals.merge(tx.category(), tx.amount(), Double::sum);
            } else if (txMonth.equals(previous)) {
                previousTotals.merge(tx.category(), tx.amount(), Double::sum);
            }
        }

        Set<String> categories = new TreeSet<>();
        categories.addAll(currentTotals.keySet());
        categories.addAll(previousTotals.keySet());

        List<BudgetComparisonDto> results = new ArrayList<>();
        for (String category : categories) {
            double currentValue = round2(currentTotals.getOrDefault(category, 0.0));
            double previousValue = round2(previousTotals.getOrDefault(category, 0.0));

            double evolution;
            if (previousValue == 0.0) {
                evolution = currentValue > 0.0 ? 100.0 : 0.0;
            } else {
                evolution = ((currentValue - previousValue) / previousValue) * 100.0;
            }

            String direction = evolution >= 0.0 ? "augmente" : "diminue";
            String message = "Cher client, vos depenses en '" + category + "' ont " + direction
                    + " de " + String.format(Locale.US, "%.1f", Math.abs(evolution)) + "% ce mois-ci.";

            results.add(new BudgetComparisonDto(
                    category,
                    previousValue,
                    currentValue,
                    round2(evolution),
                    message
            ));
        }

        return results;
    }

    public BalanceAlertDto predictBalanceRisk(User user, List<Transaction> transactions, int horizonDays) {
        List<Transaction> recurringDebits = transactions.stream()
                .filter(tx -> tx.recurring() && tx.transactionType() == TransactionType.DEBIT)
                .toList();

        double avgDailyRecurringDebits = 0.0;
        if (!recurringDebits.isEmpty()) {
            double totalRecurring = recurringDebits.stream().mapToDouble(Transaction::amount).sum();
            avgDailyRecurringDebits = totalRecurring / DAYS_IN_MONTH_APPROX;
        }

        double predicted = user.currentBalance() - (avgDailyRecurringDebits * horizonDays);
        predicted = round2(predicted);
        boolean negativeRisk = predicted < 0.0;

        String message = negativeRisk
                ? "Alerte: votre solde risque de devenir negatif dans les 7 prochains jours."
                : "Bonne nouvelle: votre solde previsionnel reste positif sur les 7 prochains jours.";

        return new BalanceAlertDto(predicted, negativeRisk, message);
    }

    public RoundUpSummaryDto calculateRoundUp(List<Transaction> transactions) {
        List<RoundUpResultDto> details = new ArrayList<>();
        double total = 0.0;

        for (Transaction tx : transactions) {
            if (tx.transactionType() != TransactionType.DEBIT) {
                continue;
            }
            double rounded = Math.ceil(tx.amount());
            double roundUp = round2(rounded - tx.amount());
            total += roundUp;
            details.add(new RoundUpResultDto(tx.transactionId(), tx.amount(), roundUp));
        }

        return new RoundUpSummaryDto(round2(total), details);
    }

    private static double round2(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    /**
     * Petite structure interne pour manipuler (annee, mois).
     */
    private record YearMonthPair(int year, int month) {
        YearMonthPair previous() {
            if (month == 1) {
                return new YearMonthPair(year - 1, 12);
            }
            return new YearMonthPair(year, month - 1);
        }
    }
}

