async function loadUsers() {
    const response = await fetch("ViewUsers");
    if (response.ok) {
        const json = await response.json();
        const user_container = document.getElementById("user-container");
        user_container.innerHTML = "";
        json.forEach(user => {
            let table_data = `<tr style="background-color: #fffde0;">
                                        <td style="border: 1px solid #ddd; padding: 10px;">${user.id}</td>
                                        <td style="border: 1px solid #ddd; padding: 10px;">${user.first_name}</td>
                                        <td style="border: 1px solid #ddd; padding: 10px;">${user.last_name}</td>
                                        <td style="border: 1px solid #ddd; padding: 10px;">${user.email}</td>
            <td style="border: 1px solid #ddd; padding: 10px;">${user.created_at}</td>
                                    </tr>`;
            user_container.innerHTML += table_data;
        });


    }
}

async function searchByName() {
    const searchInput = document.getElementById("searchInput").value;
    searchInputObject = {
        searchInput: searchInput
    };
    const dataJSON = JSON.stringify(searchInputObject);
    const response = await fetch("SearchUsers",
            {
                method: "POST",
                body: dataJSON,
                header: {
                    "Content-Type": "application/json"
                }
            }

    );
    if (response.ok) {
        const responseJSON = await response.json();
        if (responseJSON.status) {
            const user_container = document.getElementById("user-container");
            user_container.innerHTML = "";
            responseJSON.userList.forEach(user => {
                let table_data = `<tr style="background-color: #fffde0;">
                                        <td style="border: 1px solid #ddd; padding: 10px;">${user.id}</td>
                                        <td style="border: 1px solid #ddd; padding: 10px;">${user.first_name}</td>
                                        <td style="border: 1px solid #ddd; padding: 10px;">${user.last_name}</td>
                                        <td style="border: 1px solid #ddd; padding: 10px;">${user.email}</td>
            <td style="border: 1px solid #ddd; padding: 10px;">${user.created_at}</td>
                                    </tr>`;
                user_container.innerHTML += table_data;
            });
            document.getElementById("searchInput").value = "";
        } else {
            swal("Error", responseJSON.message, "warning");

        }
    } else {
        swal("Error", "User Searching Failed", "warning");

    }

}
async function resetSearch() {
    window.location.reload();
}

async function selectFilter() {
    const sort_id = document.getElementById("filterDropdown").value;
    const sort = {
        sort_id: sort_id
    };
    const sortJSON = JSON.stringify(sort);
    const response = await fetch(
            "SortUserData",
            {
                method: "POST",
                body: sortJSON,
                headers: {
                    "Content-Type": "application/json"
                }
            });
    
    if(response.ok){
        const json=await response.json();
        if(json.status){
            const user_container = document.getElementById("user-container");
            user_container.innerHTML = "";
            json.userList.forEach(user => {
                let table_data = `<tr style="background-color: #fffde0;">
                                        <td style="border: 1px solid #ddd; padding: 10px;">${user.id}</td>
                                        <td style="border: 1px solid #ddd; padding: 10px;">${user.first_name}</td>
                                        <td style="border: 1px solid #ddd; padding: 10px;">${user.last_name}</td>
                                        <td style="border: 1px solid #ddd; padding: 10px;">${user.email}</td>
            <td style="border: 1px solid #ddd; padding: 10px;">${user.created_at}</td>
                                    </tr>`;
                user_container.innerHTML += table_data;
            });
        }else{
             swal("Error", json.message, "warning");
        }
    }else{
         swal("Error", "Sorting the User Details Failed", "warning");
    }
}