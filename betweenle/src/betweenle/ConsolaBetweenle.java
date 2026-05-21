package betweenle;

import java.util.Iterator;
import java.util.Scanner;

public class ConsolaBetweenle
{
    private Scanner scanner;

    public ConsolaBetweenle()
    {
        scanner = new Scanner(System.in);
    }

    public void iniciar()
    {
        System.out.println("===== BETWEENLE =====");
        System.out.println();

        String archivo = seleccionarDiccionario();
        int longitud = obtenerLongitud(archivo);
        int intentos = seleccionarIntentos();

        Diccionario diccionario = new Diccionario();
        diccionario.cargarDiccionario(archivo);

        JuegoBetweenle juego = new JuegoBetweenle(diccionario, intentos, longitud);
        ejecutarJuego(juego);
    }

    private String seleccionarDiccionario()
    {
        System.out.println("Selecciona idioma:");
        System.out.println("1. Espanol");
        System.out.println("2. Ingles");

        int idioma = leerOpcion(1, 2);

        System.out.println();
        System.out.println("Selecciona dificultad:");
        System.out.println("1. Facil (5 letras)");
        System.out.println("2. Intermedio (6 letras)");
        System.out.println("3. Dificil (7 letras o mas)");

        int dificultad = leerOpcion(1, 3);

        if(idioma == 1)
        {
            if(dificultad == 1)
                return "es_5.txt";
            if(dificultad == 2)
                return "es_6.txt";
            return "es_7.txt";
        }
        else
        {
            if(dificultad == 1)
                return "en_5.txt";
            if(dificultad == 2)
                return "en_6.txt";
            return "en_7.txt";
        }
    }

    private int obtenerLongitud(String archivo)
    {
        if(archivo.contains("_5"))
            return 5;
        if(archivo.contains("_6"))
            return 6;
        return 7;
    }

    private int seleccionarIntentos()
    {
        System.out.println();
        System.out.println("Selecciona cantidad de intentos:");
        System.out.println("1. 10 intentos");
        System.out.println("2. 12 intentos");
        System.out.println("3. 14 intentos");

        int opcion = leerOpcion(1, 3);

        if(opcion == 1)
            return 10;
        if(opcion == 2)
            return 12;
        return 14;
    }

    private void ejecutarJuego(JuegoBetweenle juego)
    {
        boolean ganado = false;

        while(!juego.juegoTerminado())
        {
            System.out.println();
            System.out.println("----------------------------------");
            System.out.println("Limite inferior: " + juego.getLimiteInferior());
            System.out.printf("Aproximacion inferior: %.2f%%%n",
                    juego.getPorcentajeLimiteInferior());
            System.out.println("Limite superior: " + juego.getLimiteSuperior());
            System.out.printf("Aproximacion superior: %.2f%%%n",
                    juego.getPorcentajeLimiteSuperior());
            System.out.println();
            System.out.println("Intentos restantes: " + juego.getIntentosRestantes());
            System.out.println();
            System.out.println("Letras usadas: " + juego.obtenerLetrasOrdenadas());
            System.out.println();
            System.out.println("Intentos realizados:");

            int numero = 1;
            Iterator<String> it = juego.getIntentos().iterator();

            while(it.hasNext())
            {
                System.out.println(numero + ". " + it.next());
                numero++;
            }

            System.out.println();
            System.out.println("1. Escribir palabra");
            System.out.println("2. Pedir pista");

            int opcion = leerOpcion(1, 2);

            if(opcion == 2)
            {
                if(juego.pistaDisponible())
                {
                    menuPistas(juego);
                }
                else
                {
                    System.out.println();
                    System.out.println("Ya utilizaste tu pista.");
                }

                continue;
            }

            System.out.println("Escribe una palabra:");
            String intento = scanner.nextLine();

            String resultado = juego.procesarIntento(intento);

            if(resultado.equals("La palabra no existe en el diccionario"))
            {
                agregarNuevaPalabra(juego, intento);
                continue;
            }

            System.out.println();
            System.out.println(resultado);

            if(resultado.equals("CORRECTO"))
            {
                ganado = true;
                break;
            }
        }

        System.out.println();

        if(ganado)
        {
            System.out.println("GANASTE!");
        }
        else
        {
            System.out.println("Perdiste.");
            System.out.println("La palabra era: " + juego.getPalabraSecreta());
        }
    }

    private void menuPistas(JuegoBetweenle juego)
    {
        System.out.println();
        System.out.println("===== PISTAS =====");
        System.out.println("1. Recorrer limite inferior");
        System.out.println("2. Recorrer limite superior");
        System.out.println("3. Primera letra");

        int opcion = leerOpcion(1, 3);

        System.out.println();

        switch(opcion)
        {
            case 1:
                if(juego.pistaLimiteInferior())
                {
                    System.out.println("Limite inferior actualizado.");
                }
                else
                {
                    System.out.println("Primero debes ingresar una palabra que actualice el limite inferior.");
                }
                break;

            case 2:
                if(juego.pistaLimiteSuperior())
                {
                    System.out.println("Limite superior actualizado.");
                }
                else
                {
                    System.out.println("Primero debes ingresar una palabra que actualice el limite superior.");
                }
                break;

            case 3:
                System.out.println("La palabra empieza con: "
                        + juego.obtenerPrimeraLetra());
                break;

            default:
                System.out.println("Opcion invalida.");
        }
    }

    private void agregarNuevaPalabra(JuegoBetweenle juego, String palabra)
    {
        System.out.println();
        System.out.println("La palabra no existe.");
        System.out.println("Deseas agregarla?");
        System.out.println("1. Si");
        System.out.println("2. No");

        int opcion = leerOpcion(1, 2);

        if(opcion == 1)
        {
            System.out.println();
            System.out.println("Escribe una definicion:");

            String definicion = scanner.nextLine();

            juego.getDiccionario().agregarPalabra(palabra, definicion);
            juego.actualizarPalabrasOrdenadas();

            System.out.println("Palabra agregada correctamente.");
        }
    }

    private int leerOpcion(int minimo, int maximo)
    {
        int opcion;

        while(true)
        {
            System.out.print("Opcion: ");

            if(scanner.hasNextInt())
            {
                opcion = scanner.nextInt();
                scanner.nextLine();

                if(opcion >= minimo && opcion <= maximo)
                {
                    return opcion;
                }
            }
            else
            {
                scanner.nextLine();
            }

            System.out.println("Opcion invalida. Intenta de nuevo.");
        }
    }
}