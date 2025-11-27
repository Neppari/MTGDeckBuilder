import { Routes } from './routes';
import { apiRequest, RestClientResult } from "./restClient";
import type { Card } from '../data/cards';

export interface Deck {
  id: string;
  name: string;
  cards: Card[];
  createdAt: string;
}

export async function fetchDecks(): Promise<RestClientResult<Deck[]>> {
  return await apiRequest<Deck[]>(`${Routes.ServerBase}/api/decks`, {
    method: "GET",
  });
}

export async function getDeckById(deckId: string): Promise<RestClientResult<Deck>> {
  return await apiRequest<Deck>(`${Routes.ServerBase}/api/decks/${deckId}`, {
    method: 'GET',
  });
}

export async function createDeck(payload: Partial<Deck>): Promise<RestClientResult<Deck>> {
  return await apiRequest<Deck>(`${Routes.ServerBase}/api/decks`, {
    method: 'POST',
    body: payload,
  });
}

export async function deleteDeck(deckId: string): Promise<RestClientResult<void>> {
  return await apiRequest<void>(`${Routes.ServerBase}/api/decks/${deckId}`, {
    method: 'DELETE',
  });
}
export async function fetchRandomDeck(): Promise<RestClientResult<Deck>> {
  return await apiRequest<Deck>(`${Routes.ServerBase}/api/decks/random`, {
    method: "GET",
  });
}