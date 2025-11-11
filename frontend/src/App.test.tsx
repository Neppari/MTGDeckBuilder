import React from 'react';
import { render, screen } from '@testing-library/react';
import App from './App';
import { Button } from '@mui/material';

test('renders logout link', () => {
  render(<App />);
  const button = screen.getByLabelText('Logout');
  expect(button).toBeInTheDocument();
});
