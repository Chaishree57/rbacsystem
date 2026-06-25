import { useState } from "react";

import API from "../../api/api";

function UploadFile(){

const[file,setFile] = useState(null);

const[type,setType] = useState("REPORT");

const upload = async ()=>{

const formData = new FormData();

formData.append("file",file);

/* important */
formData.append("type",type);

await API.post(

"/files/upload",

formData,

{

headers:{

"Content-Type":"multipart/form-data"

}

}

);

alert("Uploaded successfully");

};

return(

<div className="card">

<h3>Upload File</h3>

<input

type="file"

onChange={e=>setFile(e.target.files[0])}

/>

<br/><br/>

<label>File Type:</label>

<select

value={type}

onChange={e=>setType(e.target.value)}

>

<option value="REPORT">

Medical Report

</option>

<option value="PRESCRIPTION">

Prescription

</option>

</select>

<br/><br/>

<button onClick={upload}>

Upload

</button>

</div>

);

}

export default UploadFile;