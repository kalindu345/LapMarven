async function loadWishlistItems() {
    const response = await fetch("LoadWishlistItems");
    if (response.ok) {
        const json = await response.json();
        if (json.status) {
            console.log(json);
            const wishlist_item_container = document.getElementById("wishlist-container");
            wishlist_item_container.innerHTML = "";
            json.wishlistItems.forEach(wishlistitem => {
                let table_data = `<td class="li-product-remove"><button type="button" class="btn btn-dark" onclick="removeFromWishlist(${wishlistitem.id});"><i class="fa fa-times"></i></button></td>
                                                <td class="li-product-thumbnail"><img
                                                            src="product-images\\${wishlistitem.product.id}\\image1.png" alt=""style="width: 100px; height: 100px; object-fit: cover;"></a</td>
                                                <td class="li-product-name">${wishlistitem.product.title}</td>
                                                <td class="li-product-price"><span class="amount">Rs.
${new Intl.NumberFormat(
                        "en-US",
                        {minimumFractionDigits: 2})
                        .format(wishlistitem.product.price)}
</span></td>

                                                <td class="li-product-add-cart"><button type="submit" class="btn btn-dark" onclick="addToCart(${wishlistitem.product.id},1)">add to cart</button></td>`;
                wishlist_item_container.innerHTML += table_data;

            });
        } else {

        }
    }
}


async function addToCart(productId, qty) {
    const response = await fetch("AddToCart?prId=" + productId + "&qty=" + qty);
    if (response.ok) {
        const json = await response.json();
        if (json.status) {
            swal("Success", json.message, "success");
        } else {
            swal("Error", "Something went wrong !", "warning");
        }
    } else {
        swal("Error", "Something went wrong !", "warning");
    }
}


async function removeFromWishlist(wishlistId) {
    const data = {
        wishlistId: wishlistId
    };
    const dataJSON = JSON.stringify(data);
    const response = await fetch("RemoveProductFromWishlist",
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
                text: "Product removed from the Wishlist Successfully",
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
        swal("Error", "Product deletion failed", "warning");
    }

}


