import './App.css';
import { useAuth } from "./hooks/useAuth";

import { useAuth0, User } from "@auth0/auth0-react";
import { useEffect } from 'react';

//import { BarChart } from '@mui/x-charts/BarChart';
import { Button } from '@mui/material';
import DeleteIcon from '@mui/icons-material/Delete';
import SendIcon from '@mui/icons-material/Send';
import AddCircleOutlineIcon from '@mui/icons-material/AddCircleOutline';
import CasinoIcon from '@mui/icons-material/Casino';

function App() {
  const { user, isAuthenticated, LoginUser, LogoutUser, isLoading } = useAuth();

  if (isLoading) return <p>Loading...</p>;

  if (!isAuthenticated) {
    return (
      <div>
        <p>You are not logged in. Please log in to continue.</p>
        <button onClick={() => LoginUser()}>Login</button>
      </div>
    );
  }

  return (
    <div className="page">
      <>
        <h2>Welcome to the Deck manager, {user?.name}</h2>
        <Button variant='contained' onClick={() => LogoutUser()}>Logout</Button>
      </>

      <>
        <p>Get a random deck to edit or start from scratch with a new deck</p>
      </>

      <div className='button-group'>

        <Button variant="contained" startIcon={<CasinoIcon />}>
          Get random deck
        </Button>
        <Button variant="contained" startIcon={<AddCircleOutlineIcon />}>
          Create new deck
        </Button>

      </div>

    </div>
  );
}

export default App;
