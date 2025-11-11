import './App.css';
//import { BarChart } from '@mui/x-charts/BarChart';
import { useAuth0 } from "@auth0/auth0-react";
import { Button } from '@mui/material';
import DeleteIcon from '@mui/icons-material/Delete';
import SendIcon from '@mui/icons-material/Send';
import AddCircleOutlineIcon from '@mui/icons-material/AddCircleOutline';
import CasinoIcon from '@mui/icons-material/Casino';

function App() {
  const { user, isAuthenticated, loginWithRedirect, logout } = useAuth0();

  if (!isAuthenticated) return <button onClick={() => loginWithRedirect()}>Login</button>;
  return (
    <div className="page">
      <>
        <h2>Welcome to the Deck manager, {user?.name}</h2>
        <Button variant='contained' onClick={() => logout({ logoutParams: { returnTo: window.location.origin } })}>Logout</Button>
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
