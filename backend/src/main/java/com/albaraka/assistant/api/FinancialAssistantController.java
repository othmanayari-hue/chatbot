package com.albaraka.assistant.api;

import com.albaraka.assistant.data.MockDataRepository;
import com.albaraka.assistant.dto.BalanceAlertDto;
import com.albaraka.assistant.dto.BudgetComparisonDto;
import com.albaraka.assistant.dto.RoundUpSummaryDto;
import com.albaraka.assistant.models.User;
import com.albaraka.assistant.service.FinancialLogicService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * Endpoints REST du MVP.
 */
@RestController
@RequestMapping
public class FinancialAssistantController {

    private final MockDataRepository dataRepository;
    private final FinancialLogicService logicService;

    public FinancialAssistantController(MockDataRepository dataRepository, FinancialLogicService logicService) {
        this.dataRepository = dataRepository;
        this.logicService = logicService;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "ok");
    }

    @GetMapping("/api/user")
    public User getUser() {
        return dataRepository.getMockUser();
    }

    @GetMapping("/api/budget-analysis")
    public List<BudgetComparisonDto> budgetAnalysis() {
        return logicService.compareBudgetByCategory(dataRepository.getMockTransactions(), LocalDate.now());
    }

    @GetMapping("/api/balance-alert")
    public BalanceAlertDto balanceAlert() {
        return logicService.predictBalanceRisk(dataRepository.getMockUser(), dataRepository.getMockTransactions(), 7);
    }

    @GetMapping("/api/round-up")
    public RoundUpSummaryDto roundUp() {
        return logicService.calculateRoundUp(dataRepository.getMockTransactions());
    }
}

