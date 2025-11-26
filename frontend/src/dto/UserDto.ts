export interface UserDto {
  /** UUID merkkijonona */
  id?: string;

  name?: string;
  nickname?: string;
  preferredUsername?: string;

  /** Profiilikuvan URL */
  picture?: string;

  email?: string;
  emailVerified?: boolean;

  /** Päivitetty-aikaleima merkkijonona (backend lähettää stringinä) */
  updatedAt?: string;

  /** Auth0:n "sub"-kenttä → backendissä nimetty auth0Identifier */
  auth0Identifier?: string;

  /** Map<String, Object> Java:ssa */
  additionalProperties?: Record<string, unknown>;
}
