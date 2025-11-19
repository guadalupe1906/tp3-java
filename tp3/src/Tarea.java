import java.time.LocalDate;

public class Tarea {
    private String descripcion;
    private Materia materia;
    private LocalDate fechaLimite;
    private int prioridad; // mayor valor = mayor prioridad

    public Tarea(String descripcion, Materia materia, LocalDate fechaLimite, int prioridad) {
        this.descripcion = descripcion;
        this.materia = materia;
        this.fechaLimite = fechaLimite;
        this.prioridad = prioridad;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Materia getMateria() {
        return materia;
    }

    public LocalDate getFechaLimite() {
        return fechaLimite;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setMateria(Materia materia) {
        this.materia = materia;
    }

    public void setFechaLimite(LocalDate fechaLimite) {
        this.fechaLimite = fechaLimite;
    }

    public void setPrioridad(int prioridad) {
        this.prioridad = prioridad;
    }

    @Override
    public String toString() {
        return "Tarea{descripcion='" + descripcion + '\'' +
                ", materia=" + materia +
                ", fechaLimite=" + fechaLimite +
                ", prioridad=" + prioridad +
                '}';
    }
}
