import { useState } from "react";
import API from "../../api/api";

function PatientHistory(){

const[id,setId] = useState("");
const[data,setData] = useState(null);

const load = async()=>{

const res = await API.get(

"/patients/"+id

);

setData(res.data);

};

return(

<div className="card">

<h3>Patient History</h3>

<input
placeholder="Patient ID"
onChange={(e)=>setId(e.target.value)}
/>

<button onClick={load}>
Load
</button>

{data &&

<div>

<p><b>Name:</b> {data.name}</p>
<p><b>Email:</b> {data.email}</p>
<p><b>Phone:</b> {data.phone}</p>
<p><b>Address:</b> {data.address}</p>

</div>

}

</div>

);

}

export default PatientHistory;