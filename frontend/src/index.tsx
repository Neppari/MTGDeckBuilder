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

const domain : string = "dev-40b57ggv2va488vi.us.auth0.com";
const clientId : string = "9BYw8qxhorXhGIp9Zlbpi7KnvcoQ728t";
// TODO: Configure a dedicated Auth0 API audience for the BFF and put its identifier here.
// Example: const audience = "https://deckmanager-bff-api";

root.render(
  <React.StrictMode>
    <Auth0Provider
      domain={domain}
      clientId={clientId}
      authorizationParams={{
        redirect_uri: window.location.origin, // redirectUri
        // TODO: Once an Auth0 API is configured, set its audience here so access tokens are issued for the BFF.
        // audience,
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
