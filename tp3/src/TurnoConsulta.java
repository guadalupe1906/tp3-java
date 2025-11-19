import java.time.LocalDateTime;

public class TurnoConsulta {
    private estudiante estudiante;
    private String motivo;
    private LocalDateTime horaLlegada;
    private int duracionEstimada; // en minutos

    public TurnoConsulta(estudiante estudiante, String motivo, LocalDateTime horaLlegada, int duracionEstimada) {
        this.estudiante = estudiante;
        this.motivo = motivo;
        this.horaLlegada = horaLlegada;
        this.duracionEstimada = duracionEstimada;
    }

    public estudiante getEstudiante() {
        return estudiante;
    }
    
    public String getMotivo() {
        return motivo;
    }

    public LocalDateTime getHoraLlegada() {
        return horaLlegada;
    }

    public int getDuracionEstimada() {
        return duracionEstimada;
    }

    @Override
    public String toString() {
        return "TurnoConsulta{" +
                "estudiante=" + estudiante +
                ", motivo='" + motivo + '\'' +
                ", horaLlegada=" + horaLlegada +
                ", duracionEstimada=" + duracionEstimada +
                '}';
    }
}
