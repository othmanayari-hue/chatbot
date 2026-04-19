import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService } from './api.service';

interface ChatMessage {
  role: 'bot' | 'user';
  content: string;
}

@Component({
  selector: 'app-root',
  imports: [CommonModule, FormsModule],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  userInput = '';
  isLoading = false;
  messages: ChatMessage[] = [
    {
      role: 'bot',
      content:
        "Bonjour, je suis votre assistant alBaraka. Ecrivez votre demande (budget, solde, round-up)."
    }
  ];

  constructor(private readonly apiService: ApiService) {}

  onBudgetAnalysisClick(): void {
    this.addMessage('user', 'Analyse de budget');
    this.handleBudgetIntent();
  }

  onBalanceAlertClick(): void {
    this.addMessage('user', 'Alerte de solde');
    this.handleBalanceIntent();
  }

  onRoundUpClick(): void {
    this.addMessage('user', 'Simulation round-up');
    this.handleRoundUpIntent();
  }

  onSendMessage(): void {
    const input = this.userInput.trim();
    if (!input || this.isLoading) {
      return;
    }

    this.addMessage('user', input);
    this.userInput = '';
    const intent = this.detectIntent(input);

    if (intent === 'budget') {
      this.handleBudgetIntent();
      return;
    }
    if (intent === 'balance') {
      this.handleBalanceIntent();
      return;
    }
    if (intent === 'roundup') {
      this.handleRoundUpIntent();
      return;
    }

    this.addMessage(
      'bot',
      "Je n'ai pas reconnu votre demande. Essayez: 'analyse budget', 'alerte solde' ou 'round-up'."
    );
  }

  private handleBudgetIntent(): void {
    this.isLoading = true;
    this.apiService.getBudgetAnalysis().subscribe({
      next: (data) => {
        if (data.length === 0) {
          this.addMessage('bot', 'Aucune transaction disponible pour comparer votre budget.');
          return;
        }
        data.forEach((item) => this.addMessage('bot', item.message));
      },
      error: () => this.addMessage('bot', 'Erreur API budget. Veuillez reessayer.'),
      complete: () => {
        this.isLoading = false;
      }
    });
  }

  private handleBalanceIntent(): void {
    this.isLoading = true;
    this.apiService.getBalanceAlert().subscribe({
      next: (data) => {
        this.addMessage(
          'bot',
          `${data.message} Solde previsionnel: ${data.predictedBalanceIn7Days.toFixed(2)} EUR.`
        );
      },
      error: () => this.addMessage('bot', 'Erreur API solde. Veuillez reessayer.'),
      complete: () => {
        this.isLoading = false;
      }
    });
  }

  private handleRoundUpIntent(): void {
    this.isLoading = true;
    this.apiService.getRoundUp().subscribe({
      next: (data) => {
        this.addMessage(
          'bot',
          `Votre epargne automatique potentielle est de ${data.totalRoundUp.toFixed(2)} EUR.`
        );
      },
      error: () => this.addMessage('bot', 'Erreur API round-up. Veuillez reessayer.'),
      complete: () => {
        this.isLoading = false;
      }
    });
  }

  private detectIntent(input: string): 'budget' | 'balance' | 'roundup' | 'unknown' {
    const normalized = this.normalize(input);

    const hasBudget =
      normalized.includes('budget') ||
      normalized.includes('depense') ||
      normalized.includes('restaurant') ||
      normalized.includes('categorie');
    if (hasBudget) {
      return 'budget';
    }

    const hasBalance =
      normalized.includes('solde') ||
      normalized.includes('negatif') ||
      normalized.includes('alerte');
    if (hasBalance) {
      return 'balance';
    }

    const hasRoundUp =
      normalized.includes('roundup') ||
      normalized.includes('round up') ||
      normalized.includes('arrondi') ||
      normalized.includes('epargne');
    if (hasRoundUp) {
      return 'roundup';
    }

    return 'unknown';
  }

  private normalize(input: string): string {
    return input
      .toLowerCase()
      .normalize('NFD')
      .replace(/[\u0300-\u036f]/g, '');
  }

  private addMessage(role: 'bot' | 'user', content: string): void {
    this.messages = [...this.messages, { role, content }];
  }
}
