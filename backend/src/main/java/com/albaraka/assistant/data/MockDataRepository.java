package com.albaraka.assistant.data;

import com.albaraka.assistant.models.Transaction;
import com.albaraka.assistant.models.TransactionType;
import com.albaraka.assistant.models.User;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * Donnees mockees en memoire (MVP).
 */
@Repository
public class MockDataRepository {

    private final User mockUser = new User(
            1L,
            "Ahmed Benali",
            "DZ89 1234 5678 9000 0000 1122 33",
            1250.75
    );

    private final List<Transaction> mockTransactions = List.of(
            // Mois precedent
            new Transaction(
                    1L, 1L, 220.00, "Restaurants", TransactionType.DEBIT,
                    LocalDate.of(2026, 3, 5), false, "Restaurants divers"
            ),
            new Transaction(
                    2L, 1L, 180.00, "Courses", TransactionType.DEBIT,
                    LocalDate.of(2026, 3, 8), false, "Supermarche mensuel"
            ),
            new Transaction(
                    3L, 1L, 95.00, "Transport", TransactionType.DEBIT,
                    LocalDate.of(2026, 3, 12), false, "Carburant"
            ),
            // Mois courant
            new Transaction(
                    4L, 1L, 253.00, "Restaurants", TransactionType.DEBIT,
                    LocalDate.of(2026, 4, 6), false, "Restaurants divers"
            ),
            new Transaction(
                    5L, 1L, 195.00, "Courses", TransactionType.DEBIT,
                    LocalDate.of(2026, 4, 9), false, "Supermarche mensuel"
            ),
            new Transaction(
                    6L, 1L, 87.50, "Transport", TransactionType.DEBIT,
                    LocalDate.of(2026, 4, 11), false, "Carburant"
            ),
            // Revenus et prelevements recurrents
            new Transaction(
                    7L, 1L, 2100.00, "Salaire", TransactionType.CREDIT,
                    LocalDate.of(2026, 4, 1), true, "Salaire mensuel"
            ),
            new Transaction(
                    8L, 1L, 420.00, "Loyer", TransactionType.DEBIT,
                    LocalDate.of(2026, 4, 3), true, "Prelevement loyer"
            ),
            new Transaction(
                    9L, 1L, 130.00, "Credit Auto", TransactionType.DEBIT,
                    LocalDate.of(2026, 4, 7), true, "Mensualite credit auto"
            ),
            new Transaction(
                    10L, 1L, 65.00, "Internet", TransactionType.DEBIT,
                    LocalDate.of(2026, 4, 10), true, "Abonnement internet"
            )
    );

    public User getMockUser() {
        return mockUser;
    }

    public List<Transaction> getMockTransactions() {
        return mockTransactions;
    }
}

