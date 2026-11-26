async function signIn() {
    const email = document.getElementById("login_email").value;
    const password = document.getElementById("login_password").value;

    const signIn = {
        email: email,
        password: password
    };

    const signInJSON = JSON.stringify(signIn);
    const response = await fetch(
            "SignIn",
            {
                method: "POST",
                body: signInJSON,
                header: {
                    "Content-Type": "application/json"
                }
            });

    if (response.ok) {
        const responseJSON = await response.json();
        if (responseJSON.status) { //if true
                console.log(responseJSON);
            if (responseJSON.message === "1") {
                const myModal = new bootstrap.Modal(document.getElementById('forgotPasswordModal'));
                myModal.show();
            } else{
                window.location = "index.html";
                window.location.reload();
                
            }
        } else {//when status false
            document.getElementById("message2").innerHTML = responseJSON.message;
            document.getElementById("msg2-div").className = "d-block";
            document.getElementById("msg2-div").className = "h-25";
            document.getElementById("message2").className = "alert alert-danger text-center";
        }
    } else {
        document.getElementById("message2").innerHTML = "SignIn failed. Please try again!";
        document.getElementById("msg2-div").className = "d-block";
        document.getElementById("msg2-div").className = "h-25";
        document.getElementById("message2").className = "alert alert-danger text-center";
    }
}

