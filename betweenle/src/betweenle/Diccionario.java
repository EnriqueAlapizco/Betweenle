package betweenle;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Random;

public class Diccionario
{
    private HashMap<String, String> palabras;
    private String nombreArchivo;

    public Diccionario()
    {
        palabras = new HashMap<>();
    }

    public void cargarDiccionario(String archivo)
    {
        nombreArchivo = archivo;

        try
        {
            InputStream is = getClass().getResourceAsStream("/Diccionarios/" + archivo);

            if(is == null)
            {
                System.out.println("No se encontro el archivo del diccionario.");
                return;
            }

            BufferedReader br = new BufferedReader(new InputStreamReader(is));
            String linea;

            while((linea = br.readLine()) != null)
            {
                linea = linea.trim().toLowerCase();

                if(!linea.isEmpty())
                {
                    palabras.put(linea, "Sin definicion");
                }
            }

            br.close();

            System.out.println("Diccionario cargado correctamente.");
            System.out.println("Palabras cargadas: " + palabras.size());
        }
        catch(IOException e)
        {
            System.out.println("Error al cargar archivo.");
        }
    }

    public boolean existePalabra(String palabra)
    {
        return palabras.containsKey(palabra.toLowerCase());
    }

    public void agregarPalabra(String palabra, String definicion)
    {
        palabra = palabra.toLowerCase();
        palabras.put(palabra, definicion);

        guardarDiccionarioOrdenado();
    }

    private void guardarDiccionarioOrdenado()
    {
        try
        {
            String ruta = "src/Diccionarios/" + nombreArchivo;
            ArrayList<String> lista = obtenerPalabrasOrdenadas();

            BufferedWriter bw = new BufferedWriter(new FileWriter(ruta));

            for(String palabra : lista)
            {
                bw.write(palabra);
                bw.newLine();
            }

            bw.close();

            System.out.println("Palabra agregada y diccionario reordenado.");
        }
        catch(IOException e)
        {
            System.out.println("Error al guardar palabra.");
        }
    }

    public String obtenerPalabraAleatoria()
    {
        ArrayList<String> lista = new ArrayList<>(palabras.keySet());
        Random random = new Random();
        int indice = random.nextInt(lista.size());

        return lista.get(indice);
    }

    public int cantidadPalabras()
    {
        return palabras.size();
    }

    public ArrayList<String> obtenerPalabrasOrdenadas()
    {
        ArrayList<String> lista = new ArrayList<>(palabras.keySet());
        Collections.sort(lista);

        return lista;
    }
}