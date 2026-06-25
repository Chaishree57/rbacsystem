import {useState} from "react";
import API from "../../api/api";

function PatientForm(){

const[data,setData] = useState({
 name:"",
 age:"",
 disease:""
});

const save = async()=>{

await API.post("/patients",data);

alert("Patient saved");

};

return(

<div className="card">

<h3>Patient Entry</h3>

<input
placeholder="Name"
onChange={e=>setData({...data,name:e.target.value})}
/>

<input
placeholder="Age"
onChange={e=>setData({...data,age:e.target.value})}
/>

<input
placeholder="Disease"
onChange={e=>setData({...data,disease:e.target.value})}
/>

<button onClick={save}>
Save
</button>

</div>

);

}

export default PatientForm;