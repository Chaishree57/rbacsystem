import { useState } from "react";
import { useNavigate } from "react-router-dom";
import API from "../api/api";
import "../styles/auth.css";

function Login() {

  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");

  const navigate = useNavigate();

  const handleLogin = async (e) => {

    e.preventDefault();

    try {

      const res = await API.post("/auth/login", { email, password });

      if (res.data.token) {

        localStorage.setItem("token", res.data.token);
        localStorage.setItem("role", res.data.role);

        if(res.data.user){
          localStorage.setItem("user", JSON.stringify(res.data.user));
        }

        // go to dashboard
        navigate("/dashboard");

      }
      else if (res.data.message) {

        alert(res.data.message);

        navigate("/otp", { state: { email } });

      }

    } catch (err) {

      console.error(err);

      alert(err.response?.data?.message || "Login failed");

    }

  };

  return (

    <div className="auth-container">

      <form onSubmit={handleLogin} className="auth-card">

        <h2>Login</h2>

        <input
          type="email"
          placeholder="Email"
          value={email}
          onChange={(e)=>setEmail(e.target.value)}
          required
        />

        <input
          type="password"
          placeholder="Password"
          value={password}
          onChange={(e)=>setPassword(e.target.value)}
          required
        />

        <button type="submit">Login</button>

        {/* REGISTER OPTION */}
        <p
          style={{marginTop:"10px", cursor:"pointer", color:"blue"}}
          onClick={()=>navigate("/register")}
        >
          New user? Register here
        </p>

      </form>

    </div>

  );

}

export default Login;