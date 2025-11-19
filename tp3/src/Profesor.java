

public class Profesor extends persona implements MiembroUniversidad {
    String especialidad;
    int anosExperiencia;
    ListaEnlazada<String> MateriasAsignadas = new ListaEnlazada<>();
    private Cola<TurnoConsulta> colaConsultas;
    
    // Constructor que delega los atributos comunes a la superclase
    public Profesor(String n, String a, int e, String d, String especialidad, int anosExperiencia, String materiasAsignadas) {
        super(n, a, e, d);
        this.especialidad = especialidad;
        this.anosExperiencia = anosExperiencia;
        this.MateriasAsignadas = new ListaEnlazada<>();
        this.colaConsultas = new Cola<>();
    }

   
    // Getters y setters
    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public int getAnosExperiencia() {
        return anosExperiencia;
    }

    public void setAnosExperiencia(int anosExperiencia) {
        this.anosExperiencia = anosExperiencia;
    }

  
      
    
    @Override
    public String toString() {
        return super.toString()
        +"\n Especialidad:" + especialidad
        +"\n Anos de Experiencia:" + anosExperiencia
        +"\n Materias Asignadas:"+ MateriasAsignadas;

    }
    @Override
    public String ObtenerRol() {
        return "Profesor - ";
    }

    // ================================
    //  COLA DE CONSULTAS
    // ================================

    public void agregarEstudianteACola(TurnoConsulta turno) {
        if (turno == null) return;
        colaConsultas.insertar(turno);
    }

    public TurnoConsulta atenderSiguienteEstudiante() {
        return colaConsultas.quitar();
    }

    public TurnoConsulta verSiguienteEnCola() {
        return colaConsultas.verPrimero();
    }

    public int cantidadEnCola() {
        return colaConsultas.size();
    }

    @Override   
    public String obtenerInformacionRelevante() {
        return ObtenerRol() + "Especialidad: " + especialidad + ", Años de Experiencia: " + anosExperiencia;
    }
}

    





    
