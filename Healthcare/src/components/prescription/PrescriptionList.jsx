import { useEffect,useState } from "react";
import API from "../../api/api";

function PrescriptionList(){

const[data,setData] = useState([]);

useEffect(()=>{

API.get("/prescriptions")

.then(res=>setData(res.data))

.catch(err=>console.log(err));

},[]);

return(

<div className="card">

<h3>My Prescriptions</h3>

<table>

<thead>

<tr>

<th>Patient</th>
<th>Medicine</th>
<th>Dosage</th>
<th>Days</th>
<th>Notes</th>
<th>Date</th>

</tr>

</thead>

<tbody>

{data.map(p=>(

<tr key={p.id}>

<td>{p.patientName}</td>
<td>{p.medicine}</td>
<td>{p.dosage}</td>
<td>{p.days}</td>
<td>{p.notes}</td>

<td>

{p.createdAt
? new Date(p.createdAt).toLocaleString()
: "-"}

</td>

</tr>

))}

</tbody>

</table>

</div>

);

}

export default PrescriptionList;