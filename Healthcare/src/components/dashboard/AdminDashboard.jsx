import {useState} from "react";

import Sidebar from "../layout/Sidebar";
import Navbar from "../layout/Navbar";

import FileList from "../files/FileList";
import ActivityLogs from "../logs/ActivityLogs";
import ChartSection from "./ChartSection";

function AdminDashboard(){

const[page,setPage] = useState("Analytics");

const menu = [

"Analytics",
"Files",
"Logs"

];

return(

<div>

<Sidebar menu={menu} setPage={setPage}/>

<Navbar/>

<div className="dashboard">

{page==="Analytics" && <ChartSection/>}

{page==="Files" && <FileList/>}

{page==="Logs" && <ActivityLogs/>}

</div>

</div>

);

}

export default AdminDashboard;