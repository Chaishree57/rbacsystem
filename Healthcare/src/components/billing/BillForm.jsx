import { useState } from "react";
import API from "../../api/api";
import "../../styles/form.css";

function BillForm(){

const[data,setData] = useState({

patientId:"",
amount:"",
description:""

});

const save = async()=>{

await API.post(

"/bills",
data

);

alert("Bill created");

};

return(

<div className="card">

<h3>Create Bill</h3>

<input
placeholder="Patient ID"
onChange={(e)=>
setData({...data,patientId:e.target.value})
}
/>

<input
placeholder="Amount"
onChange={(e)=>
setData({...data,amount:e.target.value})
}
/>

<textarea
placeholder="Description"
onChange={(e)=>
setData({...data,description:e.target.value})
}
/>

<button onClick={save}>
Save Bill
</button>

</div>

);

}

export default BillForm;