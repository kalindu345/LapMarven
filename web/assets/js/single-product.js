async function loadData() {
    const searchParams = new URLSearchParams(window.location.search);
    if (searchParams.has("id")) {
        const productId = searchParams.get("id");
        const response = await fetch("LoadSingleProduct?id=" + productId);

        if (response.ok) {
            const json = await response.json();
            if (json.status) {
                console.log(json);
                document.getElementById("image1").src = "product-images\\" + json.product.id + "\\image1.png";
                document.getElementById("image2").src = "product-images\\" + json.product.id + "\\image2.png";
                document.getElementById("image3").src = "product-images\\" + json.product.id + "\\image3.png";
                document.getElementById("thumb-image1").src = "product-images\\" + json.product.id + "\\image1.png";
                document.getElementById("thumb-image2").src = "product-images\\" + json.product.id + "\\image2.png";
                document.getElementById("thumb-image3").src = "product-images\\" + json.product.id + "\\image3.png";
                document.getElementById("image1-a").href = "product-images\\" + json.product.id + "\\image1.png";
                document.getElementById("image2-a").href = "product-images\\" + json.product.id + "\\image2.png";
                document.getElementById("image3-a").href = "product-images\\" + json.product.id + "\\image3.png";
                document.getElementById("product-title").innerHTML = json.product.title;

                document.getElementById("product-price").innerHTML = new Intl.NumberFormat(
                        "en-US",
                        {minimumFractionDigits: 2}).format(json.product.price);
                document.getElementById("product-description").innerHTML = json.product.description;
                document.getElementById("product-condition").innerHTML = "Condition : " + json.product.quality.name;
                document.getElementById("product-cpu").innerHTML = "Manufacture of the CPU : " + json.product.cpu.name;
                document.getElementById("product-ram").innerHTML = "RAM Storage : " + json.product.ram.name;
                document.getElementById("product-graphic-brand").innerHTML = "Graphics Brand : " + json.product.graphicBrand.name;
                document.getElementById("product-resolution").innerHTML = "Resolution : " + json.product.resolution.name;
                document.getElementById("product-storage").innerHTML = "Storage : " + json.product.storage.name;
                
                const addToCartMain = document.getElementById("add-to-cart-main");
                addToCartMain.addEventListener(
                        "click", (e) => {
                    addToCart(json.product.id, document.getElementById("add-to-cart-qty").value);
                    e.preventDefault();
                });
                const wishlist_main = document.getElementById("wishlist-main");
                wishlist_main.addEventListener(
                        "click", (e) => {
                    addToWishlist(json.product.id);
                    e.preventDefault();
                }
                        );

                let similer_product_main = document.getElementById("similar-product-main");
                let productHtml = document.getElementById("similar-product");
                similer_product_main.innerHTML="";
                
                json.productList.forEach(item => {
                    let productCloneHtml = productHtml.cloneNode(true);
                     productCloneHtml.querySelector("#similar-product-title").innerHTML = item.title;
                    productCloneHtml.querySelector("#similar-product-price").innerHTML = new Intl.NumberFormat(
                            "en-US",
                            {minimumFractionDigits: 2}).format(item.price);
                   productCloneHtml.querySelector("#similar-product-a4").href="single-product.html?id=" + item.id;
                   
                   productCloneHtml.querySelector("#similar-product-a1").addEventListener(
                            "click", (e) => {
                        addToCart(item.id, 1);
                        e.preventDefault();

                    });
                    productCloneHtml.querySelector("#similar-product-a2").href="single-product.html?id=" + item.id;
                    productCloneHtml.querySelector("#similar-product-a3").addEventListener(
                            "click", (e) => {
                        addToWishlist(item.id);
                        e.preventDefault();

                    });
                    
                    productCloneHtml.querySelector("#similar-product-image").src="product-images\\" + item.id + "\\image1.png";
                    similer_product_main.appendChild(productCloneHtml);
                });
                
                
                
            } else {
                window.location = "index.html";
            }
        } else {
            window.location = "index.html";
        }
    }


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