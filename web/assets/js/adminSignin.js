async function adminSignIn() {

    const adminEmail = document.getElementById("admin-email").value;
    const adminPassword = document.getElementById("admin-password").value;

    const adminSignin = {
        adminEmail: adminEmail,
        adminPassword: adminPassword
    };

    const adminSigninJSON = JSON.stringify(adminSignin);
    const response = await fetch(
            "AdminSignin",
            {
                method: "POST",
                body: adminSigninJSON,
                header: {
                    "Content-Type": "application/json"
                }
            }
    );

    if (response.ok) {
        const json = await response.json();
        if (json.status) { //if true
            
            window.location="feature-register.html";
        } else {//when status false
            document.getElementById("message").innerHTML = json.message;
            document.getElementById("msg-div").className = "d-block";
            document.getElementById("msg-div").className = "h-25";
            document.getElementById("message").className = "alert alert-danger text-center";
        }
    } else {
        document.getElementById("message").innerHTML = "SignIn failed. Please try again!";
        document.getElementById("msg-div").className = "d-block";
        document.getElementById("msg-div").className = "h-25";
        document.getElementById("message").className = "alert alert-danger text-center";
    }
}


