import './App.css';
import { useAuth } from "./hooks/useAuth";
import { useState } from 'react';

import DeckView from "./views/DeckView";
import { Frontpage } from './views/Frontpage';
import { DeckDto } from './dto/DeckDto';

function App() {
  const { user, isAuthenticated, LoginUser, LogoutUser, isLoading } = useAuth();
  const [isDeckViewActive, setDeckViewActive] = useState(false);
  const [activeDeck, setActiveDeck] = useState(null as DeckDto | null);

  if (isLoading) return <p>Loading...</p>;

  /*if (!isAuthenticated) {
    return (
      <div>
        <p>You are not logged in. Please log in to continue.</p>
        <Button onClick={() => LoginUser()}>Login</button>
      </div>
    );
  }*/ 

    function ShowDeckView(deck?: DeckDto) {
        setDeckViewActive(true);
        setActiveDeck(deck!);
    }

  if (isDeckViewActive)
    return (
      <DeckView onBack={() => setDeckViewActive(false)} deck={activeDeck!} />
    );

  return (
    <Frontpage User={user!} LogoutUser={LogoutUser} ShowDeckView={(deck) => ShowDeckView(deck)} />
  );
}

export default App;
