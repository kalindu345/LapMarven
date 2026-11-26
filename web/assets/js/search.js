async function loadData() {
    const response = await fetch("LoadFilterData");
    if (response.ok) {
        const json = await response.json();
        if (json.status) {
            console.log(json);
            loadOptions("brand", json.brandList, "name");
            loadOptions("condition", json.qualityList, "name");
            loadOptions("cpu", json.cpuList, "name");
            loadOptions("resolution", json.resolutionList, "name");

            updateProductView(json);
        }
    }
}
function loadOptions(prefix, dataList, property) {
    let options = document.getElementById(prefix + "-options");
    let li = document.getElementById(prefix + "-li");
    options.innerHTML = "";
    dataList.forEach(item => {
        let li_clone = li.cloneNode(true);
        li_clone.querySelector("#" + prefix + "-a").innerHTML = item[property];
        options.appendChild(li_clone);
    });

    const all_li = document.querySelectorAll("#" + prefix + "-options li");

    all_li.forEach(list => {
        list.addEventListener("click", function () {
            all_li.forEach(y => {
                y.classList.remove("chosen");
                y.querySelector("input[type='checkbox']").checked = false;
            });

            this.classList.add("chosen");
            this.querySelector("input[type='checkbox']").checked = true;
        });
    });
}



let st_pagination_button = document.getElementById("st-pagination-button");
let current_page = 0;

function updateProductView(json) {
    const product_container = document.getElementById("product-container");
    const product_container_sub = document.getElementById("product-container-sub");
    product_container.innerHTML = "";
    json.productList.forEach(product => {
        let product_clone = product_container_sub.cloneNode(true);
        product_clone.querySelector("#product-a").href = "single-product.html?id=" + product.id;
        product_clone.querySelector("#product-img").src = "product-images\\" + product.id + "\\image1.png";
        product_clone.querySelector("#product-condition").innerHTML = product.quality.name;
        product_clone.querySelector("#product-brand").innerHTML = product.model.brand.name;
        product_clone.querySelector("#product-name").innerHTML = product.title;
        product_clone.querySelector("#product-price").innerHTML = "Rs." + new Intl.NumberFormat(
                "en-US",
                {minimumFractionDigits: 2}).format(product.price);
        product_clone.querySelector("#product-add-to-cart").addEventListener("click", (e) => {
            addToCart(product.id, 1);
            e.preventDefault();
        });
        product_clone.querySelector("#product-wishlist").addEventListener("click", (e) => {
            addToWishlist(product.id);
            e.preventDefault();
        });
        
        product_clone.querySelector("#product-quick-view-a").href = "single-product.html?id=" + product.id;

        product_container.appendChild(product_clone);

    });

    let st_pagination_container = document.getElementById("st-pagination-container");
    let st_pagination_button_template = document.getElementById("st-pagination-button"); // Template outside the container

// Clear existing buttons
    st_pagination_container.innerHTML = "";

    let all_product_count = json.allProductCount;
    document.getElementById("resultsAmount").innerHTML="Showing "+ all_product_count  +" results";
    let product_per_page = 6;
    let pages = Math.ceil(all_product_count / product_per_page); // round up


// Previous Button
    if (current_page !== 0) {
        let st_pagination_button_prev = st_pagination_button_template.cloneNode(true);
        st_pagination_button_prev.innerHTML = "Prev";
        st_pagination_button_prev.style.display = "inline-block";
        

        st_pagination_button_prev.addEventListener("click", (e) => {
            current_page--;
            searchProduct(current_page * product_per_page);
            e.preventDefault();
        });
        st_pagination_container.appendChild(st_pagination_button_prev);
    }

// Page Number Buttons
    for (let i = 0; i < pages; i++) {
        let st_pagination_button_page = st_pagination_button_template.cloneNode(true);
        st_pagination_button_page.innerHTML = i + 1;
        st_pagination_button_page.style.display = "inline-block";
        
        st_pagination_button_page.addEventListener("click", (e) => {
            current_page = i;
            searchProduct(i * product_per_page);
            e.preventDefault();
        });

        if (i === Number(current_page)) {
            st_pagination_button_page.className = "axil-btn btn btn-warning btn-lg fw-bold ml--10";
           
        } else {
            st_pagination_button_page.className = "axil-btn btn btn-dark btn-lg ml--10";
            
        }

        st_pagination_container.appendChild(st_pagination_button_page);
    }

// Next Button
    if (current_page !== (pages - 1)) {
        let st_pagination_button_next = st_pagination_button_template.cloneNode(true);
        st_pagination_button_next.innerHTML = "Next";
        st_pagination_button_next.style.display = "inline-block";
        
        st_pagination_button_next.addEventListener("click", (e) => {
            current_page++;
            searchProduct(current_page * product_per_page);
            e.preventDefault();
        });
        st_pagination_container.appendChild(st_pagination_button_next);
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

async function searchProduct(firstResult) {
    const brand_name = document.getElementById("brand-options").querySelector(".chosen")?.querySelector("a").innerHTML;
    const condition_name = document.getElementById("condition-options").querySelector(".chosen")?.querySelector("a").innerHTML;
    const cpu_name = document.getElementById("cpu-options").querySelector(".chosen")?.querySelector("a").innerHTML;
    const resolution_name = document.getElementById("resolution-options").querySelector(".chosen")?.querySelector("a").innerHTML;

    const price_min = document.getElementById("custom-price-min").value;
    const price_max = document.getElementById("custom-price-max").value;

    const sort_value = document.getElementById("product-sort").value;

    const data = {
        firstResult: firstResult,
        brand_name: brand_name,
        condition_name: condition_name,
        cpu_name: cpu_name,
        resolution_name: resolution_name,
        price_min: price_min,
        price_max: price_max,
        sort_value: sort_value

    };

    const dataJSON = JSON.stringify(data);

    const response = await fetch("SearchProducts",
            {
                method : "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: dataJSON
            }

    );
    
    if(response.ok){
        const json= await response.json();
        if(json.status){
            console.log(json);
            updateProductView(json);
        }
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

function clearFilters(){
    window.location.reload();
}