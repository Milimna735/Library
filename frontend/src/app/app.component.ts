import { Component } from '@angular/core';

@Component({
  selector: 'app-root',
  template: `
    <div class="app-container">
      <header class="app-header">
        <h1>Employee Management System</h1>
        <nav>
          <a routerLink="/books" routerLinkActive="active">Books</a>
          <a routerLink="/employees" routerLinkActive="active">Employees</a>
        </nav>
      </header>
      <main class="app-main">
        <router-outlet></router-outlet>
      </main>
    </div>
  `,
  styles: [`
    .app-container {
      min-height: 100vh;
      display: flex;
      flex-direction: column;
    }
    
    .app-header {
      background-color: #2c3e50;
      color: white;
      padding: 1rem 2rem;
      box-shadow: 0 2px 4px rgba(0,0,0,0.1);
    }
    
    .app-header h1 {
      margin: 0 0 1rem 0;
      font-size: 1.8rem;
    }
    
    .app-header nav {
      display: flex;
      gap: 2rem;
    }
    
    .app-header nav a {
      color: white;
      text-decoration: none;
      padding: 0.5rem 1rem;
      border-radius: 4px;
      transition: background-color 0.3s;
    }
    
    .app-header nav a:hover,
    .app-header nav a.active {
      background-color: #34495e;
    }
    
    .app-main {
      flex: 1;
      padding: 2rem;
      background-color: #f8f9fa;
    }
  `]
})
export class AppComponent {
  title = 'Employee Management System';
}






