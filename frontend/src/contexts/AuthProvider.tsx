import React, { useState, useEffect } from "react";
import { authApi } from "../lib/api/auth";
import type { User } from "../types/user";
import { AuthContext } from "./AuthContext";

export function AuthProvider({ children }: { children: React.ReactNode }) {
  const [auth, setAuth] = useState<User | null>(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const clearError = () => setError(null);

  useEffect(() => {
    getAuth().finally(() => {
      setTimeout(() => {
        setLoading(false);
      }, 500);
    });
  }, []);

  const login = async (
    username: string,
    password: string,
  ): Promise<boolean> => {
    setLoading(true);
    setError(null);

    try {
      const data = await authApi.login(username, password);

      setAuth(data);
      return true;
    } catch (err) {
      setError(err instanceof Error ? err.message : "Login failed");
      setAuth(null);
      return false;
    } finally {
      setLoading(false);
    }
  };

  const getAuth = async (): Promise<void> => {
    authApi
      .getUserData()
      .then((data) => {
        setAuth(data);
      })
      .catch(() => {
        setAuth(null);
      });
  };

  const logout = (): void => {
    authApi.logout().then(() => {
      setAuth(null);
    });
  };

  return (
    <AuthContext.Provider
      value={{ auth, login, logout, loading, error, clearError, setAuth }}
    >
      {children}
    </AuthContext.Provider>
  );
}
