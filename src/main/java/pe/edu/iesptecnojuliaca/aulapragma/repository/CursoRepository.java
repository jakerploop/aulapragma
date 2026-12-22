package pe.edu.iesptecnojuliaca.aulapragma.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import pe.edu.iesptecnojuliaca.aulapragma.model.Curso;

/**
 * Repositorio en memoria del catálogo de cursos.
 */
@Repository
public class CursoRepository {

    private final List<Curso> cursos = List.of(
            new Curso(1, "Java desde cero",
                    "Aprende las bases de Java con retos prácticos y tu primer proyecto en consola.",
                    "Principiante", 20, "Carlos Pérez"),
            new Curso(2, "Spring Boot en práctica",
                    "Construye APIs REST y aplicaciones web con Spring Boot y buenas prácticas.",
                    "Intermedio", 30, "Ana Torres"),
            new Curso(3, "Testing y automatización funcional",
                    "Diseña casos de prueba y automatiza flujos funcionales con herramientas profesionales.",
                    "Intermedio", 28, "Dayvis Farfán")
    );

    public List<Curso> listar() {
        return cursos;
    }

    public Optional<Curso> buscarPorId(int id) {
        return cursos.stream()
                .filter(curso -> curso.getId() == id)
                .findFirst();
    }
}
