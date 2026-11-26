async function loadUserOrders() {
    const response = await fetch("LoadUserOrderHistory");
    if (response.ok) {
        const json = await response.json();
        console.log(json);
        const user_order_container = document.getElementById("user-order-container");
        user_order_container.innerHTML = "";

        json.forEach(orderItem => {
            let table_data = `<tr style="background-color: #fffde0;">
                                        <td style="border: 1px solid #ddd; padding: 10px;">${orderItem.id}</td>
                                        <td style="border: 1px solid #ddd; padding: 10px;">${orderItem.product.title}</td>
                                        <td style="border: 1px solid #ddd; padding: 10px;">${orderItem.qty}</td>
                                        <td style="border: 1px solid #ddd; padding: 10px;">${orderItem.order.created_at}</td>
                                    </tr>`;
            user_order_container.innerHTML += table_data;
        });
    }
}



