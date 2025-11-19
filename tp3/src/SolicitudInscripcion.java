import java.time.LocalDateTime;

public class SolicitudInscripcion {
    public enum Estado { PENDIENTE, APROBADA, RECHAZADA }

    private estudiante estudiante;
    private Materia materia;
    private LocalDateTime fechaSolicitud;
    private Estado estado;

    public SolicitudInscripcion(estudiante estudiante, Materia materia, LocalDateTime fechaSolicitud) {
        this.estudiante = estudiante;
        this.materia = materia;
        this.fechaSolicitud = fechaSolicitud;
        this.estado = Estado.PENDIENTE;
    }

    public estudiante getEstudiante() {
        return estudiante;
    }

    public Materia getMateria() {
        return materia;
    }

    public LocalDateTime getFechaSolicitud() {
        return fechaSolicitud;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "SolicitudInscripcion{" +
                "estudiante=" + estudiante +
                ", materia=" + materia +
                ", fechaSolicitud=" + fechaSolicitud +
                ", estado=" + estado +
                '}';
    }
}
