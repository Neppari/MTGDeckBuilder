import React from 'react';
import logo from './logo.svg';
import './App.css';
import { BarChart } from '@mui/x-charts/BarChart';
import { useAuth0 } from "@auth0/auth0-react";

function App() {
  const { user, isAuthenticated, loginWithRedirect, logout } = useAuth0();

  if (!isAuthenticated) return <button onClick={() => loginWithRedirect()}>Login</button>;
  return (
    <>
      <>
        <h2>Welcome, {user?.name}</h2>
        <button onClick={() => logout({ logoutParams: { returnTo: window.location.origin } })}>Logout</button>
      </>
      <BarChart
        xAxis={[
          {
            id: 'barCategories',
            data: ['bar A', 'bar B', 'bar C'],
          },
        ]}
        series={[
          {
            data: [2, 5, 3],
          },
        ]}
        height={300}
      />
    </>
  );
}

export default App;
