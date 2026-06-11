document.addEventListener("DOMContentLoaded", () => {

    const buscador = document.getElementById("buscador");

    if (!buscador) return;

    buscador.addEventListener("keyup", function () {

        const filtro = this.value.toLowerCase();

        const filas = document.querySelectorAll("tbody tr");

        filas.forEach(fila => {

            
            const nombre = fila.children[1].textContent.toLowerCase();

            if (nombre.includes(filtro)) {
                fila.style.display = "";
            } else {
                fila.style.display = "none";
            }

        });

    });

});