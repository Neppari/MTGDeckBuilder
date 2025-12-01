import { apiRequest, RestClientResult } from "./restClient";
import { Routes } from "./routes";

import type { DeckDto } from '../dto/DeckDto';
import { User } from '@auth0/auth0-spa-js';

// Returns an access token string on successful login
export async function Logout() : Promise<RestClientResult<string>> {
  return await apiRequest(`${Routes.ClientBase}/api/users/logout`, {
      method: "POST",
  });
}

export async function Login(user: User) : Promise<RestClientResult<string>> {
  return await apiRequest<string>(`${Routes.ClientBase}/api/users/login`, {
      method: "POST",
      body: {
        user: {
          sub: user.sub,
          email: user.email,
          name: user.name
        }
      }
  });

  // TODO: Store access token?
  // result.data.accessToken;
}

export async function getUserDecks(userId: string): Promise<RestClientResult<DeckDto[]>> {
  return await apiRequest<DeckDto[]>(`${Routes.ClientBase}/api/users/${userId}/decks`, {
    method: "GET",
  });
}