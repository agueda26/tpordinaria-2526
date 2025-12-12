package es.upm;

import java.io.BufferedReader;
import java.io.IOException;

import static es.upm.Utilidades.formatearDuracion;
import static es.upm.Utilidades.formatearPrecio;

public class Actividad {

    // -----------------------------
    // Constantes de códigos de error
    // ---------------------------
    public static final int EXITO = 0;
    public static final int ERROR_VALOR_INVALIDO = 1;
    public static final int ERROR_RECURSOS_COMPLETOS = 2;
    public static final int ERROR_COMENTARIOS_COMPLETOS = 3;

    private String nombre;
    private String descripcion;
    private double precio;
    private int duracionMinutos;
    private int maxRecursos;
    private int maxComentarios;
    private String[] recursos;
    private String[] comentarios;
    private int numRecursos;
    private int numComentarios;

    public Actividad(String nombre, int maxRecursos, int maxComentarios) {//IMPORTANTE EL ORDEN this.
        this.nombre= nombre;
        this.descripcion=" ";
        this.precio=0.0;
        this.duracionMinutos=duracionMinutos;
        this.maxRecursos=maxRecursos;
        this.maxComentarios=maxComentarios;
        this.recursos= new String[maxRecursos];
        this.comentarios= new String[maxComentarios];
        this.numComentarios=0;
        this.numRecursos=0;

        // Crea una actividad con límites máximos para recursos y comentarios
    }
    public String getNombre() {
        // Devuelve el nombre de la actividad
        return nombre; // @todo MODIFICAR PARA DEVOLVER EL NOMBRE
    }

    public String getDescripcion() {
        // Devuelve la descripción de la actividad
        return descripcion; // @todo MODIFICAR PARA DEVOLVER LA DESCRIPCIÓN
    }
    public void setDescripcion(String descripcion) {
        this.descripcion=descripcion;
        // Setea la descripción de la actividad
    }

    public double getPrecio() {
        // Devuelve el precio de la actividad
        return precio; // @todo MODIFICAR PARA DEVOLVER EL PRECIO
    }
    public void setPrecio(double precio) {
        this.precio=precio;
        // Setea el precio de la actividad
    }

    public int getDuracionMinutos() {
        // Devuelve la duración de la actividad
        return duracionMinutos; // @todo MODIFICAR PARA DEVOLVER LA DURACIÓN
    }
    public void setDuracionMinutos(int duracionMinutos) {
        this.duracionMinutos=duracionMinutos;
        // Setea la duración de la actividad
    }

    public int getMaxRecursos() {
        // Devuelve el máximo de recursos que puede usar la actividad
        return maxRecursos; // @todo MODIFICAR PARA DEVOLVER EL MÁXIMO DE RECURSOS
    }

    public int getMaxComentarios() {
        // Devuelve el máximo de comentarios que puede haber en la actividad
        return maxComentarios; // @todo MODIFICAR PARA DEVOLVER EL MÁXIMO DE COMENTARIOS
    }

    public int agregarRecurso(String recurso) {
        if (recurso == null || recurso.trim().isEmpty()) {
            return ERROR_VALOR_INVALIDO; // recurso inválido
        }
        if (numRecursos >= maxRecursos) {
            return ERROR_RECURSOS_COMPLETOS; // ya está lleno
        }
        recursos[numRecursos] = recurso;
        numRecursos++;
        // Agrega un recurso a la actividad si no se ha alcanzado el máximo.
        return EXITO; // @todo MODIFICAR PARA DEVOLVER CÓDIGO DE EXITO/ERROR
    }

    public int agregarComentario(String comentario) {
        if (comentario == null || comentario.trim().isEmpty()) {//el trim sirve para leer unicamente el primer caracter y en caso de ser en lanco ya da  error
            return ERROR_VALOR_INVALIDO; // comentario inválido
        }
        if (numComentarios >= maxComentarios) {
            return ERROR_COMENTARIOS_COMPLETOS; // ya está lleno
        }
        comentarios[numComentarios] = comentario;
        numComentarios++;
        // Agrega un comentario a la actividad si no se ha alcanzado el máximo.
        return EXITO; // @todo MODIFICAR PARA DEVOLVER CÓDIGO DE EXITO/ERROR
    }

