import { Routes } from './routes';
import { apiRequest, RestClientResult } from "./restClient";

export async function fetchCard(scryFallId: string) {
  return await apiRequest(`${Routes.ClientBase}/api/cards/${scryFallId}`, {
    method: "GET",
  });
}

export async function fetchRandomCard() {
  return await apiRequest(`${Routes.ClientBase}/api/cards/random`, {
    method: "GET",
  });
}