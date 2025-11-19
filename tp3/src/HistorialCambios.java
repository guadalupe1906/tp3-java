public class HistorialCambios {
    private Pila<Cambio> historial;

    public HistorialCambios() {
        this.historial = new Pila<>();
    }

    public void registrarCambio(estudiante est, Materia materia, double notaAnterior, double notaNueva) {
        historial.push(new Cambio(est, materia, notaAnterior, notaNueva));
    }

    public boolean deshacerUltimoCambio() {
        Cambio c = historial.pop();
        if (c == null) return false;

        if (c.materia != null) {
            c.materia.setCalificacion(c.notaAnterior);
        }

        if (c.estudiante != null) {
            double nuevoPromedio = c.estudiante.calcularPromedioRecursivo();
            c.estudiante.setPromedio(nuevoPromedio);
        }

        return true;
    }

    public boolean estaVacia() {
        return historial.estaVacia();
    }

    public int cantidadCambios() {
        return historial.size();
    }

    private static class Cambio {
        private estudiante estudiante;
        private Materia materia;
        private double notaAnterior;
        private double notaNueva;

        public Cambio(estudiante estudiante, Materia materia, double notaAnterior, double notaNueva) {
            this.estudiante = estudiante;
            this.materia = materia;
            this.notaAnterior = notaAnterior;
            this.notaNueva = notaNueva;
        }
    }
}
