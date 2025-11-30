import { Routes } from './routes';
import { apiRequest, RestClientResult } from "./restClient";

import type { DeckDto } from '../dto/DeckDto';

export async function fetchCard(scryFallId: string) {
  return await apiRequest(`${Routes.ClientBase}/api/cards/${scryFallId}`, {
    method: "GET",
  });
}

export async function fetchRandomCard(): Promise<RestClientResult<DeckDto[]>>  {
  return await apiRequest(`${Routes.ClientBase}/api/cards/random`, {
    method: "GET",
  });
}

// Get a card by name
export async function getCardByName(name: string): Promise<RestClientResult<DeckDto[]>>  {
	return await apiRequest("http://localhost:8080/api/cards/named?exact=" + name, {
		method: "GET",
	});
}