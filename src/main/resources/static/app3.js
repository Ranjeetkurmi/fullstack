async function saveStudent(){

    let data={
        name: "Kaveeta Kumar",
        email: "rahul@gmail.com",
        age: 24

    }
    fetch("/api/student/add",{
    method: "POST",
    headers: {
    "Content-Type": "application/json"
    },
    body: JSON.stringify(data)
    });
     let result = await res.text();

            console.log(result);
            alert(result);
}