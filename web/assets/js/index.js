async function loadIndexdata(){
     const response = await fetch("LoadIndexData");
     if(response.ok){
         const json= await response.json();
         if(json.status){
            loadNewProducts(json);
         }
     }
}

function loadNewProducts(json){
    const product_container=document.getElementById("product-container");
    product_container.innerHTML="";
    
    json.productList.forEach(item => {
        let product_card=`<div class="single-product-wrap" style="width: 250px; height: 470px; margin: 10px;">
                                    <div class="product-image" style="height: 200px; display: flex; align-items: center; justify-content: center;">
                                        <a href="single-product.html?id=${item.id}" id="product-a">
                                            <img src="product-images//${item.id}//image1.png" alt="Li's Product Image" id="product-img" style="width: 200px; height: 200px; object-fit: cover;">
                                        </a>
                                        <span class="sticker" id="product-condition">${item.quality.name}</span>
                                    </div>
                                    <div class="product_desc">
                                        <div class="product_desc_info">
                                            <div class="product-review">
                                                <h5 class="manufacturer text-danger" id="product-brand">
                                                    ${item.model.brand.name}
                                                </h5>

                                            </div>
                                            <p id="product-name" class="text-dark" style="font-size:20px;">${item.title}</p>
                                            <div class="price-box">
                                                <span class="new-price" id="product-price">Rs.${new Intl.NumberFormat(
                        "en-US",
                        {minimumFractionDigits: 2}).format(item.price)}</span>
                                            </div>
                                        </div>
                                        <div class="add-actions">
                                            <ul class="add-actions-link">
                                                <li class="add-cart active"><a onclick="addToCart(${item.id},1);">Add to cart</a></li>
                                                <li><a href="single-product.html?id=${item.id}" title="quick view" class="quick-view-btn"><i class="fa fa-eye"></i></a></li>
                                                <li><a class="links-details" onclick="addToWishlist(${item.id});" ><i class="fa fa-heart-o"></i></a></li>
                                            </ul>
                                        </div>
                                    </div>
                                </div>`;
        
        product_container.innerHTML+= product_card;
        
    });
}


async function addToCart(productId, qty) {
    const response = await fetch("AddToCart?prId=" + productId + "&qty=" + qty);
    if(response.ok){
        const json= await response.json();
        if(json.status){
           swal("Success", json.message, "success");
        }else{
           swal("Error", "Something went wrong !", "warning");
        }
    }else{
        swal("Error", "Something went wrong !", "warning");
    }
}

async function addToWishlist(productId){
    const response = await fetch("AddToWishlist?prId=" + productId);
    if(response.ok){
        const json= await response.json();
        if(json.status){
             swal("Success", "Product added to Wishlist successfully", "success");
        }else{
             swal("Warning", json.message, "warning");
        }
    }else{
        swal("Error", "Something went wrong !", "error");
    }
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