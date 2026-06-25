import {useEffect,useState} from "react";
import API from "../../api/api";
import ShareModal from "./ShareModal";

function FileList(){

const[data,setData] = useState([]);

const[shareId,setShareId] = useState(null);

useEffect(()=>{

API.get("/files/my")

.then(res=>setData(res.data))

.catch(err=>console.log(err));

},[]);

const download = async(id,name)=>{

const res = await API.get(

`/files/download/${id}`,

{responseType:"blob"}

);

const url = window.URL.createObjectURL(new Blob([res.data]));

const link=document.createElement("a");

link.href=url;

link.download=name;

link.click();

};

return(

<div className="card">

<h3>Files</h3>

<table>

<thead>

<tr>

<th>Name</th>

<th>Type</th>

<th>Action</th>

</tr>

</thead>

<tbody>

{data.map(f=>(

<tr key={f.id}>

<td>{f.fileName}</td>

<td>{f.fileType}</td>

<td>

<button onClick={()=>download(f.id,f.fileName)}>

Download

</button>

{localStorage.getItem("role")==="DOCTOR" &&(

<button onClick={()=>setShareId(f.id)}>

Share

</button>

)}

</td>

</tr>

))}

</tbody>

</table>

{shareId &&

<ShareModal

fileId={shareId}

close={()=>setShareId(null)}

/>

}

</div>

);

}

export default FileList;