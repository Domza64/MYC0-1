import { createContext } from "react";
import type { User } from "../types/user";

interface AuthContextType {
  auth: User | null;
  login: (username: string, password: string) => Promise<boolean>;
  logout: () => void;
  setAuth: (user: User | null) => void;
  loading: boolean;
  error: string | null;
  clearError: () => void;
}

export const AuthContext = createContext<AuthContextType | null>(null);
