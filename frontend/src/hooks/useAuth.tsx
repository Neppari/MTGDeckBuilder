// useAuth.tsx

import { useAuth0 } from "@auth0/auth0-react";
import { useEffect } from "react";
import { Login, Logout } from "../api/users";

export function useAuth() {
  const { user, isAuthenticated, loginWithRedirect, logout, isLoading, getAccessTokenSilently } = useAuth0();

  // Triggers the Auth0 login flow (redirect); BFF login is handled after auth completes.
  const LoginUser = async () => {
    if (isAuthenticated || isLoading)
        return;
    try {
      await loginWithRedirect();
    } catch (error) {
      console.error("Error during Auth0 login redirect:", error);
    }
  };

  // Once Auth0 says we're authenticated, log in / ensure user in the BFF using a bearer token.
  useEffect(() => {
    if (isAuthenticated && !isLoading && user) {
      (async () => {
        try {
          const token = await getAccessTokenSilently();
          await Login(user, token);
        } catch (error) {
          console.error("Error logging in user in BFF:", error);
        }
      })();
    }
  }, [isAuthenticated, isLoading, user, getAccessTokenSilently]);

  const LogoutUser = async () => { 
    try {
      const token = await getAccessTokenSilently();
      await Logout(token);
    } catch (error) {
      console.error("Error logging out user in BFF:", error);
    }
    logout({ logoutParams: { returnTo: window.location.origin } });
  };

  return { user: user, isAuthenticated, isLoading, LoginUser, LogoutUser };
}