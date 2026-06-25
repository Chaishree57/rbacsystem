import { useState } from "react";

import Sidebar from "../layout/Sidebar";
import Navbar from "../layout/Navbar";

import UploadFile from "../files/UploadFile";
import FileList from "../files/FileList";
import PrescriptionForm from "../prescription/PrescriptionForm";

import "../../styles/dashboard.css";

function DoctorDashboard(){

const[page,setPage] = useState("Upload");

const menu = [

"Upload",
"Files",
"Prescription"

];

return(

<div>

<Sidebar menu={menu} setPage={setPage}/>

<Navbar/>

<div className="dashboard">

<h2>Doctor Dashboard</h2>

{page==="Upload" && <UploadFile/>}

{page==="Files" && <FileList/>}

{page==="Prescription" && <PrescriptionForm/>}

</div>

</div>

);

}

export default DoctorDashboard;