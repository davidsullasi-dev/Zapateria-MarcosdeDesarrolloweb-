package com.example.zapatillas;

import com.example.zapatillas.model.Producto;
import com.example.zapatillas.repository.ProductoRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import com.example.zapatillas.model.Categoria;
import com.example.zapatillas.repository.CategoriaRepository;
import com.example.zapatillas.model.Usuario;
import com.example.zapatillas.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class ZapatillasApplication {

	public static void main(String[] args) {
		SpringApplication.run(ZapatillasApplication.class, args);
	}

	@Bean
	CommandLineRunner cargarDatos(
			ProductoRepository productoRepository,
			CategoriaRepository categoriaRepository) {
			
			if (categoriaRepository.count() == 0) {

		Categoria running =
				categoriaRepository.save(
						new Categoria("Running"));

		Categoria gimnasio =
				categoriaRepository.save(
						new Categoria("Gimnasio"));

		Categoria casual =
				categoriaRepository.save(
						new Categoria("Casual"));

		productoRepository.save(
				new Producto(
						"Vortex Runner X1",
						"Running alto rendimiento",
						180,
						"VortexR1.jpg",
						running));

		productoRepository.save(
				new Producto(
						"Apex Trainer",
						"Para gimnasio",
						150,
						"ApexT2.jpg",
						gimnasio));

		productoRepository.save(
				new Producto(
						"NeoFlow",
						"Casual moderno",
						220,
						"NeoF3.jpg",
						casual));
}
		return args -> {

			if (productoRepository.count() == 0) {

				productoRepository.save(
					new Producto(
						"Vortex Runner X1",
						"Running alto rendimiento",
						180,
						"VortexR1.jpg"
					)
				);

				productoRepository.save(
					new Producto(
						"Apex Trainer",
						"Para gimnasio",
						150,
						"ApexT2.jpg"
					)
				);

				productoRepository.save(
					new Producto(
						"NeoFlow",
						"Casual moderno",
						220,
						"NeoF3.jpg"
					)
				);

				System.out.println("Productos cargados correctamente");
			}
		};
	}
	@Bean
	CommandLineRunner cargarUsuarios(
        UsuarioRepository usuarioRepository,
        PasswordEncoder passwordEncoder) {

    return args -> {

        if (usuarioRepository.count() == 0) {

            Usuario usuario = new Usuario(
                    "Piero",
                    "user@gmail.com",
                    passwordEncoder.encode("1234")
            );

            usuarioRepository.save(usuario);

            System.out.println("Usuario inicial creado");
        }
    };
}
}
