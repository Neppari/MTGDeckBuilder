import { Routes } from './routes';
import { apiRequest, RestClientResult } from "./restClient";

export async function fetchCard(scryFallId: string) {
  return await apiRequest(`${Routes.ServerBase}/api/cards/${scryFallId}`, {
    method: "GET",
  });
}