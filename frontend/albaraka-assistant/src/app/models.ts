export interface BudgetComparison {
  category: string;
  previousMonthTotal: number;
  currentMonthTotal: number;
  evolutionPercent: number;
  message: string;
}

export interface BalanceAlert {
  predictedBalanceIn7Days: number;
  negativeRisk: boolean;
  message: string;
}

export interface RoundUpDetail {
  transactionId: number;
  transactionAmount: number;
  roundUpAmount: number;
}

export interface RoundUpSummary {
  totalRoundUp: number;
  details: RoundUpDetail[];
}
