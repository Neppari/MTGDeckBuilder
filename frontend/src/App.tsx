import './App.css';
//import { BarChart } from '@mui/x-charts/BarChart';
import { useAuth0 } from "@auth0/auth0-react";
import { Button } from '@mui/material';
import DeleteIcon from '@mui/icons-material/Delete';
import SendIcon from '@mui/icons-material/Send';
import AddCircleOutlineIcon from '@mui/icons-material/AddCircleOutline';
import CasinoIcon from '@mui/icons-material/Casino';
import { useState } from 'react';
import DeckPage from './DeckPage';
import { DEFAULT_CARDS } from './data/cards';
import type { Card } from './data/cards';
import { Routes, Route, useNavigate } from 'react-router-dom';


function App() {
  const { user, isAuthenticated, loginWithRedirect, logout } = useAuth0();
  const [cards, setCards] = useState<Card[]>([]);
  const navigate = useNavigate();

  const handleGetRandomDeck = () => {
    // Shuffle and get random subset of cards
    const shuffled = [...DEFAULT_CARDS].sort(() => Math.random() - 0.5);
    const randomCount = Math.floor(Math.random() * 3) + 3; // Get 3-5 random cards
    setCards(shuffled.slice(0, randomCount));
    navigate('/deck');
  };

  const handleBack = () => {
    navigate('/');
  };

  const handleDeleteDeck = () => {
    // For now behave the same as back (clear cards and go home)
    setCards([]);
    navigate('/');
  };

  //if (!isAuthenticated) return <button onClick={() => loginWithRedirect()}>Login</button>;

  return (
    <Routes>
      <Route path="/" element={(
        <div className="page">
          <>
            <h2>Welcome to the Deck manager, {user?.name}</h2>
            <Button variant='contained' onClick={() => logout({ logoutParams: { returnTo: window.location.origin } })}>Logout</Button>
          </>

          <>
            <p>Get a random deck to edit or start from scratch with a new deck</p>
          </>

          <div className='button-group'>

            <Button variant="contained" startIcon={<CasinoIcon />} onClick={handleGetRandomDeck}>
              Get random deck
            </Button>
            <Button variant="contained" startIcon={<AddCircleOutlineIcon />}>
              Create new deck
            </Button>

          </div>
        </div>
      )} />

      <Route path="/deck" element={(
        <DeckPage cards={cards} onBack={handleBack} onDelete={handleDeleteDeck} />
      )} />
    </Routes>
  );
}

export default App;