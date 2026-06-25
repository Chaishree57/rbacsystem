import { useState } from "react";

import Sidebar from "../layout/Sidebar";
import Navbar from "../layout/Navbar";

import PatientForm from "../patient/PatientForm";
import PatientHistory from "../patient/PatientHistory";
import BillForm from "../billing/BillForm";
import BillList from "../billing/BillList";

function ReceptionDashboard(){

const[page,setPage] = useState("Patients");

const menu = [

"Patients",
"History",
"Billing"

];

return(

<div>

<Sidebar menu={menu} setPage={setPage}/>
<Navbar/>

<div className="dashboard">

{page==="Patients" && <PatientForm/>}

{page==="History" && <PatientHistory/>}

{page==="Billing" &&

<>
<BillForm/>
<BillList/>
</>

}

</div>

</div>

);

}

export default ReceptionDashboard;