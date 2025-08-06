import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ChangeDetectorRef } from '@angular/core';
import { FormsModule } from '@angular/forms';

import { WebsocketService } from '../../service/websocket.service';
import { TradeMessage } from '../../model/trade-message';

@Component({
  standalone: true,
  selector: 'app-trade-board',
  imports: [CommonModule, FormsModule],
  templateUrl: './trade-board.html',
  styleUrl: './trade-board.scss'
})
export class TradeBoardComponent {

  fix = '';
  messages: TradeMessage[] = [];
  connected = false;

constructor(private wsService: WebsocketService, private cdr:ChangeDetectorRef) {
    this.wsService.getMessages().subscribe((msgs) => {
      console.log('Received msgs:', msgs);
      const sorted = [...msgs].sort((a, b) => a.account.localeCompare(b.account));

      this.messages = sorted;//[...msgs];
      this.cdr.markForCheck();
    });
    this.wsService.isConnected().subscribe((status) => {
      this.connected = status;
      this.cdr.markForCheck();
    });
  }

  connect(): void {
    this.wsService.connect();
  }

  disconnect(): void {
    this.wsService.disconnect();
  }

  send(): void {
    if (this.fix) {
      this.wsService.sendFixMessage(this.fix);
      // this.fix = '';
    }
  }

}
