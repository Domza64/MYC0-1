import { apiRequest } from "./client";
import { Song } from "../../types/Song";

export const recommendationsApi = {
  /**
   * Returns a list of last played songs
   * @param {number} [limit=10] - Number of songs to return (optional, defaults to 10)
   * @returns {Promise<Song[]>} - List of songs
   * @example
   * const songs = await recommendationsApi.getRecentlyPlayed(10);
   */
  getRecentlyPlayed: (limit: number = 16): Promise<Song[]> =>
    apiRequest<Song[]>(`/songs/history?limit=${limit}`, {
      // eslint-disable-next-line @typescript-eslint/no-explicit-any
      converter: (data) => data.map((songData: any) => new Song(songData)),
    }),
};
