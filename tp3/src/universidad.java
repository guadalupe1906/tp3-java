import java.util.Objects;

public class universidad {

    private String nombre;
    private String direccion;
    private ListaEnlazada<estudiante> Estudiantes;
    private int cantidad; // mantenemos cantidad para compatibilidad si se necesita
    ListaEnlazada<MiembroUniversidad> miembros = new ListaEnlazada<>();

    public universidad(String nombre, String direccion, int capacidadMax) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.Estudiantes = new ListaEnlazada<>();
        this.cantidad = 0;
        this.miembros = new ListaEnlazada<>();
    }
    
        public void agregarEstudiante(estudiante nuevoEstudiante) {
        if (nuevoEstudiante == null) return;
        // Insertar ordenado por apellido para evitar ordenamientos posteriores
        Estudiantes.agregarOrdenado(nuevoEstudiante, (a, b) -> {
            String apA = ((estudiante)a).getApellido();
            String apB = ((estudiante)b).getApellido();
            if (apA == null && apB == null) return 0;
            if (apA == null) return 1;
            if (apB == null) return -1;
            return apA.compareToIgnoreCase(apB);
        });
        cantidad = Estudiantes.size();
    }

    public void listarEstudiantes() {
        if (Estudiantes == null || Estudiantes.estaVacia()) {
            System.out.println("No hay estudiantes en la universidad " + nombre);
            return;
        }
        System.out.println("Estudiantes de la universidad " + nombre + ":");
        Nodo<estudiante> actual = Estudiantes.getPrimero();
        while (actual != null) {
            estudiante e = actual.getDato();
            if (e != null) System.out.println(e.getNombre() + " " + e.getApellido());
            actual = actual.getSiguiente();
        }
    }

    public estudiante buscarEstudiante(String nombre) {
        if (nombre == null || Estudiantes == null) return null;
        Nodo<estudiante> actual = Estudiantes.getPrimero();
        while (actual != null) {
            estudiante e = actual.getDato();
            if (e != null && e.getNombre() != null && e.getNombre().equalsIgnoreCase(nombre)) return e;
            actual = actual.getSiguiente();
        }
        return null;
    }

      @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        universidad that = (universidad) o;
        return Objects.equals(nombre, that.nombre) &&
               Objects.equals(direccion, that.direccion);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre, direccion);
    }

//corregir agregarMiembro
    public void agregarMiembro(MiembroUniversidad miembro) {
                miembros.agregar(miembro);
                System.out.println(miembro.obtenerInformacionRelevante() + " agregado correctamente.");
        }
        
//corregir listarMiembros
public void listarMiembros() {
        System.out.println("Miembros de la universidad " + nombre + ":");
        Nodo<MiembroUniversidad> actual = miembros.getPrimero();
        while (actual != null) {
            MiembroUniversidad m = actual.getDato();
            if (m != null) System.out.println(m.obtenerInformacionRelevante());
            actual = actual.getSiguiente();
        }
    }