    public String[] getRecursos() {
        // Devuelve el array interno de recursos (puede estar parcialmente lleno)
        return recursos; // @todo MODIFICAR PARA DEVOLVER EL ARRAY DE RECURSOS
    }

    public String[] getComentarios() {
        // Devuelve el array interno de comentarios (puede estar parcialmente lleno).
        return comentarios; // @todo MODIFICAR PARA DEVOLVER EL ARRAY DE COMENTARIOS
    }

    public boolean recursosCompletos() {
        if(numRecursos>=maxRecursos){
            return true;
        }
        // Devuelve si se alcanzó el máximo de recursos
        return false; // @todo MODIFICAR PARA DEVOLVER SI EL ARRAY DE RECURSOS ESTÁ LLENO
    }

    public boolean comentariosCompletos() {
        if(numComentarios>=maxComentarios){
            return true;
        }
        // Devuelve si se alcanzó el máximo de comentarios
        return false; // @todo MODIFICAR PARA DEVOLVER SI EL ARRAY DE COMENTARIOS ESTÁ LLENO
    }

    public int getNumRecursos() {
        // Devuelve el número actual de recursos almacenados
        return numRecursos; // @todo MODIFICAR PARA DEVOLVER EL NÚMERO DE RECURSOS
    }

    public int getNumComentarios() {
        // Devuelve el número actual de comentarios almacenados
        return numComentarios; // @todo MODIFICAR PARA DEVOLVER EL NÚMERO DE COMENTARIOS
    }

    @Override
    public String toString() {
        String comentariosTexto="Comentarios:\n" ;//<numComentarios + " Comentarios:\n";
        for (int i = 0; i < numComentarios; i++) {
            comentariosTexto += (i + 1) + ". " + comentarios[i] + "\n";
        }
        String recursosTexto= "Recursos:\n";
        for(int i =0; i<numRecursos; i++){
            recursosTexto+= "- "+recursos[i]+"\n";
        }
        return ("Actividad: " + nombre+"\n"+"Descripción: " + descripcion+"\n"+
                "Precio: " + formatearPrecio(precio)+"\n"+
                "Duración: " + formatearDuracion(duracionMinutos)+"\n"+
                recursosTexto+comentariosTexto);
        // Devuelve la representación textual completa de la actividad
        // @todo MODIFICAR PARA DEVOLVER LA REPRESENTACIÓN TEXTUAL
    }

    public String toRawString() {
        String comentariosTexto="COMENTARIOS\n" ;//<numComentarios + " Comentarios:\n";
        for (int i = 0; i < numComentarios; i++) {
            comentariosTexto +=comentarios[i] + "\n";
        }
        String recursosTexto= "";
        for(int i =0; i<numRecursos; i++){
            recursosTexto+= recursos[i]+"\n";
        }
        return (nombre+"\n"+descripcion+"\n"+precio+"\n"+
                duracionMinutos+"\n"+recursosTexto+comentariosTexto+ "-----\n");
        // Devuelve la representación textual compacta para guardado/carga
        // @todo MODIFICAR PARA DEVOLVER LA REPRESENTACIÓN TEXTUAL COMPACTA
    }

    public static Actividad fromBufferedReader(
            BufferedReader reader,
            int maxRecursos,
            int maxComentarios) throws IOException {
        String nombre= reader.readLine();
        Actividad actLeida= new Actividad(nombre, maxRecursos, maxComentarios);
        String descripcion= reader.readLine();
        actLeida.setDescripcion(descripcion);
        double precio = Double.parseDouble(reader.readLine());
        actLeida.setPrecio(precio);
        int duracion= Integer.parseInt(reader.readLine());
        actLeida.setDuracionMinutos(duracion);
        String recurso;
        while((recurso=reader.readLine())!=null && !(recurso.equals("COMENTARIOS"))){
            actLeida.agregarRecurso(recurso);
        }
        String comentario;
        while((comentario=reader.readLine())!=null && !(comentario.equals("-----"))){
            actLeida.agregarComentario(comentario);
        }
        // Devuelve la actividad leída de un BufferedReader
        return actLeida; // @todo MODIFICAR PARA DEVOLVER LA ACTIVIDAD LEÍDA
    }
}
