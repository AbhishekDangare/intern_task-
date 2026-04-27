import { useState } from "react";
import axios from "axios";
function UserData(){
    
const[name,setName]=useState("");
const[number,setNumber]=useState("");
const[email,setEmail]=useState("");
function handleName(e){
setName(e.target.value);

}
function handleNumber(e){
    setNumber(e.target.value);
}
function handleEmail(e){
    setEmail(e.target.value);
}

function handleSubmit(e){
    e.preventDefault();
    
    const user={
        name:name,
        number:number,
        email:email
    };
    console.log(user);
    axios.post("http://localhost:9090/user/save",user);
}


return (
    
    <>
    <h1>Good Morning{name}</h1>
    <form onSubmit={handleSubmit}>
        <input name="name"
        value={name}
        onChange={handleName}
        placeholder="Enter your Name"/>

        <input name="number"
        value={number}
        onChange={handleNumber}
        placeholder="Enter Your Mobile Number"/>

        <input name="email"
        value={email}
        onChange={handleEmail}
        placeholder="Enter your EmailAddress"/>
      <button type="submit">Submit</button>

    </form>
    </>

);
}
export default UserData;