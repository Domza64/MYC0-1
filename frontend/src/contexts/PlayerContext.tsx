import React, { createContext } from "react";
import type { PlayerAction, PlayerState } from "../types/player";

export const PlayerContext = createContext<{
  state: PlayerState;
  dispatch: React.Dispatch<PlayerAction>;
} | null>(null);
