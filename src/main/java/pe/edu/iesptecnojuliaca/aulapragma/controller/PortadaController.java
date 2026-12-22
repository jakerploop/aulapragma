package pe.edu.iesptecnojuliaca.aulapragma.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import pe.edu.iesptecnojuliaca.aulapragma.service.CursoService;

@Controller
public class PortadaController {

    private final CursoService cursoService;

    public PortadaController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @GetMapping("/")
    public String portada(Model model) {
        model.addAttribute("cursosDestacados", cursoService.listarDestacados());
        model.addAttribute("totalCursos", cursoService.listarCursos().size());
        return "index";
    }

    @GetMapping("/cursos")
    public String catalogo(Model model) {
        model.addAttribute("cursos", cursoService.listarCursos());
        return "cursos";
    }
}
