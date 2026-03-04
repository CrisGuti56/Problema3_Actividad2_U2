package Observatorio;

import java.util.ArrayList;
import java.util.List;

public class CuerpoCeleste {
    private String nombre;
    private String composicion;
    private List<Observacion> observaciones;

    public CuerpoCeleste(String nombre, String composicion) {
        this.nombre = nombre;
        this.composicion = composicion;
        this.observaciones = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public String getComposicion() {
        return composicion;
    }

    public void agregarObservacion(Observacion observacion) {

        if (observacion == null) {
            throw new IllegalArgumentException("La observación no puede ser null");
        }

        observaciones.add(observacion);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("Cuerpo Celeste:\n");
        sb.append("  Nombre: ").append(nombre).append("\n");
        sb.append("  Composición: ").append(composicion).append("\n");
        sb.append("  Observaciones:\n");

        // Aqui mostramos las observaciones del cuerpo celeste
        for (Observacion o : observaciones) {
            sb.append("  -------------------\n");
            sb.append(o).append("\n");
        }

        return sb.toString();
    }
}
