package Observatorio;

public class Prueba {

    public static void main(String[] args) {

        // Creamos Ubicaciones
        Ubicacion ubicacion1 = new Ubicacion(10, "N", 20, "E");
        Ubicacion ubicacion2 = new Ubicacion(15, "N", 25, "E");

        // Creamos Observaciones
        Observacion obs1 = new Observacion("Enero", 4.5, "años luz", ubicacion1);
        Observacion obs2 = new Observacion("Febrero", 4.8, "años luz", ubicacion2);

        // Creamos un cuerpo celeste
        CuerpoCeleste estrella = new CuerpoCeleste("Alpha-1", "Gas");

        // Agregamos Observaciones
        estrella.agregarObservacion(obs1);
        estrella.agregarObservacion(obs2);

        // Calculamos el desplazamiento
        Desplazamiento d = obs1.obtenerDesplazamiento(obs2);

        // Mostramos el resultado del desplazamiento
        System.out.println(estrella);
        System.out.println(d);
    }
}
