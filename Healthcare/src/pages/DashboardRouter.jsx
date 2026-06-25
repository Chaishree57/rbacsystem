import DoctorDashboard from "../components/dashboard/DoctorDashboard";
import PatientDashboard from "../components/dashboard/PatientDashboard";
import NurseDashboard from "../components/dashboard/NurseDashboard";
import PharmacistDashboard from "../components/dashboard/PharmacistDashboard";
import ReceptionDashboard from "../components/dashboard/ReceptionDashboard";
import AdminDashboard from "../components/dashboard/AdminDashboard";

function DashboardRouter() {
  const role = localStorage.getItem("role");

  switch (role) {
    case "DOCTOR":
      return <DoctorDashboard />;
    case "PATIENT":
      return <PatientDashboard />;
    case "NURSE":
      return <NurseDashboard />;
    case "PHARMACIST":
      return <PharmacistDashboard />;
    case "RECEPTIONIST":
      return <ReceptionDashboard />;
    case "ADMIN":
      return <AdminDashboard />;
    default:
      return <h2>No Access</h2>;
  }
}

export default DashboardRouter;