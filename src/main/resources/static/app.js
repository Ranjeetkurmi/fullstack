async function getStudents(){

let response=await fetch("/api/student/get");
   let data=await response.json();

   document.getElementById("studentList").innerHTML =
           data.map(name => `<li>${name}</li>`).join("");


console.log(data);
}