import java.time.LocalDate;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        // Ejemplo: Pila de tareas en estudiante 
        estudiante est = new estudiante("Ana","Perez",21,"1234","Ing",8.5);
        Materia mat = new Materia("Algoritmos",6,"ALG001",7.0,null);
        Tarea t1 = new Tarea("Practica 1", mat, LocalDate.now().plusDays(3), 1);
        Tarea t2 = new Tarea("Practica 2", mat, LocalDate.now().plusDays(7), 2);
        est.agregarTarea(t1);
        est.agregarTarea(t2);
        System.out.println("Proxima tarea: " + est.verProximaTarea());
        System.out.println("Completando ultima tarea: " + est.completarUltimaTarea());

        //Ejemplo: Historial de cambios 
        HistorialCambios hist = new HistorialCambios();
        Materia m1 = new Materia("Matematica",5,"MAT101",6.0,null);
        est.agregarMateria(m1);
        hist.registrarCambio(est, m1, 6.0, 8.0);
        m1.setCalificacion(8.0);
        System.out.println("Antes de deshacer: " + m1.getCalificacion());
        hist.deshacerUltimoCambio();
        System.out.println("Despues de deshacer: " + m1.getCalificacion());

        //Ejemplo: Gestor de inscripciones (Cola) 
        GestorInscripciones gi = new GestorInscripciones();
        SolicitudInscripcion s1 = new SolicitudInscripcion(est, mat, LocalDateTime.now());
        gi.agregarSolicitud(s1);
        System.out.println("Siguiente solicitud: " + gi.verSiguienteSolicitud());
        System.out.println("Procesada: " + gi.procesarSiguienteSolicitud());

        //Ejemplo: Cola de turnos en Profesor 
        Profesor prof = new Profesor("Luis","Gomez",45,"5678","Matematicas",20,"");
        TurnoConsulta tc1 = new TurnoConsulta(est, "Consulta final", LocalDateTime.now(), 15);
        prof.agregarEstudianteACola(tc1);
        System.out.println("Siguiente en cola: " + prof.verSiguienteEnCola());
        System.out.println("Atendiendo: " + prof.atenderSiguienteEstudiante());

        //Ejemplo recursivo: usar Pila y Cola recursivos 
        Pila<Integer> pila = new Pila<>();
        pila.push(1); pila.push(2); pila.push(3);
        System.out.println("Pila tamaño recursivo: " + pila.sizeRecursivo());
        pila.imprimirRecursivo();
        pila.invertirRecursivo();
        System.out.println("Pila invertida (impr):");
        pila.imprimirRecursivo();

        Cola<Integer> cola = new Cola<>();
        cola.insertar(10); cola.insertar(20); cola.insertar(30);
        System.out.println("Cola tamaño recursivo: " + cola.sizeRecursivo());
        cola.imprimirRecursivo();
        cola.invertirRecursivo();
        System.out.println("Cola invertida (impr):");
        cola.imprimirRecursivo();
    }
}
