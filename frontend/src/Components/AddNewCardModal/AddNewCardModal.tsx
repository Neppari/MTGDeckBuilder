import { Dialog, } from '@base-ui-components/react/dialog';
import './AddNewCardModal.css';
import AddIcon from '@mui/icons-material/Add';
import SearchIcon from '@mui/icons-material/Search';
import TextField from '@mui/material/TextField';
import { Button, } from '@mui/material';
import CloseIcon from '@mui/icons-material/Close';
import Autocomplete from '@mui/material/Autocomplete';
import { useEffect, useState } from 'react';
import { CardDto } from '../../dto/CardDto';

interface AddNewCardModalProps {
    open: boolean;
    onClose: () => void;
    onAddCard: (card: CardDto) => void;
}

export default function AddNewCardModal({ open, onClose, onAddCard }: AddNewCardModalProps) {

    const [card, setCard] = useState<CardDto>();
    const [inputValue, setInputValue] = useState('');
    const [showResults, setShowResults] = useState(false);

    async function loadCard(SearchWord: string) {
        const resp = await fetch("http://localhost:8080/api/cards/named?exact=" + encodeURIComponent(SearchWord));
        if (!resp.ok) {
            setCard(undefined);
        }
        else {
            const data = await resp.json();
            setCard(data);
        }
    }
 
    async function AddCardToDeck(card: CardDto | undefined) {
        if (!card) return;
        onAddCard(card);
    }

    const examples = [
        { label: "Aang's Defense" },
        { label: "A-Ellywick Tumblestrum" },
        { label: 'Ajani, Adversary of Tyrants' }
    ];

    return (
        <Dialog.Root open={open} onOpenChange={(open) => { if (!open) onClose(); }}>
            <Dialog.Portal>
                <Dialog.Backdrop className={'Backdrop'} />
                <Dialog.Popup className={'Popup'}>
                    <div className='Heading-texts'>
                        <Dialog.Title className={'Title'}>Add Card to Deck
                            <Dialog.Close className={'close-dialog-icon'} onClick={onClose}>
                                <CloseIcon></CloseIcon>
                            </Dialog.Close>
                        </Dialog.Title>
                        <Dialog.Description className={'Description'}>
                            Search for a card by name and add it to your deck
                        </Dialog.Description>
                    </div>
                    {/* Scryfall link above card name field */}
                    <div className="scryfall-link-container">
                        <a href="https://scryfall.com/sets" target="_blank" rel="noopener noreferrer">Browse sets on Scryfall</a>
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
                        {showResults && card ? (
                            <div className="card-result-flex">
                                <img src={card?.image_uris?.normal || ''} alt="Card image" className='card-model-image' />
                                {/* Card stats on the right side */}
                                <div className="card-stats-container">
                                    <h3>{card.name}</h3>
                                    <div><strong>Mana Cost:</strong> {card.mana_cost}</div>
                                    <div><strong>Type:</strong> {card.type_line}</div>
                                    <div><strong>Set:</strong> {card.set_name}</div>
                                    {card.oracle_text && <div className="card-oracle-text"><strong>Text:</strong> {card.oracle_text}</div>}
                                </div>
                            </div>
                        ) : null}
                    </div>
                    <div className={'Actions'}>
                        <Dialog.Close className={'close-dialog-button'} onClick={onClose}>Cancel</Dialog.Close>
                        <Button
                            variant="contained"
                            disabled={card === undefined}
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
