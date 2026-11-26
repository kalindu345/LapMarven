async function loadOrders() {
    const response = await fetch("LoadOrderHistory");
    if (response.ok) {
        const json = await response.json();
        const order_container = document.getElementById("order-container");
        order_container.innerHTML = "";
        json.forEach(order => {
            let table_data = `<tr style="background-color: #fffde0;">
                                        <td style="border: 1px solid #ddd; padding: 10px;">${order.id}</td>
                                        <td style="border: 1px solid #ddd; padding: 10px;">${order.user.first_name}</td>
                                        <td style="border: 1px solid #ddd; padding: 10px;">${order.user.last_name}</td>
                                        <td style="border: 1px solid #ddd; padding: 10px;">${order.user.email}</td>
                                        <td style="border: 1px solid #ddd; padding: 10px;">
                                        ${order.address.line_1},${order.address.line_2},${order.address.city.name}
</td>
                                        <td style="border: 1px solid #ddd; padding: 10px;">${order.created_at}</td>
                                    </tr>`;
            order_container.innerHTML += table_data;
        });
    }

}

async function searchByName() {
    const searchInput = document.getElementById("searchInput").value;
    searchInputObject = {
        searchInput: searchInput
    };
    const dataJSON = JSON.stringify(searchInputObject);
    const response = await fetch("SearchOrders",
            {
                method: "POST",
                body: dataJSON,
                header: {
                    "Content-Type": "application/json"
                }
            }

    );

    if (response.ok) {
        const json = await response.json();
        const order_container = document.getElementById("order-container");
        order_container.innerHTML = "";
        
        json.orders.forEach(order => {
            let table_data = `<tr style="background-color: #fffde0;">
                                        <td style="border: 1px solid #ddd; padding: 10px;">${order.id}</td>
                                        <td style="border: 1px solid #ddd; padding: 10px;">${order.user.first_name}</td>
                                        <td style="border: 1px solid #ddd; padding: 10px;">${order.user.last_name}</td>
                                        <td style="border: 1px solid #ddd; padding: 10px;">${order.user.email}</td>
                                        <td style="border: 1px solid #ddd; padding: 10px;">
                                        ${order.address.line_1},${order.address.line_2},${order.address.city.name}
</td>
                                        <td style="border: 1px solid #ddd; padding: 10px;">${order.created_at}</td>
                                    </tr>`;
            order_container.innerHTML += table_data;
        });
        document.getElementById("searchInput").value="";
    }else{
        swal("Error","Loading Order History Failed", "error");

    }
}

async function selectFilter() {
    const sort_id = document.getElementById("filterDropdown").value;
    const sort = {
        sort_id: sort_id
    };
    const sortJSON = JSON.stringify(sort);
    const response = await fetch(
            "SortOrderData",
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
            const order_container = document.getElementById("order-container");
            order_container.innerHTML = "";
            json.orderList.forEach(order => {
            let table_data = `<tr style="background-color: #fffde0;">
                                        <td style="border: 1px solid #ddd; padding: 10px;">${order.id}</td>
                                        <td style="border: 1px solid #ddd; padding: 10px;">${order.user.first_name}</td>
                                        <td style="border: 1px solid #ddd; padding: 10px;">${order.user.last_name}</td>
                                        <td style="border: 1px solid #ddd; padding: 10px;">${order.user.email}</td>
                                        <td style="border: 1px solid #ddd; padding: 10px;">
                                        ${order.address.line_1},${order.address.line_2},${order.address.city.name}
</td>
                                        <td style="border: 1px solid #ddd; padding: 10px;">${order.created_at}</td>
                                    </tr>`;
            order_container.innerHTML += table_data;
        });
        }else{
             swal("Error", json.message, "warning");
        }
    }else{
         swal("Error", "Sorting the Order Details Failed", "warning");
    }
}