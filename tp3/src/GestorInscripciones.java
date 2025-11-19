public class GestorInscripciones {
    private Cola<SolicitudInscripcion> solicitudesPendientes;

    public GestorInscripciones() {
        this.solicitudesPendientes = new Cola<>();
    }

    public void agregarSolicitud(SolicitudInscripcion solicitud) {
        solicitudesPendientes.insertar(solicitud);
    }

    public SolicitudInscripcion procesarSiguienteSolicitud() {
        return solicitudesPendientes.quitar();
    }

    public SolicitudInscripcion verSiguienteSolicitud() {
        return solicitudesPendientes.verPrimero();
    }

    public int cantidadSolicitudesPendientes() {
        return solicitudesPendientes.size();
    }
}
