import java.util.Objects;



public class estudiante extends persona implements MiembroUniversidad{


    private String carrera;
    private double promedio;
    private ListaEnlazada<Materia>  materias;
    private int cantidad;
    private Pila<Tarea> tareasPendientes;

    public estudiante(String n, String a, int e, String d, String carrera, double promedio) {
        super(n, a, e, d);
        this.carrera = carrera;
        this.promedio = promedio;
        this.materias = new ListaEnlazada<>();
        this.cantidad = 0;
        this.tareasPendientes = new Pila<>();
    }

    // GETTERS Y SETTERS
    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        if (promedio >= 0 && promedio <= 10) {
            this.promedio = promedio;
        } else {
            System.out.println("Error: el promedio debe estar entre 0 y 10.");
        }
    }

    // AGREGAR MATERIA A LA LISTA ENLAZADA
    public void agregarMateria(Materia nuevaMateria) {
        this.materias.agregar(nuevaMateria);
        cantidad++;
    }

    // ================================
    //  PROMEDIO RECURSIVO CON NODO
    // ================================
    public double calcularPromedioRecursivo() {
        double suma = calcularPromedioRecursivoNodo(materias.getPrimero(), 0);
        return (cantidad > 0) ? suma / cantidad : 0.0;
    }

    // MÉTODO RECURSIVO REAL
    private double calcularPromedioRecursivoNodo(Nodo<Materia> actual, double suma) {
        if (actual == null) return suma;  
        return calcularPromedioRecursivoNodo(actual.getSiguiente(), suma + actual.getDato().getCalificacion());
    }

    // EQUALS POR DOCUMENTO (NO SE TOCA)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        persona persona1 = (persona) o;
        return Objects.equals(documento, persona1.documento);
    }

    @Override
    public int hashCode() {
        return Objects.hash(documento);
    }

    // TO STRING
    @Override
    public String toString() {
        return super.toString() +
               "\nCarrera: " + carrera +
               "\nPromedio: " + promedio;
    }

    @Override
    public String ObtenerRol() {
        return "Estudiante";
    }

    @Override
    public String obtenerInformacionRelevante() {
        return ObtenerRol() + " - Carrera: " + carrera + ", Promedio: " + promedio;
    }

    // ================================
    //  TAREAS PENDIENTES (PILA)
    // ================================

    public void agregarTarea(Tarea tarea) {
        if (tarea == null) return;
        tareasPendientes.push(tarea);
    }

    public Tarea completarUltimaTarea() {
        return tareasPendientes.pop();
    }

    public Tarea verProximaTarea() {
        return tareasPendientes.peek();
    }

    public int cantidadTareasPendientes() {
        return tareasPendientes.size();
    }
}
