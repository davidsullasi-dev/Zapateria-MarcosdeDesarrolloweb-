document.addEventListener('DOMContentLoaded', () => {

    let carrito = JSON.parse(localStorage.getItem('carrito')) || [];

    const botones = document.querySelectorAll('.agregar-carrito');

    botones.forEach(btn => {

        btn.addEventListener('click', () => {

            const producto = {

                id: btn.dataset.id,
                nombre: btn.dataset.nombre,
                precio: parseFloat(btn.dataset.precio)

            };

            const existente = carrito.find(p => p.id === producto.id);

            if (existente) {
                existente.cantidad += 1;
            } else {
                carrito.push({
                    ...producto,
                    cantidad: 1
                });
            }

            localStorage.setItem('carrito', JSON.stringify(carrito));

            actualizarBadge();

            renderCarrito();

            alert(producto.nombre + ' agregado al carrito');

        });

    });

    function actualizarBadge(){

        const badge = document.getElementById('cart-badge');

        if(!badge) return;

        badge.textContent = carrito.length;

        badge.classList.toggle('d-none', carrito.length === 0);
    }

    function renderCarrito(){

        const container = document.getElementById('cart-items-container');

        const totalDiv = document.getElementById('cart-total');

        const empty = document.getElementById('cart-empty');

        if(!container) return;

        container.innerHTML = '';

        
        if(carrito.length === 0){

            empty.style.display = 'block';

            totalDiv.textContent = 'Total: S/ 0';

            return;
        }

        empty.style.display = 'none';

        let total = 0;

        carrito.forEach((producto, index) => {

            total += producto.precio * producto.cantidad;

            const item = document.createElement('div');

            item.className =
                'd-flex justify-content-between align-items-center border-bottom py-2';

            item.innerHTML = `

                <div>

                    <h6 class="mb-0">${producto.nombre}</h6>

                   <small class="text-muted">
                    S/ ${producto.precio} x ${producto.cantidad}
                </small>

                </div>

                <button class="btn btn-danger btn-sm eliminar-item"
                        data-index="${index}">

                    <i class="bi bi-trash"></i>

                </button>
            `;

            container.appendChild(item);
        });

        totalDiv.textContent = 'Total: S/ ' + total;

        const eliminarBtns =
            document.querySelectorAll('.eliminar-item');

        eliminarBtns.forEach(btn => {

            btn.addEventListener('click', () => {

                const index = btn.dataset.index;

                carrito.splice(index, 1);

                localStorage.setItem(
                    'carrito',
                    JSON.stringify(carrito)
                );

                actualizarBadge();

                renderCarrito();

            });

        });

    }

    actualizarBadge();

    renderCarrito();

});