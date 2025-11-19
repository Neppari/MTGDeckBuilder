// useAuth.tsx

import { useAuth0 } from "@auth0/auth0-react";
import { useEffect, useState } from "react";
import { loginUser, logoutUser } from "../api/authClient";

export function useAuth() {
  const { user, isAuthenticated, loginWithRedirect, logout, isLoading } = useAuth0();

  const LoginUser = async () => {
    if (isAuthenticated || isLoading)
        return;
    try {

      await loginWithRedirect();

      const transformedUser = {
        sub: user?.sub,
        email: user?.email,
        name: user?.name,
      };

      if (user)
        await loginUser(transformedUser);

    } catch (error) {
      console.error("Error during login or fetching user:", error);
    }
  };

  // TODO: Not working yet.
  useEffect(() => {
    if (isAuthenticated && !isLoading) {
      (async () => {
        try {
          const result = await LoginUser();
        } catch (error) {
          console.error("Error fetching user on page load:", error);
        }
      })();
    }
  }, [isAuthenticated, isLoading, user]);

  const LogoutUser = async () => { 
    await logoutUser(); // TODO: Not being invoked
    logout({ logoutParams: { returnTo: window.location.origin } });
  };

  return { user: user, isAuthenticated, isLoading, LoginUser, LogoutUser };
}