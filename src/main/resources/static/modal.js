const detalles = {

    "Vortex Runner X1": {
        tallas: "38 - 42",
        material: "Malla transpirable",
        color: "Blanco con detalles plateados",
        uso: "Running"
    },

    "Apex Trainer": {
        tallas: "39 - 44",
        material: "Malla deportiva",
        color: "Negro con detalles plomos y Blanco",
        uso: "Gimnasio"
    },

    "NeoFlow": {
        tallas: "37 - 42",
        material: "Malla fresca",
        color: "Plomo con verde",
        uso: "Casual"
    },

    " Acuario Pro": {
        tallas: "37 - 42",
        material: "Malla transpirable",
        color: "Verde acuarino con detalles negros",
        uso: "Running"
    },

    "Royal Air Zoom": {
        tallas: "37 - 45",
        material: "Malla tecnica",
        color: "Blanco con detalles celestes",
        uso: "Gimnasio"
    },

    "Royal Red": {
        tallas: "37 - 42",
        material: "Malla transpirable",
        color: "Rojo con plomo",
        uso: "Running"
    },

    " Royal Clasico": {
        tallas: "37 - 43",
        material: "Cuero y malla",
        color: "Azul con toques acuerinos",
        uso: "Casual"
    },

    " Royal Clasico militar": {
        tallas: "39 - 42",
        material: "Gamusa",
        color: "Marrón con detalles Verdes Oscuros",
        uso: "Casual"
    },

    " Royal Clasico Dark": {
        tallas: "37 - 42",
        material: "Cuero sintético",
        color: "Negro con plomo",
        uso: "Casual"
    },
    "Black Mamba": {
        tallas: "37 - 42",
        material: "Cuero sintético",
        color: "Negro con plomo",
        uso: "Casual"
    }

};
const productoModal = document.getElementById('productoModal');

productoModal.addEventListener('show.bs.modal', function(event){

    const button = event.relatedTarget;

    const nombre = button.getAttribute('data-nombre');
    const imagen = button.getAttribute('data-imagen');
    const precio = button.getAttribute('data-precio');
    const descripcion = button.getAttribute('data-descripcion');

    document.getElementById('modalNombre').textContent = nombre;

    document.getElementById('modalImagen').src = '/img/' + imagen;

    document.getElementById('modalPrecio').textContent = 'S/ ' + precio;

    document.getElementById('modalDescripcion').textContent = descripcion;

    const info = detalles[nombre];

    if (info) {

        document.getElementById('modalTallas').textContent =
            info.tallas;

        document.getElementById('modalMaterial').textContent =
            info.material;

        document.getElementById('modalColor').textContent =
            info.color;

        document.getElementById('modalUso').textContent =
            info.uso;

    } else {

        document.getElementById('modalTallas').textContent =
            "No disponible";

        document.getElementById('modalMaterial').textContent =
            "No disponible";

        document.getElementById('modalColor').textContent =
            "No disponible";

        document.getElementById('modalUso').textContent =
            "No disponible";
    }

});