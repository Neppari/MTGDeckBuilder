import { apiRequest } from "./restClient";
import { Routes } from "./routes";

import { User } from '@auth0/auth0-spa-js';

// Returns an access token string on successful login
export async function Logout() {

  return await apiRequest("http://localhost:8080/api/users/logout", {
      method: "POST",
  });
} 

interface AccessTokenResponse {
  accessToken: string;
}

export async function Login(user: User) {
  const result = await apiRequest<AccessTokenResponse>("http://localhost:8080/api/users/login", {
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