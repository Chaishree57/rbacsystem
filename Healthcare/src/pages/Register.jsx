import { useState } from "react";
import { useNavigate } from "react-router-dom";
import API from "../api/api";
import "../styles/auth.css";

function Register(){

const navigate = useNavigate();

const[data,setData] = useState({

name:"",
email:"",
password:"",
role:"PATIENT"

});

const register = async(e)=>{

e.preventDefault();

await API.post(

"/auth/register",
data

);

alert("Registered successfully");

navigate("/login");

};

return(

<div className="auth-container">

<form className="auth-card" onSubmit={register}>

<h2>Register</h2>

<input
placeholder="Name"
onChange={(e)=>
setData({...data,name:e.target.value})
}
/>

<input
placeholder="Email"
onChange={(e)=>
setData({...data,email:e.target.value})
}
/>

<input
type="password"
placeholder="Password"
onChange={(e)=>
setData({...data,password:e.target.value})
}
/>

<select
onChange={(e)=>
setData({...data,role:e.target.value})
}
>

<option>PATIENT</option>
<option>DOCTOR</option>
<option>NURSE</option>
<option>RECEPTIONIST</option>
<option>PHARMACIST</option>

</select>

<button>Register</button>

<p onClick={()=>navigate("/login")}>
Back to login
</p>

</form>

</div>

);

}

export default Register;