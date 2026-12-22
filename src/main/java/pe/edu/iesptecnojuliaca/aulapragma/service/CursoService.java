package pe.edu.iesptecnojuliaca.aulapragma.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import pe.edu.iesptecnojuliaca.aulapragma.model.Curso;
import pe.edu.iesptecnojuliaca.aulapragma.repository.CursoRepository;

@Service
public class CursoService {

    private final CursoRepository cursoRepository;

    public CursoService(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    public List<Curso> listarCursos() {
        return cursoRepository.listar();
    }

    public List<Curso> listarDestacados() {
        return cursoRepository.listar().stream().limit(3).toList();
    }

    public Optional<Curso> buscarPorId(int id) {
        return cursoRepository.buscarPorId(id);
    }
}
