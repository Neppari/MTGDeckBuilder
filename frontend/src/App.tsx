import './App.css';
import { useAuth } from "./hooks/useAuth";
import { useState } from 'react';

import DeckView from "./views/DeckView";
import { Frontpage } from './views/Frontpage';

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
    <Frontpage User={user!} LogoutUser={LogoutUser} ShowDeckView={() => setDeckViewActive(true)} />
  );
}

export default App;
