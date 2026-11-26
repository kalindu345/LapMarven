async function loadBrandData() {
    const response = await fetch("BrandData");
    if (response.ok) {
        const json = await response.json();
        
        const brand = document.getElementById("brandSelect");
        json.forEach(item => {
            let option = document.createElement("option");
            option.innerHTML = item.name;
            option.value = item.id;
            brand.appendChild(option);
        });
    }
}


async function saveBrand() {
    const brandName = document.getElementById("brand").value;
    const brand = {
        brandName: brandName
    };
    const brandJSON = JSON.stringify(brand);
    const response = await fetch(
            "BrandRegister",
            {
                method: "POST",
                body: brandJSON,
                header: {
                    "Content-Type": "application/json"
                }
            }
    );

    if (response.ok) {
        const json = await response.json();
        if (json.status) {
            document.getElementById("brand").value = "";
            swal("Success", "Brand registered Successfully", "success");
        } else {
            swal("Error", json.message, "warning");
        }
    } else {
        swal("Error", "Brand Registration failed", "warning");
    }
}

async function saveCPU() {
    const cpu_manufacture = document.getElementById("cpu_manufacture").value;
    const cpu = {
        cpu_manufacture: cpu_manufacture
    };
    const cpuJSON = JSON.stringify(cpu);
    const response = await fetch(
            "CPURegister",
            {
                method: "POST",
                body: cpuJSON,
                header: {
                    "Content-Type": "application/json"
                }
            }
    );

    if (response.ok) {
        const json = await response.json();
        if (json.status) {
            document.getElementById("cpu_manufacture").value = "";
            swal("Success", "CPU Manufacture registered Successfully", "success");
        } else {
            swal("Error", json.message, "warning");
        }
    } else {
        swal("Error", "CPU Manufacture Registration failed", "warning");
    }
}

async function saveRAM() {
    const ram_storage = document.getElementById("ram_storage").value;
    const ram = {
        ram_storage: ram_storage
    };
    const ramJSON = JSON.stringify(ram);
    const response = await fetch(
            "RAMRegister",
            {
                method: "POST",
                body: ramJSON,
                header: {
                    "Content-Type": "application/json"
                }
            }
    );

    if (response.ok) {
        const json = await response.json();
        if (json.status) {
            document.getElementById("ram_storage").value = "";
            swal("Success", "Storage of RAM registered Successfully", "success");
        } else {
            swal("Error", json.message, "warning");
        }
    } else {
        swal("Error", "Storage of RAM Registration failed", "warning");
    }
}

async function saveGraphics() {
    const graphicCard = document.getElementById("graphicCard").value;
    const graphic = {
        graphicCard: graphicCard
    };
    const graphicCardJSON = JSON.stringify(graphic);
    const response = await fetch(
            "GraphicCardRegister",
            {
                method: "POST",
                body: graphicCardJSON,
                header: {
                    "Content-Type": "application/json"
                }
            }
    );

    if (response.ok) {
        const json = await response.json();
        if (json.status) {
            document.getElementById("graphicCard").value = "";
            swal("Success", "Graphic Card type registered Successfully", "success");
        } else {
            swal("Error", json.message, "warning");
        }
    } else {
        swal("Error", "Graphic Card type Registration failed", "warning");
    }
}

async function saveResolution(){
    const resolution_type = document.getElementById("resolution_type").value;
    const resolution = {
        resolution_type: resolution_type
    };
    const resolutionJSON = JSON.stringify(resolution);
    const response = await fetch(
            "ResolutionRegister",
            {
                method: "POST",
                body: resolutionJSON,
                header: {
                    "Content-Type": "application/json"
                }
            }
    );

    if (response.ok) {
        const json = await response.json();
        if (json.status) {
            document.getElementById("resolution_type").value = "";
            swal("Success", "Resolution type registered Successfully", "success");
        } else {
            swal("Error", json.message, "warning");
        }
    } else {
        swal("Error", "Resolution type Registration failed", "warning");
    }
}

async function saveStorage(){
    const storage_type = document.getElementById("storage_type").value;
    const storage = {
        storage_type: storage_type
    };
    const storageJSON = JSON.stringify(storage);
    const response = await fetch(
            "StorageRegister",
            {
                method: "POST",
                body: storageJSON,
                header: {
                    "Content-Type": "application/json"
                }
            }
    );

    if (response.ok) {
        const json = await response.json();
        if (json.status) {
            document.getElementById("storage_type").value = "";
            swal("Success", "Storage type registered Successfully", "success");
        } else {
            swal("Error", json.message, "warning");
        }
    } else {
        swal("Error", "Storage type Registration failed", "warning");
    }
}

async function saveModel(){
    const modelName=document.getElementById("modelName").value;
    const brandName=document.getElementById("brandSelect").value;
    
    const model={
        modelName:modelName,
        brandName:brandName
    };
    const modelJSON = JSON.stringify(model);
    const response = await fetch(
            "ModelRegister",
            {
                method: "POST",
                body: modelJSON,
                header: {
                    "Content-Type": "application/json"
                }
            }
    );
    if (response.ok) {
        const json = await response.json();
        if (json.status) {
            document.getElementById("modelName").value = "";
            document.getElementById("brandSelect").value=0;
            swal("Success", "Model registered Successfully", "success");
        } else {
            swal("Error", json.message, "warning");
        }
    } else {
        swal("Error", "Model Registration failed", "warning");
    }
}