import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { FormsModule } from '@angular/forms';


import { TradeBoardComponent } from './component/trade-board/trade-board';


@Component({
  selector: 'app-root',
  imports: [RouterOutlet,FormsModule,
    TradeBoardComponent
  ],
  templateUrl: './app.html',
  styleUrl: './app.scss'
})
export class App {
  protected readonly title = signal('scotia-web');
}
