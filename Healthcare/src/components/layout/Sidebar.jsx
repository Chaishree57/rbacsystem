// src/components/layout/Sidebar.jsx
import "../../styles/layout.css";

function Sidebar({ menu, setPage }) {

  const handleClick = (item) => {
    if (setPage) setPage(item);
  };

  const handleLogout = () => {
    localStorage.clear();
    window.location.href = "/login";
  };

  return (
    <div className="sidebar">
      <h2>WellNest</h2>

      <div className="menu-items">
        {menu.map((item) => (
          <p key={item} onClick={() => handleClick(item)}>
            {item}
          </p>
        ))}
      </div>

      <p className="logout" onClick={handleLogout}>
        Logout
      </p>
    </div>
  );
}

export default Sidebar;