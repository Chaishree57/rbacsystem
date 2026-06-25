// src/components/layout/Navbar.jsx
import "../../styles/layout.css";

function Navbar() {
  // Parse the user object from localStorage
  const user = JSON.parse(localStorage.getItem("user")); 
  const role = localStorage.getItem("role");

  return (
    <div className="navbar">
      {/* Search input */}
      <input type="text" placeholder="Search..." />

      {/* User info */}
      <div className="user-info">
        <span className="user-name">{user?.email || "User"}</span>
        <span className="role">{role || ""}</span>
      </div>
    </div>
  );
}

export default Navbar;