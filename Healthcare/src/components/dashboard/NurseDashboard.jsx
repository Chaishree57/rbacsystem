import Sidebar from "../layout/Sidebar";

import Navbar from "../layout/Navbar";

import FileList from "../files/FileList";

function NurseDashboard(){

const menu=[

"Files"

];

return(

<div>

<Sidebar menu={menu}/>

<Navbar/>

<div className="dashboard">

<h2>Nurse Panel</h2>

<FileList/>

</div>

</div>

);

}

export default NurseDashboard;