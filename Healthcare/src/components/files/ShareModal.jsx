import { useState } from "react";
import API from "../../api/api";

function ShareModal({ fileId, close }) {

const [emails, setEmails] = useState("");

const share = async () => {

try {

const emailList = emails
.split(",")
.map(e => e.trim())      // remove spaces
.filter(e => e !== "");  // remove empty values

if(emailList.length === 0){

alert("Enter at least one email");

return;

}

await API.post("/files/share", {

fileId: fileId,

emails: emailList

});

alert("Shared successfully");

close();

}
catch(err){

console.log(err);

alert("Sharing failed");

}

};

return (

<div className="modal">

<h3>Share File</h3>

<p>Enter emails separated by comma</p>

<input

placeholder="patient@gmail.com,nurse@gmail.com"

value={emails}

onChange={e => setEmails(e.target.value)}

/>

<br/><br/>

<button onClick={share}>Share</button>

<button onClick={close}>Cancel</button>

</div>

);

}

export default ShareModal;