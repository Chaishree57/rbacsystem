import {
BarChart,
Bar,
XAxis,
YAxis,
Tooltip
} from "recharts";

function ChartSection(){

const data = [

{month:"Jan",files:4},

{month:"Feb",files:7},

{month:"Mar",files:5}

];

return(

<div className="card">

<h3>Reports Uploaded</h3>

<BarChart width={400} height={250} data={data}>

<XAxis dataKey="month"/>

<YAxis/>

<Tooltip/>

<Bar dataKey="files"/>

</BarChart>

</div>

);

}

export default ChartSection;