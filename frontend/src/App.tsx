import { BrowserRouter } from "react-router-dom";
import { AuthProvider } from "./contexts/AuthProvider";
import { ModalProvider } from "./contexts/ModalProvider";
import { PlayerProvider } from "./contexts/PlayerProvider";
import AppRouter from "./router/AppRouter";

export default function App() {
  return (
    <ModalProvider>
      <AuthProvider>
        <PlayerProvider>
          <BrowserRouter>
            <AppRouter />
          </BrowserRouter>
        </PlayerProvider>
      </AuthProvider>
    </ModalProvider>
  );
}
