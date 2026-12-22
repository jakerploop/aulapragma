package pe.edu.iesptecnojuliaca.aulapragma.model;

/**
 * Curso del catalogo de AulaPragma (version inicial, semana 01).
 */
public class Curso {

    private final int id;
    private final String titulo;
    private final String resumen;
    private final String nivel;
    private final int duracionHoras;
    private final String instructor;

    public Curso(int id, String titulo, String resumen, String nivel, int duracionHoras, String instructor) {
        this.id = id;
        this.titulo = titulo;
        this.resumen = resumen;
        this.nivel = nivel;
        this.duracionHoras = duracionHoras;
        this.instructor = instructor;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getResumen() {
        return resumen;
    }

    public String getNivel() {
        return nivel;
    }

    public int getDuracionHoras() {
        return duracionHoras;
    }

    public String getInstructor() {
        return instructor;
    }
}
