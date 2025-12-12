package es.upm;
import java.io.IOException;
import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.FileReader;

public class CatalogoActividades {

    public static final int EXITO = 0;
    public static final int ERROR_ACTIVIDAD_NULL = 1;
    public static final int ERROR_DEMASIADOS = 2;
    private int maxActividades;
    private int numActividades;
    private Actividad[] actividades;

    public CatalogoActividades(int maxActividades) {
        this.maxActividades=maxActividades;
        this.numActividades=0;
        this.actividades= new Actividad[maxActividades];
        // Constructor del catálogo
    }

    public boolean actividadesCompletas() {
        if (numActividades==maxActividades){
            return true;
        }
        // Indica si el catálogo está lleno.
        return false; // @todo MODIFICAR PARA DEVOLVER SI LAS ACTIVIDADES ESTÁN COMPLETAS
    }

    public int getNumActividades() {
        // Devuelve el número actual de actividades en el catálogo
        return numActividades; // @todo MODIFICAR PARA DEVOLVER EL NÚMERO DE ACTIVIDADES
    }

    public int agregarActividad(Actividad actividad) {
        if(actividad== null ){
            return ERROR_ACTIVIDAD_NULL;
        }
        if(numActividades>=maxActividades){
            return ERROR_DEMASIADOS;
        }
        actividades[numActividades]= actividad;
        numActividades++;

        // Agrega una actividad al catálogo si hay espacio disponible
        return EXITO; // @todo MODIFICAR PARA DEVOLVER EL CÓDIGO DE EXITO/ERROR
    }

    public boolean eliminarActividad(Actividad seleccionada) {
        for (int i = 0; i < numActividades; i++) {
            if (actividades[i] == seleccionada) {
                for (int j = i + 1; j < maxActividades; j++) {
                    actividades[j - 1] = actividades[i];
                }
                numActividades--;
                return true;
            }
            // @todo MODIFICAR PARA DEVOLVER SI SE HA PODIDO ELIMINAR
        }
        return false;
    }

    public Actividad[] buscarActividadPorNombre(String texto) {
        Actividad[] act =new Actividad[numActividades];
        for (int i)
            // Devuelve actividades cuyo nombre contenga el texto indicado
            return null; // @todo MODIFICAR PARA DEVOLVER LAS ACTIVIDADES QUE COINCIDEN
    }

    public void guardarActividades(String nombreArchivo) throws IOException {
        BufferedWriter archivo = null;
        try{
            archivo = new BufferedWriter(new FileWriter(nombreArchivo));
            for ( int i = 0; i< numActividades; i++){
                archivo.write(actividades[i].toRawString());
            }
        }finally{
            if(archivo != null){
                archivo.close();
            }
        }
        // Guarda todas las actividades en un archivo de texto usando su representación compacta
    }

    public void cargarActividades(String nombreArchivo, int maxRecursos, int maxComentarios) throws IOException {
        numActividades=0;
        BufferedReader lectura= null;
        try{
            lectura = new BufferedReader(new FileReader(nombreArchivo));
            boolean seguir = true;
            while (!actividadesCompletas()&& seguir){
                Actividad act = new Actividad (nombreArchivo, maxRecursos,maxComentarios);
            }
        }
        // Carga actividades desde un archivo de texto previamente guardado
    }
}
