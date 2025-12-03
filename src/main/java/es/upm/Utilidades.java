package es.upm;

import java.util.Locale;
import java.util.Scanner;

/**
 * Clase con métodos de utilidad para la entrada de datos por teclado y conversión de formatos.
 */
public class Utilidades {

    // =========================================================================
    // Métodos de entrada por teclado
    // =========================================================================

    public static String leerCadena(Scanner teclado, String s) {
        System.out.print(s);
        String resultado= teclado.nextLine();
        // Muestra un mensaje por pantalla y lee una cadena de texto introducida por el usuario
        return resultado; // @todo MODIFICAR PARA DEVOLVER LA CADENA LEÍDA
    }

    public static int leerNumero(Scanner teclado, String mensaje, int minimo, int maximo) {
        int num;
        do{
            System.out.print(mensaje);
            num=teclado.nextInt();
        }while(num<minimo||num>maximo);
        // Muestra un mensaje y lee un número entero en el rango [minimo, maximo]
        return num; // @todo MODIFICAR PARA DEVOLVER EL NÚMERO LEÍDO
    }

    public static double leerDouble(Scanner teclado, String mensaje, double minimo, double maximo) {
        double num;
        do{
            System.out.print(mensaje);
            num=teclado.useLocale(Locale.US).nextDouble();
        }while(num<minimo||num>maximo);
        // Muestra un mensaje y lee un número decimal en el rango [minimo, maximo]
        return num; // @todo MODIFICAR PARA DEVOLVER EL NÚMERO LEÍDO
    }

    public static String leerHora(Scanner teclado, String mensaje) {
        int hora = 0, minutos = 0;
        String horaIntroducida;
        boolean esValida = false;
        do {System.out.print(mensaje);
            horaIntroducida = teclado.nextLine();

            if (horaIntroducida.length() != 5 || horaIntroducida.charAt(2) != ':') {
                System.out.println("Error: Formato incorrecto. Debe ser HH:MM (ej. 09:30).");
            }

            try {
                String[] partes = horaIntroducida.split(":");
                hora = Integer.parseInt(partes[0]);
                minutos = Integer.parseInt(partes[1]);
                if (hora >= 0 && hora <= 23 && minutos >= 0 && minutos <= 59) {
                    esValida = true;
                } else {
                    System.out.println("Error: Hora fuera de rango. Debe ser de 00:00 a 23:59.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: La hora y los minutos deben ser numéricos.");
            }
            catch (IndexOutOfBoundsException e) {
                System.out.println("Error: Formato incorrecto");
            }
        } while (!esValida);
        return String.format("%02d:%02d",hora,minutos);
    }
        /*System.out.print(mensaje);
        String hora= teclado.nextLine();*/
    // Muestra un mensaje y lee una hora en formato "HH:MM"
    // @todo MODIFICAR PARA DEVOLVER LA HORA LEÍDA


    // =========================================================================
    // Métodos de conversión de formatos
    // =========================================================================

    public static int horaAMinutos(String hora) {
        String[] numeros= hora.split(":");
        int horas = Integer.parseInt(numeros[0]);
        int minutos=Integer.parseInt(numeros[1]);
        int minutosTotales=horas*60+minutos;
        // Convierte una hora en formato "HH:MM" a minutos desde medianoche
        return minutosTotales; // @todo MODIFICAR PARA DEVOLVER LOS MINUTOS
    }

    public static String minutosAHora(int minutos) {
        int horas = minutos/60;
        minutos= minutos%60;
        /*String resultado;
        if(horas<10) {
            if (minutos < 10) {
                resultado = "0" +horas+ ":0" + minutos;
            } else resultado = "0" + horas + ":" + minutos;
        }else resultado = horas+":"+minutos;*/
        return String.format("%02d:%02d", horas, minutos);
        // Convierte minutos desde medianoche a formato "HH:MM"
        // @todo MODIFICAR PARA DEVOLVER LA HORA EN FORMATO HH:MM
    }

    public static String formatearDuracion(int duracionMinutos) {
        int horas = duracionMinutos/60;
        int minutos = duracionMinutos%60;
        String resultado;
        if (horas == 0) {
            if (minutos ==0) {
                resultado = "0";
            } else resultado = minutos + "min";
        } else{
            if (minutos ==0){
                resultado =horas + "h";
            }else resultado =horas + "h "  + minutos + "min";
        }
        // Formatea una duración en minutos a formato legible (ej: 90 -> "1h 30min")
        return resultado; // @todo MODIFICAR PARA DEVOLVER LA DURACIÓN FORMATEADA
    }

    public static String formatearPrecio(double precio) {
        String resultado = String.format(Locale.US, "%.2f €", precio);//para guardar en una variable como usaría el printf
        // Formatea un precio a formato legible (ej: 12.50 -> "12.50 €")
        return resultado; // @todo MODIFICAR PARA DEVOLVER EL PRECIO FORMATEADO
    }

    public static double cadenaAPrecio(String precioStr) {
        String [] precio = precioStr.split(" ");
        double resultado = Double.parseDouble(precio[0]);
        // Convierte una cadena con precio (ej: "12.50 €") a double
        return resultado; // @todo MODIFICAR PARA DEVOLVER EL PRECIO COMO DOUBLE
    }
}