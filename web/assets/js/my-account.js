function loadData() {
    getCityData();
    getUserData();
}

async function getCityData() {
    const response = await fetch("CityData");
    if (response.ok) {
        const json = await response.json();
        const citySelect = document.getElementById("citySelect");
        json.forEach(city => {
            let option = document.createElement("option");
            option.innerHTML = city.name;
            option.value = city.id;
            citySelect.appendChild(option);
        });
    }
}

async function getUserData() {
    const response = await fetch("MyAccount");
    if (response.ok) {
        const json = await response.json();
        console.log(json);
        document.getElementById("user_name").innerHTML = json.firstName + " " + json.lastName;
        document.getElementById("user_email").innerHTML = json.email;
        document.getElementById("firstName").value = json.firstName;
        document.getElementById("lastName").value = json.lastName;
        document.getElementById("currentPassword").value = json.password;
        document.getElementById("since").innerHTML = json.since;
        if (json.hasOwnProperty("addressList") && json.addressList !== undefined) {
            let lineOne;
            let lineTwo;

            let postalCode;
            let cityId;
            json.addressList.forEach(address => {
                lineOne = address.line_1;
                lineTwo = address.line_2;
                postalCode = address.postal_code;
                cityId = address.city.id;


            });
            document.getElementById("line_one").value = lineOne;
            document.getElementById("line_two").value = lineTwo;
            document.getElementById("postalCode").value = postalCode;
            document.getElementById("citySelect").value = cityId;
        }
    }
}

async function saveChanges() {
    const firstName = document.getElementById("firstName").value;
    const lastName = document.getElementById("lastName").value;
    const lineOne = document.getElementById("line_one").value;
    const lineTwo = document.getElementById("line_two").value;
    const postalCode = document.getElementById("postalCode").value;
    const cityId = document.getElementById("citySelect").value;
    const currentPassword = document.getElementById("currentPassword").value;
    const newPassword = document.getElementById("newPassword").value;
    const confirmPassword = document.getElementById("confirmPassword").value;
    

    const userDataObject = {
        firstName: firstName,
        lastName: lastName,
        lineOne: lineOne,
        lineTwo: lineTwo,
        postalCode: postalCode,
        cityId: cityId,
        currentPassword: currentPassword,
        newPassword: newPassword,
        confirmPassword: confirmPassword
        
        
    };
    const userDataJSON = JSON.stringify(userDataObject);
    const response = await fetch("MyAccount", {
        method: "PUT",
        body: userDataJSON,
        headers: {
            "Content-Type": "application.json"
        }
    }
    );
    if (response.ok) {
        const json = await response.json();
        if (json.status) {
            getUserData();
            swal("Success", "Profile details Updated Successfully", "success");
            document.getElementById("newPassword").value = "";
            document.getElementById("confirmPassword").value = "";
        } else {
            swal("Error", json.message, "warning");
        }
    } else {
        swal("Error", "Profile details updating is failed", "warning");
    }
}

function changeProfileImage() {
    document.getElementById('profileImage').click();
    var images = document.getElementById("profileImage");

    images.onchange = function () {


        var file = this.files[0];
        var url = window.URL.createObjectURL(file);
        document.getElementById("user-profile-image").src = url;
        profileImageUpload(file);

    };
}

async function profileImageUpload(file) {

    const form = new FormData();
    form.append("userImage", file);
    const response = await fetch(
            "SaveUserImage",
            {
                method: "POST",
                body: form
            }

    );

    if (response.ok) {
        const json = await response.json();
        if (json.status) {
            console.log(json);
            swal("Success", "Profile photo uploaded Successfully", "success");

//            document.getElementById("user-profile-image").src = "user-images\\" + json.user.id + "\\" + json.user.first_name + "_" + "image1.png";
            const picture_container = document.getElementById("picture-container");
            picture_container.innerHTML = "";

            let picture_data = `<img src="user-images/${json.user.id}/${json.user.first_name}_image1.png"
                             class="rounded-circle img-fluid" id="user-profile-image" style="width: 150px;">`;
            picture_container.innerHTML = picture_data;
        }
    } else {
        swal("Error", "Error in profile image uploading", "warning");
    }
}



async function signOut() {

    const response = await fetch("SignOut");

    if (response.ok) {
        const json = await response.json();
        if (json.status) {
            window.location = "login-register.html";
        } else {
            window.location.reload();
        }
    } else {
        console.log("Logout failed!");
    }

}

