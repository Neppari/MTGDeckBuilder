import React from 'react';
import ReactDOM from 'react-dom/client';
import './index.css';
import App from './App';
import { BrowserRouter } from 'react-router-dom';
import reportWebVitals from './reportWebVitals';
import { Auth0Provider } from '@auth0/auth0-react';

const root = ReactDOM.createRoot(
  document.getElementById('root') as HTMLElement
);

const serverUrl = "http://localhost:8080";

root.render(
  <React.StrictMode>
    <Auth0Provider
      domain="dev-40b57ggv2va488vi.us.auth0.com"
      clientId="9BYw8qxhorXhGIp9Zlbpi7KnvcoQ728t"
      authorizationParams={{
        redirect_uri: `${serverUrl}/api/login?redirect=${window.location.origin}`
      }}
    >
      <BrowserRouter>
        <App />
      </BrowserRouter>
    </Auth0Provider>
  </React.StrictMode>
);

// If you want to start measuring performance in your app, pass a function
// to log results (for example: reportWebVitals(console.log))
// or send to an analytics endpoint. Learn more: https://bit.ly/CRA-vitals
reportWebVitals();
