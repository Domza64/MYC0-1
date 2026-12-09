import type { Song } from "./Song";

export interface PlayerState {
  currentSong: Song | null;
  isPlaying: boolean;
  volume: number;
  currentTime: number;
  duration: number;
  currentIndex: number;
  message: string | null;
  shuffle: boolean;
  repeat: boolean;
  currentQueue: Song[];
  unshuffledQueue: Song[];
  shuffledQueue: Song[];
}

export type PlayerAction =
  | { type: "PLAY_SONG"; payload: Song }
  | { type: "SET_PLAYBACK"; payload: boolean }
  | { type: "SET_VOLUME"; payload: number }
  | { type: "SET_CURRENT_TIME"; payload: number }
  | { type: "SET_DURATION"; payload: number }
  | { type: "NEXT_SONG" }
  | { type: "PREVIOUS_SONG" }
  | { type: "TOGGLE_SHUFFLE" }
  | { type: "TOGGLE_REPEAT" }
  | {
      type: "ADD_TO_QUEUE";
      payload: Song[];
      replace?: boolean;
      showMessage?: boolean;
    }
  | { type: "SET_CURRENT_INDEX"; payload: number }
  | { type: "RESET_MESSAGE" }
  | { type: "START_PLAYBACK" }
  | { type: "CLEAR_QUEUE" };
