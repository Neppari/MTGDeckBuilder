import './App.css';
import { useAuth } from "./hooks/useAuth";
//import { BarChart } from '@mui/x-charts/BarChart';
import { Button } from '@mui/material';
import { Routes, Route, useNavigate } from 'react-router-dom';

import DeckPage from './views/DeckPage';
import { Frontpage } from './views/Frontpage';


function App() {
  const { user, isAuthenticated, LoginUser, LogoutUser, isLoading } = useAuth();

  // Auth0 loading..
  if (isLoading) return <p>Loading...</p>;

  /*if (!isAuthenticated) return(
    <div style={{ padding: 20 }}>
      <p>You are not logged in. Please log in to continue.</p>
      <Button variant="contained" onClick={() => LoginUser()}>Login</Button>
    </div>
  );*/

  return (
    <Routes>
      <Route path="/" element={<Frontpage />} />
      <Route path="/deck" element={<DeckPage />} />
    </Routes>
  );
}

export default App;