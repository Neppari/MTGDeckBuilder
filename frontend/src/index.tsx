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
const domain : string = "dev-40b57ggv2va488vi.us.auth0.com";
const clientId : string = "9BYw8qxhorXhGIp9Zlbpi7KnvcoQ728t";

const useBackend = true;
const useBackendRedirect = true;

let backendRedirectUrl = useBackendRedirect ? `${serverUrl}/api/login?redirect=${window.location.origin}` : `${serverUrl}/api/login`;
let redirectUri = useBackend ? backendRedirectUrl : window.location.origin;

root.render(
  <React.StrictMode>
    <Auth0Provider
      domain={domain}
      clientId={clientId}
      authorizationParams={{
        redirect_uri: window.location.origin // redirectUri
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
