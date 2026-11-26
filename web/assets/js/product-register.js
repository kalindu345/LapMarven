var modelList;


async function saveProduct() {

    const title = document.getElementById("title").value;
    const brandId = document.getElementById("brand").value;
    const modelId = document.getElementById("model").value;
    const conditionId = document.getElementById("condition").value;
    const cpuManufactureId = document.getElementById("cpuManufacture").value;
    const ramStorageId = document.getElementById("ramStorage").value;
    const graphicBrandId = document.getElementById("graphicBrand").value;
    const resolutionId = document.getElementById("resolution").value;
    const StorageId = document.getElementById("storage").value;
    const qty = document.getElementById("qty").value;
    const price = document.getElementById("price").value;
    const description = document.getElementById("description").value;

    const image1 = document.getElementById("img1").files[0];
    const image2 = document.getElementById("img2").files[0];
    const image3 = document.getElementById("img3").files[0];


    const form = new FormData();
    form.append("title", title);
    form.append("brandId", brandId);
    form.append("modelId", modelId);
    form.append("conditionId", conditionId);
    form.append("cpuManufactureId", cpuManufactureId);
    form.append("ramStorageId", ramStorageId);
    form.append("graphicBrandId", graphicBrandId);
    form.append("resolutionId", resolutionId);
    form.append("StorageId", StorageId);
    form.append("qty", qty);
    form.append("price", price);
    form.append("description", description);

    form.append("image1", image1);
    form.append("image2", image2);
    form.append("image3", image3);
    const response = await fetch(
            "SaveProduct",
            {
                method: "POST",
                body: form
            }

    );

    if (response.ok) {
        const json = await response.json();
        if (json.status) {
            document.getElementById("title").value = "";
            document.getElementById("brand").value = "0";
            document.getElementById("model").value = "0";
            document.getElementById("condition").value = "0";
            document.getElementById("cpuManufacture").value = "0";
            document.getElementById("ramStorage").value = "0";
            document.getElementById("graphicBrand").value = "0";
            document.getElementById("resolution").value = "0";
            document.getElementById("storage").value = "0";
            document.getElementById("qty").value = "0";
            document.getElementById("price").value = "0.00";
            document.getElementById("description").value = "";
            document.getElementById("i0").src = "assets/images/resources/empty_product.svg";
            document.getElementById("i1").src = "assets/images/resources/empty_product.svg";
            document.getElementById("i2").src = "assets/images/resources/empty_product.svg";

            document.getElementById("img1").value = "";
            document.getElementById("img2").value = "";
            document.getElementById("img3").value = "";

            swal("Success", "Product registered Successfully", "success");


        } else {
            swal("Error", json.message, "warning");
        }

    } else {
        swal("Warning", "Product registration failed");
    }
}


async function loadProductData() {
    const response = await fetch("loadProductData");
    if (response.ok) {
        const json = await response.json();

        if (json.status) { //if true
            loadSelect("brand", json.brandList, "name");
            modelList = json.modelList;
            loadSelect("condition", json.qualityList, "name");
            loadSelect("cpuManufacture", json.cpuList, "name");
            loadSelect("ramStorage", json.ramList, "name");
            loadSelect("graphicBrand", json.graphicBrandList, "name");
            loadSelect("resolution", json.resolutionList, "name");
            loadSelect("storage", json.storageList, "name");

        } else {
            swal("Warning", json.message);
        }
    } else {
        swal("Warning", "Product loading Failed");
    }
}

function loadSelect(selectId, list, property) {
    const select = document.getElementById(selectId);
    list.forEach(item => {
        const option = document.createElement("option");
        option.value = item.id;
        option.innerHTML = item[property];
        select.appendChild(option);
    });
}

function loadModels() {
    const brandId = document.getElementById("brand").value;

    const modelSelect = document.getElementById("model");
    modelSelect.length = 1;

    modelList.forEach(item => {
        if (item.brand.id == brandId) {
            const option = document.createElement("option");
            option.value = item.id;
            option.innerHTML = item.name;
            modelSelect.appendChild(option);
        }
    });
}
function loadImage1() {
    const image1 = document.getElementById("img1").files[0];
    const preview = document.getElementById("i0");

    const reader = new FileReader();
    reader.onload = function (e) {
        preview.src = e.target.result;
    };
    reader.readAsDataURL(image1);
}

function loadImage2() {
    const image2 = document.getElementById("img2").files[0];
    const preview = document.getElementById("i1");

    const reader = new FileReader();
    reader.onload = function (e) {
        preview.src = e.target.result;
    };
    reader.readAsDataURL(image2);
}
function loadImage3() {
    const image3 = document.getElementById("img3").files[0];
    const preview = document.getElementById("i2");

    const reader = new FileReader();
    reader.onload = function (e) {
        preview.src = e.target.result;
    };
    reader.readAsDataURL(image3);
}

