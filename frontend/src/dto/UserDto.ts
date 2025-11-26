export interface UserDto {
  id?: string;
  name?: string;
  nickname?: string;
  preferredUsername?: string;
  picture?: string;
  email?: string;
  emailVerified?: boolean;
  updatedAt?: string;
  auth0Identifier?: string;
  additionalProperties?: Record<string, unknown>;
}
