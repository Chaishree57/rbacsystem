import axios from "axios";

const API = axios.create({
  baseURL: "http://localhost:8080/api",
  withCredentials: true, // if using cookies
});

// Attach JWT token to requests except auth
API.interceptors.request.use(
  (req) => {
    const token = localStorage.getItem("token");
    if (token && !req.url.includes("/auth/")) {
      req.headers = req.headers || {};
      req.headers.Authorization = `Bearer ${token}`;
    }
    return req;
  },
  (error) => Promise.reject(error)
);

// Handle 401/403 globally
API.interceptors.response.use(
  (res) => res,
  (error) => {
    if (error.response && (error.response.status === 401 || error.response.status === 403)) {
      console.warn("Unauthorized or Forbidden – token may be expired");
      localStorage.removeItem("token");
      localStorage.removeItem("role");
      localStorage.removeItem("user");
      window.location.href = "/login";
    }
    return Promise.reject(error);
  }
);

export default API;