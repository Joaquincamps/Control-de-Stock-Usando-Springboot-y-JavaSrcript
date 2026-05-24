
const URLgetMapping = 'http://localhost:8080/api/control/';

async function listarProductos() {
    const urlListarProductos = URLgetMapping + 'listar/productos';
    try {
        const response = await fetch(urlListarProductos, {
            "method": "GET",
            "headers": {
                'Content-Type': 'application/json'
            }
        })
        if (!response.ok) {
            throw new Error("Error al conectar con la API")
        }
        const data = await response.json();
        let body = '';
        data.forEach(task => {
            const stockBadge = task.stock < 10 ? 'bg-danger' : 'bg-success';
            const fecha = task.fechaDeMovimiento
                ? new Date(task.fechaDeMovimiento).toLocaleDateString()
                : '-';

            body += `
            <tr>
                <td class="ps-4 fw-bold">#${task.id}</td>
                <td>${task.nombre}</td>
                <td><span class="text-muted">${task.proveedor}</span></td>
                <td class="text-center">
                    <span id="stock_${task.id}" class="badge rounded-pill ${stockBadge}">${task.stock}</span>
                </td>
                <td>${fecha}</td>
                <td class="text-end pe-4">
                    <div class="d-flex justify-content-end align-items-center">
                        <div class="input-group input-group-sm" style="width: 220px;">
                            <input type="number" id="cantidad_${task.id}" class="form-control text-center" value="1" min="1">
                            <button class="btn btn-outline-danger" type="button" onclick="reducir(${task.id})">
                                <i class="bi bi-dash-lg"></i>
                            </button>
                            <button class="btn btn-outline-success" type="button" onclick="aumentar(${task.id})">
                                <i class="bi bi-plus-lg"></i>
                            </button>
                        </div>
                    </div>
                </td>
            </tr>`;
        });
        document.getElementById('cuerpoTabla').innerHTML = body;
    } catch (error) {
        console.log("Error al acceder a la API");
    }
}

async function aumentar(id) {
    let urlAumentar = URLgetMapping + `aumentar/stock/${id}`;
    try {
        let cantidad = document.getElementById(`cantidad_${id}`).value;
        const response = await fetch(urlAumentar, {
            "method": "POST",
            "headers": {
                'Content-Type': 'application/json'
            },
            "body": JSON.stringify(parseInt(cantidad))
        })
        if (!response.ok) {
            throw new Error("Error al conectar con la API");
        }
        await listarProductos();
    } catch (error) {
        console.log("Error al acceder a la API");
    }
}

async function reducir(id) {
    let urlReducir = URLgetMapping + `reducir/stock/${id}`;
    try {
        let valorReducir = document.getElementById(`cantidad_${id}`).value;
        let stockActual = document.getElementById(`stock_${id}`).textContent;
         if (parseInt(stockActual) === 0) {
            Swal.fire({
                icon: "error",
                title: "Oops...",
                text: "El Stock no se puede reducir"
            });
            return;
        }
        const response = await fetch(urlReducir, {
            "method": "POST",
            "headers": {
                'Content-Type': 'application/json'
            },
            "body": JSON.stringify(parseInt(valorReducir))
        })
        if (!response.ok) {
            throw new Error("Error en la respuesta de la API")
        }
        await listarProductos();
    } catch (error) {
        console.log("Error al acceder a la API")
    }
}


listarProductos();