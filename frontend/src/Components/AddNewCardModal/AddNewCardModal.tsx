import { Dialog, DialogPopup } from '@base-ui-components/react/dialog';
import './AddNewCardModal.css';
import AddIcon from '@mui/icons-material/Add';
import SearchIcon from '@mui/icons-material/Search';
import TextField from '@mui/material/TextField';
import { Button } from '@mui/material';
import CloseIcon from '@mui/icons-material/Close';
import Autocomplete from '@mui/material/Autocomplete';
import { useState } from 'react';

function AddNewCardModal() {

    const [card, setCard] = useState<any>(null);
    const [inputValue, setInputValue] = useState('');
    const [showResults, setShowResults] = useState(false);

    // Tää haku clientistä sittenku saadaan toimimaan
    async function loadCard(SearchWord: string) {
        console.log("Trying to fetch with value: " + SearchWord);
        const resp = await fetch("http://localhost:8081/api/cards/named?exact=" + encodeURIComponent(SearchWord));
        if (!resp.ok) {
            setCard(null)
        }
        else {
            const data = await resp.json();
            setCard(data);
        }
    }

    async function AddCardToDeck(card: any) {
        console.log('Card: ' + card.name + ' is added to deck')
        //Functionality to add card to the user's deck
    }

    const examples = [
        { label: "Aang's Defense" },
        { label: "A-Ellywick Tumblestrum" },
        { label: 'Ajani, Adversary of Tyrants' },
        { label: 'Rokan Antti' },
        { label: 'Tikkakosken mannekiini' },
        { label: "Sotamies Susi", },
        { label: 'Lahtinen ja konekivääri' }
    ];

    return (
        <Dialog.Root>
            <Dialog.Trigger className={'dialog-trigger'}>
                <AddIcon className={'AddIcon'} /> Add Cards
            </Dialog.Trigger>
            <Dialog.Portal>
                <Dialog.Backdrop className={'Backdrop'} />
                <Dialog.Popup className={'Popup'}>
                    <div className='Heading-texts'>
                        <Dialog.Title className={'Title'}>Add Card to Deck
                            <Dialog.Close className={'close-dialog-icon'}>
                                <CloseIcon></CloseIcon>
                            </Dialog.Close>
                        </Dialog.Title>
                        <Dialog.Description className={'Description'}>
                            Search for a card by name and add it to your deck
                        </Dialog.Description>
                    </div>
                    <div className='input-and-search-button'>
                        <Autocomplete
                            freeSolo
                            disablePortal
                            inputValue={inputValue}
                            onInputChange={(event, newInputValue) => {
                                setInputValue(newInputValue);
                            }}
                            options={examples}
                            renderInput={(params) => <TextField {...params} label="Card Name" />}
                            size='small'
                            className={'autocomplete'}
                        />
                        <Button
                            variant="contained"
                            size='small'
                            sx={{ textTransform: 'capitalize' }}
                            onClick={() => { loadCard(inputValue); setShowResults(true) }}
                        ><SearchIcon className='search-icon' /> Search
                        </Button>
                    </div>
                    <div className='results-container'>
                        {showResults ? (
                            <>
                                <img src={card?.image_uris?.normal ? card.image_uris.normal : null} alt="Card image" className='card-model-image' />
                                <Button
                                    variant='outlined'
                                    size='small'
                                    sx={{ textTransform: 'capitalize' }}
                                    onClick={() => { setShowResults(false); setCard(null); }}
                                >Hide
                                </Button>
                            </>
                        ) : null}
                    </div>
                    <div className={'Actions'}>
                        <Dialog.Close className={'close-dialog-button'}>Cancel</Dialog.Close>
                        <Button
                            variant="contained"
                            disabled={card == null}
                            onClick={() => { AddCardToDeck(card); }}
                            size='small'
                            sx={{ textTransform: 'capitalize' }}
                        >Add Card
                        </Button>
                    </div>
                </Dialog.Popup>
            </Dialog.Portal>
        </Dialog.Root>
    );
}

export default AddNewCardModal;
