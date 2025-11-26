import { UserDto } from "./UserDto";

export interface SessionDataDto {
  expiry: string;
  user: UserDto;
  accessToken: string;
}
