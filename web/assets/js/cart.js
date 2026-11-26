async function loadCartItems() {
    const response = await fetch("LoadCartItems");
    if (response.ok) {
        const json = await response.json();
        if (json.status) {
            console.log(json);
            const cart_item_container = document.getElementById("cart-item-container");
            cart_item_container.innerHTML = "";

            let total = 0;
            let totalQty = 0;

            json.cartItems.forEach(cart => {
                let productSubTotal = cart.product.price * cart.qty;
                total += productSubTotal;
                totalQty += cart.qty;
                let tableData = `<tr>
                                                <td class="li-product-remove"><button class="btn btn-dark" onclick="removeFromCart(${cart.id});"><i class="fa fa-times"></i></button></td>
                                                <td class="li-product-thumbnail">
<a href="#"><img src="product-images\\${cart.product.id}\\image1.png" alt="Li's Product Image" style="width: 100px; height: 100px; object-fit: cover;"></a></td>
                                                <td class="li-product-name"><a>${cart.product.title}</a></td>
                                                <td class="li-product-price"><span class="amount">
${new Intl.NumberFormat(
                        "en-US",
                        {minimumFractionDigits: 2})
                        .format(cart.product.price)}

</span></td>
                                                <td>
                                                    <div class="single-add-to-cart">
                                                        
                                                            <div class="quantity">
                                                                
                                                                <div class="cart-plus-minus">
                                                                    
    <input type="number" class="form-control" min="1" value="${cart.qty}" readonly="">
                                                                </div>
                                                            </div>
                                                        
                                                    </div>
                                                </td>
                                                <td class="product-subtotal">Rs.<span class="amount">${new Intl.NumberFormat(
                        "en-US",
                        {minimumFractionDigits: 2})
                        .format(productSubTotal)}</span></td>
                                            </tr>`;
                cart_item_container.innerHTML += tableData;


            });
            document.getElementById("products-subTotal").innerHTML = "Rs." + new Intl.NumberFormat(
                    "en-US",
                    {minimumFractionDigits: 2})
                    .format(total);
            document.getElementById("products-Total").innerHTML = "Rs." + new Intl.NumberFormat(
                    "en-US",
                    {minimumFractionDigits: 2})
                    .format(total);
        } else {

        }
    } else {

    }
}

async function removeFromCart(productId) {
    const data = {
        productId: productId
    };
    const dataJSON = JSON.stringify(data);
    const response = await fetch("RemoveProductFromCart",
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
        if (json.status) {
            swal({
                title: "Success",
                text: "Product removed from the cart Successfully",
                icon: "success",
                timer: 3000, // time in milliseconds (3000ms = 3 seconds)
                buttons: false // disables the "OK" button
            }).then(() => {
                window.location.reload();
            });
            

        } else {
            swal("Error", json.message, "warning");
        }
    } else {
        swal("Error", "Product cart is Empty. Please add Products to cart", "warning");
    }

}

function subTotalChange() {
    loadCartItems();
}

async function checkSessionCart() {
    const popup = new Notification();
    const response = await fetch("CheckSessionCart");
    if (!response.ok) {
        popup.error({
            message: "Somthing went wrong! Try again Shortly!"
        });
    }
}