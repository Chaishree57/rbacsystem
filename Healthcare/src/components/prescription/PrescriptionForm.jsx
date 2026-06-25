import { useState } from "react";
import API from "../../api/api";

function PrescriptionForm(){

const[data,setData] = useState({

patientName:"",
medicine:"",
dosage:"",
days:"",
notes:""

});

const save = async()=>{

try{

await API.post("/prescriptions",data);

alert("Prescription saved");

setData({

patientName:"",
medicine:"",
dosage:"",
days:"",
notes:""

});

}catch(err){

console.log(err);

alert("Error saving prescription");

}

};

return(

<div className="card">

<h3>Create Prescription</h3>

<input
placeholder="Patient Name"
value={data.patientName}
onChange={(e)=>setData({...data,patientName:e.target.value})}
/>

<input
placeholder="Medicine"
value={data.medicine}
onChange={(e)=>setData({...data,medicine:e.target.value})}
/>

<input
placeholder="Dosage (example: morning & night)"
value={data.dosage}
onChange={(e)=>setData({...data,dosage:e.target.value})}
/>

<input
placeholder="Days (example: 5)"
value={data.days}
onChange={(e)=>setData({...data,days:e.target.value})}
/>

<textarea
placeholder="Notes"
value={data.notes}
onChange={(e)=>setData({...data,notes:e.target.value})}
/>

<button onClick={save}>Save</button>

</div>

);

}

export default PrescriptionForm;