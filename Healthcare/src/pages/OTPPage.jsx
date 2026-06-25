import { useState } from "react";
import { useLocation, useNavigate } from "react-router-dom";
import API from "../api/api";
import "../styles/auth.css";

function OTPPage() {

  const [otp, setOtp] = useState("");

  const location = useLocation();
  const navigate = useNavigate();

  const email = location.state?.email;

  const verifyOTP = async (e) => {

    e.preventDefault();

    try {

      const res = await API.post("/auth/verify-otp", { email, otp });

      if (res.data.token) {

        localStorage.setItem("token", res.data.token);
        localStorage.setItem("role", res.data.role);

        if(res.data.user){
          localStorage.setItem("user", JSON.stringify(res.data.user));
        }

        navigate("/dashboard");

      } else {

        alert(res.data.message || "Invalid OTP");

      }

    } catch (err) {

      console.error(err);
      alert(err.response?.data?.message || "OTP verification failed");

    }

  };

  return (

    <div className="auth-container">

      <form onSubmit={verifyOTP} className="auth-card">

        <h2>Verify OTP</h2>

        <input
          type="text"
          placeholder="Enter OTP"
          value={otp}
          onChange={(e)=>setOtp(e.target.value)}
          required
        />

        <button>Verify OTP</button>

      </form>

    </div>

  );

}

export default OTPPage;