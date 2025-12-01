import './App.css';
import { useAuth } from "./hooks/useAuth";
//import { BarChart } from '@mui/x-charts/BarChart';
import { Button } from '@mui/material';
import { Routes, Route, useNavigate } from 'react-router-dom';

import DeckPage from './views/DeckPage';
import { Frontpage } from './views/Frontpage';
import { Front } from './Components/Front';


function App() {
  const { user, isAuthenticated, LoginUser, LogoutUser, isLoading } = useAuth();

  // Auth0 loading..
  if (isLoading) return <p>Loading...</p>;

  if (!isAuthenticated) return(
  <div className="page-content">
      <Front />
      <p>You are not logged in. Please log in to continue.</p>
      <Button variant="contained" onClick={() => LoginUser()}>Login</Button>
    </div>
  );

  return (
    <Routes>
      <Route path="/" element={<Frontpage />} />
      <Route path="/deck" element={<DeckPage />} />
    </Routes>
  );
}

export default App;