async function signUp() {
    const firstName = document.getElementById("firstName").value;
    const lastName = document.getElementById("lastName").value;
    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;
    const user = {
        firstName: firstName,
        lastName: lastName,
        email: email,
        password: password
    };

    const userJSON = JSON.stringify(user);

    const response = await fetch(
            "SignUp",
            {
                method: "POST",
                body: userJSON,
                header: {
                    "Content-Type": "application/json"
                }
            });

    if (response.ok) {
        const responseJSON = await response.json();
        if (responseJSON.status) { //if true
            const myModal = new bootstrap.Modal(document.getElementById('forgotPasswordModal'));
            myModal.show();
        } else {//when status false
            document.getElementById("message").innerHTML = responseJSON.message;
            document.getElementById("msg-div").className = "d-block";
            document.getElementById("msg-div").className = "h-25";
            document.getElementById("message").className = "alert alert-danger text-center";
        }
    } else {
        document.getElementById("message").innerHTML = "Regitration failed. Please try again!";
        document.getElementById("msg-div").className = "d-block";
        document.getElementById("msg-div").className = "h-25";
        document.getElementById("message").className = "alert alert-danger text-center";

    }
}


