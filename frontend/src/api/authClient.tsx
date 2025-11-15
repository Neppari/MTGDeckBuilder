// authClient.tsx

import { Login, Logout } from "./users";

export async function loginUser(transformedUser: any) {
  try {
    await Login(transformedUser);
  } catch (error) {
    console.error("Error during login:", error);
    throw error;
  }
}

export async function logoutUser() {
  try {
    await Logout();
  } catch (error) {
    console.error("Error during logout:", error);
    throw error;
  }
}