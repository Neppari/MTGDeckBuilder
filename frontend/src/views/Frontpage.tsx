import { Button } from '@mui/material';
import AddIcon from '@mui/icons-material/Add';
import LayersOutlinedIcon from '@mui/icons-material/LayersOutlined';

type FrontpageProps = {
  User: any;
  LogoutUser: () => void;
  ShowDeckView: (deck?: { id: number; name: string }) => void;
};

export function Frontpage({ User, LogoutUser, ShowDeckView }: FrontpageProps) {

    const [decks, setDecks] = React.useState<{ id: number; name: string }[]>([]);

    React.useEffect(() => {
      async function fetchDecks() {
        if (User?.sub) {
          try {
            const response = await import("../api/decks");
            const result = await response.getUserDecks(User.sub);
            // Adjust if API response shape differs
            setDecks(result.data ?? []);
          } catch (error) {
            setDecks([]);
          }
        }
      }
      fetchDecks();
    }, [User?.sub]);

    return (
      <div className="page">
        <>
          <h2>Welcome to the Deck manager, {User?.name}</h2>
          <Button variant='contained' onClick={() => LogoutUser()}>Logout</Button>
        </>

        <>
          <p>Get a random deck to edit or start from scratch with a new deck</p>
        </>

        <div className='button-group'>
          <Button variant="contained" startIcon={<LayersOutlinedIcon />} onClick={() => ShowDeckView()}>
            Get random deck
          </Button>
          <Button variant="contained" startIcon={<AddIcon />} onClick={() => ShowDeckView()}>
            Create new deck
          </Button>
        </div>

        <div className='cards'>
          {/* Responsive grid for decks */}
          <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(220px, 1fr))', gap: '1rem' }}>
            {decks.map((deck, idx) => (
              <div key={deck.id ?? idx}
                   style={{ border: '1px solid #ccc', borderRadius: '8px', padding: '1rem', background: '#fff', cursor: 'pointer' }}
                   onClick={() => ShowDeckView(deck)}>
                {/* Render deck content here. Replace with your Deck component if needed. */}
                <h3>{deck.name ?? 'Deck'}</h3>
              </div>
            ))}
          </div>
        </div>
      </div>
    );
}