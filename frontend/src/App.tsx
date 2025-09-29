import { Navigate, Route, Routes } from "react-router-dom";

import { AuthDialog } from "@/components/auth/auth-dialog";
import { ProtectedRoute } from "@/components/protected-route";
import HomePage from "@/pages/HomePage";
import ToursPage from "@/pages/ToursPage";
import TourDetailsPage from "@/pages/TourDetailsPage";
import AccountPage from "@/pages/AccountPage";

export default function App() {
  return (
    <>
      <AuthDialog />
      <Routes>
        <Route path="/" element={<HomePage />} />
        <Route path="/tours" element={<ToursPage />} />
        <Route path="/tours/:tourId" element={<TourDetailsPage />} />
        <Route
          path="/account"
          element={
            <ProtectedRoute>
              <AccountPage />
            </ProtectedRoute>
          }
        />
        <Route path="*" element={<Navigate to="/" replace />} />
      </Routes>
    </>
  );
}