//corregir listarPorRol
public void listarPorRol(String rol) {
        System.out.println("Miembros con rol " + rol + " en la universidad " + nombre + ":");
        Nodo<MiembroUniversidad> actual = miembros.getPrimero();
        while (actual != null) {
            MiembroUniversidad m = actual.getDato();
            if (m != null && m.ObtenerRol() != null && m.ObtenerRol().startsWith(rol)) {
                System.out.println(m.obtenerInformacionRelevante());
            }
            actual = actual.getSiguiente();
        }
    }

    /**
     * Versión iterativa: cuenta cuántos estudiantes de esta universidad pertenecen a la carrera indicada.
     */
    public int contarEstudiantesIterativo(String carrera) {
        if (carrera == null || Estudiantes == null || Estudiantes.estaVacia()) return 0;
        int contador = 0;
        Nodo<estudiante> actual = Estudiantes.getPrimero();
        while (actual != null) {
            estudiante e = actual.getDato();
            if (e != null && e.getCarrera() != null && e.getCarrera().equalsIgnoreCase(carrera)) contador++;
            actual = actual.getSiguiente();
        }
        return contador;
    }

    /**
     * Helper estático recursivo que cuenta estudiantes en el arreglo `estudiantes`
     * comparando la carrera (case-insensitive) hasta la posición `indice` (no inclusive).
     * Nota: la clase de proyecto usa `estudiante` en minúscula.
     */
    private int contarEstudiantesRecursivoNodo(Nodo<estudiante> nodo, String carrera) {
        if (nodo == null || carrera == null) return 0;
        int suma = (nodo.getDato() != null && nodo.getDato().getCarrera() != null && nodo.getDato().getCarrera().equalsIgnoreCase(carrera)) ? 1 : 0;
        return suma + contarEstudiantesRecursivoNodo(nodo.getSiguiente(), carrera);
    }

    public int contarEstudiantesRecursivo(String carrera) {
        if (carrera == null || Estudiantes == null) return 0;
        return contarEstudiantesRecursivoNodo(Estudiantes.getPrimero(), carrera);
    }

    /**
     * Versión iterativa para buscar un estudiante por documento.
     */
    public estudiante buscarEstudianteIterativo(String documento) {
        if (documento == null || Estudiantes == null) return null;
        Nodo<estudiante> actual = Estudiantes.getPrimero();
        while (actual != null) {
            estudiante e = actual.getDato();
            if (e != null && e.getDocumento() != null && e.getDocumento().equalsIgnoreCase(documento)) return e;
            actual = actual.getSiguiente();
        }
        return null;
    }

    /**
     * Versión recursiva estática que busca en el arreglo `estudiantes` hasta `indice` (no inclusive).
     * Devuelve la instancia encontrada o null si no existe.
     */
    private estudiante buscarEstudianteRecursivoNodo(Nodo<estudiante> nodo, String documento) {
        if (nodo == null || documento == null) return null;
        if (nodo.getDato() != null && nodo.getDato().getDocumento() != null && nodo.getDato().getDocumento().equalsIgnoreCase(documento)) return nodo.getDato();
        return buscarEstudianteRecursivoNodo(nodo.getSiguiente(), documento);
    }

    public estudiante buscarEstudianteRecursivo(String documento) {
        return buscarEstudianteRecursivoNodo(Estudiantes.getPrimero(), documento);
    }

    /**
     * Ordena por apellido usando Selection Sort la porción [0, n) del arreglo proporcionado.
     * Devuelve el mismo arreglo pasado como parámetro (se modifica in-place).
     * Esta implementación es segura frente a elementos null: los trata como "mayores" y
     * los deja al final.
     */
    public static estudiante[] ordenarEstudiantesPorApellido(estudiante[] estudiantes, int n) {
        if (estudiantes == null || n <= 1) return estudiantes;

        for (int i = 0; i < n - 1; i++) {
            int indiceMinimo = i;
            // buscar el apellido "menor" (alfabéticamente) en [i+1, n)
            for (int j = i + 1; j < n; j++) {
                estudiante ej = estudiantes[j];
                estudiante emin = estudiantes[indiceMinimo];

                // Si ej es null, lo consideramos mayor — no cambia indiceMinimo
                if (ej == null) continue;

                // Si emin es null, entonces ej es menor -> actualizar
                if (emin == null) {
                    indiceMinimo = j;
                    continue;
                }

                String apellidoJ = ej.getApellido();
                String apellidoMin = emin.getApellido();

                // Seguridad contra nulls en apellidos
                if (apellidoJ == null && apellidoMin == null) continue;
                if (apellidoJ == null) continue; // null es mayor
                if (apellidoMin == null) {
                    indiceMinimo = j;
                    continue;
                }

                if (apellidoJ.compareToIgnoreCase(apellidoMin) < 0) {
                    indiceMinimo = j;
                }
            }

            // intercambiar si encontramos un mínimo distinto
            if (indiceMinimo != i) {
                estudiante temp = estudiantes[i];
                estudiantes[i] = estudiantes[indiceMinimo];
                estudiantes[indiceMinimo] = temp;
            }
        }

        return estudiantes;
    }

    /**
     * Wrapper de instancia: ordena los primeros `cantidad` estudiantes almacenados en la universidad
     * por apellido y devuelve el arreglo (modificado).
     */
    public estudiante[] ordenarEstudiantesPorApellido() {
        if (this.Estudiantes == null || this.Estudiantes.estaVacia()) return new estudiante[0];
        // convertir a arreglo los primeros `cantidad` elementos (o todos si cantidad desincronizado)
        int n = this.Estudiantes.size();
        estudiante[] arr = new estudiante[n];
        Nodo<estudiante> actual = this.Estudiantes.getPrimero();
        int i = 0;
        while (actual != null && i < n) {
            arr[i++] = actual.getDato();
            actual = actual.getSiguiente();
        }
        return ordenarEstudiantesPorApellido(arr, n);
    }

    /**
     * Ordena la porción no nula del arreglo y realiza búsqueda binaria por apellido.
     * Retorna el índice dentro del arreglo `estudiantes` donde se encontró el apellido,
     * o -1 si no existe.
     * Nota: este método modifica in-place el arreglo (ordena los primeros elementos no nulos).
     */
    public static int busquedaBinariaEstudiantes(estudiante[] estudiantes, String apellido) {
        if (estudiantes == null || apellido == null) return -1;

        // contar elementos no nulos (n será la porción que ordenaremos y sobre la que buscaremos)
        int n = 0;
        for (int i = 0; i < estudiantes.length; i++) {
            if (estudiantes[i] != null) n++;
        }
        if (n == 0) return -1;

        // ordenar los primeros n elementos por apellido
        ordenarEstudiantesPorApellido(estudiantes, n);

        // búsqueda binaria clásica sobre [0, n-1]
        int left = 0;
        int right = n - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            estudiante m = estudiantes[mid];
            if (m == null) {
                // por seguridad: si hay nulls dentro de la porción, ajustamos right
                right = mid - 1;
                continue;
            }
            String apMid = m.getApellido();
            if (apMid == null) {
                // considerar null como "mayor" y desplazar derecha
                left = mid + 1;
                continue;
            }

            int cmp = apMid.compareToIgnoreCase(apellido);
            if (cmp == 0) return mid;
            if (cmp < 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }

    /**
     * Wrapper de instancia que busca por apellido en los estudiantes de la universidad.
     */
    public int busquedaBinariaEstudiantes(String apellido) {
        if (this.Estudiantes == null || this.Estudiantes.estaVacia()) return -1;
        int n = this.Estudiantes.size();
        estudiante[] arr = new estudiante[n];
        Nodo<estudiante> actual = this.Estudiantes.getPrimero();
        int i = 0;
        while (actual != null && i < n) {
            arr[i++] = actual.getDato();
            actual = actual.getSiguiente();
        }
        return busquedaBinariaEstudiantes(arr, apellido);
    }
    
}


