import React from 'react';
import logo from './logo.svg';
import './App.css';
import { useAuth0 } from "@auth0/auth0-react";

function App() {
  const { user, isAuthenticated, loginWithRedirect, logout } = useAuth0();

  if (!isAuthenticated) return <button onClick={() => loginWithRedirect()}>Login</button>;
  return (
    <>
      <h2>Welcome, {user?.name}</h2>
      <button onClick={() => logout({ logoutParams: { returnTo: window.location.origin } })}>Logout</button>
    </>
  );
}

export default App;
