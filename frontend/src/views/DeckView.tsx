import React from 'react';
import Chart from "../Components/Charts/Charts"

import { Button } from '@mui/material';

function DeckView({ onBack }: { onBack: () => void }) {

    return (
        <div>
            <Button onClick={onBack}>Back to main view</Button>
            <Chart />
        </div>
    );
}

export default DeckView;