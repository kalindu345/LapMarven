async function loadAdmindata() {
    const response = await fetch("MyAdminAccount");
    if (response.ok) {
        const json = await response.json();
        document.getElementById("first-name").value = json.firstName;
        document.getElementById("last-name").value = json.lastName;
        document.getElementById("password").value = json.password;
        document.getElementById("email").value = json.email;
    }
}

async function saveProfile() {
    const firstName = document.getElementById("first-name").value;
    const lastName = document.getElementById("last-name").value;
    const password = document.getElementById("password").value;
    const email = document.getElementById("email").value;

    const adminDataObject = {
        firstName: firstName,
        lastName: lastName,
        password: password,
        email: email
    };

    const adminDataJSON = JSON.stringify(adminDataObject);
    const response = await fetch("MyAdminAccount", {
        method: "PUT",
        body: adminDataJSON,
        headers: {
            "Content-Type": "application.json"
        }
    }
    );

    if (response.ok) {
        const json = await response.json();
        if (json.status) {
            
            swal("Success", "Admin Profile Updated successfully", "success");
            window.location="admin-sign-in.html";
        }else{
            swal("Error", json.message, "warning");

        }
    }else{
        swal("Error", "Admin Profile Updating Failed", "warning");
    }
}

async function signOutAdmin(){
    const response = await fetch("AdminSignOut");

    if (response.ok) {
        const json = await response.json();
        if (json.status) {
            window.location = "admin-sign-in.html";
        } else {
            window.location.reload();
        }
    } else {
        console.log("Logout failed!");
    }
}