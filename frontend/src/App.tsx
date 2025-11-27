import './App.css';
import { useAuth } from "./hooks/useAuth";
import { useState } from 'react';

import DeckView from "./DeckView";

import { Button } from '@mui/material';
import AddCircleOutlineIcon from '@mui/icons-material/AddCircleOutline';
import CasinoIcon from '@mui/icons-material/Casino';

function App() {
  const { user, isAuthenticated, LoginUser, LogoutUser, isLoading } = useAuth();
  const [isDeckViewActive, setDeckViewActive] = useState(false);

  if (isLoading) return <p>Loading...</p>;

  /*if (!isAuthenticated) {
    return (
      <div>
        <p>You are not logged in. Please log in to continue.</p>
        <Button onClick={() => LoginUser()}>Login</button>
      </div>
    );
  }*/ 

  if (isDeckViewActive)
    return (
      <DeckView onBack={() => setDeckViewActive(false)} />
    );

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

        <Button variant="contained" startIcon={<CasinoIcon />} onClick={() => setDeckViewActive(true)}>
          Get random deck
        </Button>
        <Button variant="contained" startIcon={<AddCircleOutlineIcon />} onClick={() => setDeckViewActive(true)}>
          Create new deck
        </Button>

      </div>

    </div>
  );
}

export default App;
