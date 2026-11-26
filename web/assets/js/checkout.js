// Payment completed. It can be a successful failure.
payhere.onCompleted = function onCompleted(orderId) {

    swal({
        title: "Success",
        text: "Payment completed. OrderId: " + orderId,
        icon: "success",
        timer: 5000, // time in milliseconds (3000ms = 3 seconds)
        buttons: false // disables the "OK" button
    }).then(() => {
        window.location = "index.html";
    });
};

// Payment window closed
payhere.onDismissed = function onDismissed() {
    // Note: Prompt user to pay again or show an error page
    console.log("Payment dismissed");
};

// Error occurred
payhere.onError = function onError(error) {
    // Note: show an error page
    console.log("Error:" + error);
};

async function loadCheckoutData() {
    const response = await fetch("LoadCheckoutData");
    if (response.ok) {
        const json = await response.json();
        if (json.status) {
            console.log(json);
            const userAddress = json.userAddress;
            const cityList = json.cityList;
            const cartItems = json.cartList;
            const deliveryTypes = json.deliveryTypes;

            let city_select = document.getElementById("city-select");

            cityList.forEach(city => {
                let option = document.createElement("option");
                option.value = city.id;
                option.innerHTML = city.name;
                city_select.appendChild(option);
            });
            const current_address_checkbox = document.getElementById("checkbox1");
            current_address_checkbox.addEventListener("change", function () {

                let first_name = document.getElementById("first-name");
                let last_name = document.getElementById("last-name");
                let line_one = document.getElementById("line-one");
                let line_two = document.getElementById("line-two");
                let postal_code = document.getElementById("postal-code");
                let mobile = document.getElementById("mobile");

                if (current_address_checkbox.checked) {
                    first_name.value = userAddress.user.first_name;
                    last_name.value = userAddress.user.last_name;
                    city_select.value = userAddress.city.id;
                    city_select.disabled = true;
                    city_select.dispatchEvent(new Event("change"));
                    line_one.value = userAddress.line_1;
                    line_two.value = userAddress.line_2;
                    postal_code.value = userAddress.postal_code;
                    mobile.value = userAddress.mobile;
                } else {
                    first_name.value = "";
                    last_name.value = "";
                    city_select.value = 0;
                    city_select.disabled = false;
                    city_select.dispatchEvent(new Event("change"));
                    line_one.value = "";
                    line_two.value = "";
                    postal_code.value = "";
                    mobile.value = "";
                }
            });

            let checkout_tbody = document.getElementById("checkout-tbody");
            let checkout_product = document.getElementById("checkout-product");
            checkout_tbody.innerHTML = "";
            let total = 0;
            let item_count = 0;
            cartItems.forEach(cart => {
                let checkout_product_clone = checkout_product.cloneNode(true);
                checkout_product_clone.querySelector("#product-name").innerHTML = cart.product.title;
                checkout_product_clone.querySelector("#product-qty").innerHTML = cart.qty;
                item_count += cart.qty;
                checkout_tbody.appendChild(checkout_product_clone);

                let item_sub_total = Number(cart.qty) * Number(cart.product.price);
                checkout_product_clone.querySelector("#product-total").innerHTML = "Rs." + new Intl.NumberFormat(
                        "en-US",
                        {minimumFractionDigits: 2})
                        .format(item_sub_total);
                total += item_sub_total;

            });

            document.getElementById("cart-total").innerHTML = "Rs." + new Intl.NumberFormat(
                    "en-US",
                    {minimumFractionDigits: 2})
                    .format(total);

            let shipping_charges = 0;
            city_select.addEventListener("change", (e) => {
                let cityName = city_select.options[city_select.selectedIndex].innerHTML;
                if (cityName === "Colombo") {
                    shipping_charges = item_count * deliveryTypes[0].price;
                } else {
                    // out of colombo
                    shipping_charges = item_count * deliveryTypes[1].price;
                }

                document.getElementById("cart-shipping-total").innerHTML = "Rs." + new Intl.NumberFormat(
                        "en-US",
                        {minimumFractionDigits: 2})
                        .format(shipping_charges);

                document.getElementById("cart-final-total").innerHTML = "Rs." + new Intl.NumberFormat(
                        "en-US",
                        {minimumFractionDigits: 2})
                        .format(shipping_charges + total);

            });
        } else {

        }
    }
}

async function checkout() {
    let checkbox1 = document.getElementById("checkbox1").checked;
    let first_name = document.getElementById("first-name");
    let last_name = document.getElementById("last-name");
    let city_select = document.getElementById("city-select");
    let line_one = document.getElementById("line-one");
    let line_two = document.getElementById("line-two");
    let postal_code = document.getElementById("postal-code");
    let mobile = document.getElementById("mobile");

    let data = {
        isCurrentAddress: checkbox1,
        firstName: first_name.value,
        lastName: last_name.value,
        citySelect: city_select.value,
        lineOne: line_one.value,
        lineTwo: line_two.value,
        postalCode: postal_code.value,
        mobile: mobile.value
    };
    let dataJSON = JSON.stringify(data);

    const response = await fetch("CheckOut", {
        method: "POST",
        header: {
            "Content-type": "application/json"
        },
        body: dataJSON

    });
    if (response.ok) {
        const json = await response.json();
        if (json.status) {
            console.log(json);
            //payhere process
            payhere.startPayment(json.payhereJson);
        } else {
            swal("Error", "something went wrong", "warning");
        }
    } else {
        swal("Error", "something went wrong", "error");
    }

}