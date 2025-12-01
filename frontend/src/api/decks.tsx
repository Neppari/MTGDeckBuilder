import { Routes } from './routes';
import { apiRequest, RestClientResult } from "./restClient";

import type { DeckDto } from '../dto/DeckDto';

export async function fetchDecks(): Promise<RestClientResult<DeckDto[]>> {
  return await apiRequest<DeckDto[]>(`${Routes.ClientBase}/api/decks`, {
    method: "GET",
  });
}

export async function getDeckById(deckId: string): Promise<RestClientResult<DeckDto>> {
  return await apiRequest<DeckDto>(`${Routes.ClientBase}/api/decks/${deckId}`, {
    method: 'GET',
  });
}

export async function createDeck(payload: Partial<DeckDto>): Promise<RestClientResult<DeckDto>> {
  return await apiRequest<DeckDto>(`${Routes.ClientBase}/api/decks`, {
    method: 'POST',
    body: payload,
  });
}

export async function deleteDeck(deckId: string): Promise<RestClientResult<void>> {
  return await apiRequest<void>(`${Routes.ClientBase}/api/decks/${deckId}`, {
    method: 'DELETE',
  });
}
export async function fetchRandomDeck(): Promise<RestClientResult<DeckDto>> {
  return await apiRequest<DeckDto>(`${Routes.ClientBase}/api/decks/random`, {
    method: "GET",
  });
}