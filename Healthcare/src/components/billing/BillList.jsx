import { useState } from "react";
import API from "../../api/api";

function BillList(){

const[id,setId] = useState("");
const[data,setData] = useState([]);

const load = async()=>{

const res = await API.get(

"/bills/patient/"+id

);

setData(res.data);

};

return(

<div className="card">

<h3>View Bills</h3>

<input
placeholder="Patient ID"
onChange={(e)=>setId(e.target.value)}
/>

<button onClick={load}>
Load Bills
</button>

<table>

<thead>
<tr>
<th>ID</th>
<th>Amount</th>
<th>Description</th>
</tr>
</thead>

<tbody>

{data.map(b=>(

<tr key={b.id}>

<td>{b.id}</td>
<td>{b.amount}</td>
<td>{b.description}</td>

</tr>

))}

</tbody>

</table>

</div>

);

}

export default BillList;