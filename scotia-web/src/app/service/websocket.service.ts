import { Injectable } from '@angular/core';
import * as Stomp from '@stomp/stompjs';
import { Client, IMessage } from '@stomp/stompjs';
import { BehaviorSubject, Observable } from 'rxjs';
import { TradeMessage } from '../model/trade-message';

@Injectable({
  providedIn: 'root'
})
export class WebsocketService {
  private client: Client;
  private connected$ = new BehaviorSubject<boolean>(false);
  private messages$ = new BehaviorSubject<TradeMessage[]>([]);

  constructor() {
    this.client = new Stomp.Client({
      brokerURL: 'ws://localhost:8080/gs-guide-websocket',
      reconnectDelay: 5000,
      debug: (str) => console.log(str),
    });

    this.client.onConnect = (frame) => {
      console.log('Connected: ', frame);
      this.connected$.next(true);

      this.client.subscribe('/topic/trades', (message: IMessage) => {
        // const content = JSON.parse(message.body).content;
        const content : TradeMessage = JSON.parse(message.body);
        this.addMessage(content);
      });
    };

    this.client.onWebSocketError = (error) => {
      console.error('WebSocket error', error);
    };

    this.client.onStompError = (frame) => {
      console.error('Broker reported error: ', frame.headers['message']);
      console.error('Additional details: ', frame.body);
    };
  }

  public connect(): void {    
    this.client.activate();
  }

  public disconnect(): void {
    this.client.deactivate();
    this.connected$.next(false);
    console.log('Disconnected');
  }

  public sendFixMessage(fix: string): void {    
    this.client.publish({
      destination: '/app/fix',
      // body: JSON.stringify({ fix })
      body: fix
    });
  }

  private addMessage(message: TradeMessage): void {
    const now = new Date().toISOString();
    const updatedMessage = { ...message, lastUpdated: now };

    const currentMessages = this.messages$.value;
    this.messages$.next([...currentMessages, updatedMessage]);
  }

  public getMessages(): Observable<TradeMessage[]> {
    return this.messages$.asObservable();
  }

  public isConnected(): Observable<boolean> {
    return this.connected$.asObservable();
  }
}