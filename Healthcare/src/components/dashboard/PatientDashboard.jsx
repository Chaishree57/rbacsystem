import { useState } from "react";

import Sidebar from "../layout/Sidebar";
import Navbar from "../layout/Navbar";

import FileList from "../files/FileList";
import PrescriptionList from "../prescription/PrescriptionList";

import "../../styles/dashboard.css";

function PatientDashboard(){

const[page,setPage] = useState("Files");

const menu = [

"Files",
"Prescription"

];

return(

<div>

<Sidebar menu={menu} setPage={setPage}/>

<Navbar/>

<div className="dashboard">

<h2>Patient Dashboard</h2>

{page==="Files" && <FileList/>}

{page==="Prescription" && <PrescriptionList/>}

</div>

</div>

);

}

export default PatientDashboard;