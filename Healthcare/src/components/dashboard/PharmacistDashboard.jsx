import Sidebar from "../layout/Sidebar";
import Navbar from "../layout/Navbar";

import PharmacistPrescriptionList from "../prescription/PharmacistPrescriptionList";

function PharmacistDashboard(){

const menu=[

"Prescriptions"

];

return(

<div>

<Sidebar menu={menu}/>

<Navbar/>

<div className="dashboard">

<h2>Pharmacist Panel</h2>

<PharmacistPrescriptionList/>

</div>

</div>

);

}

export default PharmacistDashboard;