package betweenle;

import java.util.ArrayList;
import java.util.HashSet;

public class JuegoBetweenle
{
    private Diccionario diccionario;
    private String palabraSecreta;
    private String limiteInferior;
    private String limiteSuperior;
    private int intentosMaximos;
    private int intentosActuales;
    private HashSet<Character> letrasUsadas;
    private ArrayList<String> intentos;
    private ArrayList<String> palabrasOrdenadas;
    private boolean pistaUsada;
    private int longitudPalabra;

    public JuegoBetweenle(Diccionario diccionario, int intentosMaximos, int longitudPalabra)
    {
        this.diccionario = diccionario;
        this.intentosMaximos = intentosMaximos;
        this.longitudPalabra = longitudPalabra;
        this.intentosActuales = 0;

        letrasUsadas = new HashSet<>();
        intentos = new ArrayList<>();
        palabrasOrdenadas = diccionario.obtenerPalabrasOrdenadas();
        pistaUsada = false;

        iniciarJuego();
    }

    private void iniciarJuego()
    {
        palabraSecreta = diccionario.obtenerPalabraAleatoria();
        limiteInferior = "a".repeat(longitudPalabra);
        limiteSuperior = "z".repeat(longitudPalabra);
    }

    public void actualizarPalabrasOrdenadas()
    {
        palabrasOrdenadas = diccionario.obtenerPalabrasOrdenadas();
    }

    public String procesarIntento(String palabra)
    {
        palabra = palabra.toLowerCase();

        if(palabra.length() > longitudPalabra)
        {
            return "Longitud incorrecta";
        }

        if(!diccionario.existePalabra(palabra))
        {
            return "La palabra no existe en el diccionario";
        }

        actualizarPalabrasOrdenadas();

        if(palabra.compareTo(limiteInferior) <= 0)
        {
            return "La palabra secreta esta despues de: " + limiteInferior;
        }
        else if(palabra.compareTo(limiteSuperior) >= 0)
        {
            return "La palabra secreta esta antes de: " + limiteSuperior;
        }

        intentosActuales++;
        intentos.add(palabra);
        registrarLetras(palabra);

        int comparacion = palabra.compareTo(palabraSecreta);

        if(comparacion == 0)
        {
            return "CORRECTO";
        }

        if(comparacion < 0)
        {
            limiteInferior = palabra;
            return "La palabra secreta esta DESPUES";
        }
        else
        {
            limiteSuperior = palabra;
            return "La palabra secreta esta ANTES";
        }
    }

    private void registrarLetras(String palabra)
    {
        for(char c : palabra.toCharArray())
        {
            letrasUsadas.add(c);
        }
    }

    public boolean pistaLimiteInferior()
    {
        actualizarPalabrasOrdenadas();

        if(!limiteInferiorEsPalabraReal())
        {
            return false;
        }

        int indiceInferior = palabrasOrdenadas.indexOf(limiteInferior);
        int indiceSecreto = palabrasOrdenadas.indexOf(palabraSecreta);

        if(indiceInferior == -1 || indiceInferior >= indiceSecreto - 1)
        {
            return false;
        }

        double porcentajeActual = getPorcentajeLimiteInferior();
        double porcentajeNuevo = Math.min(99.0, porcentajeActual + 1.0);

        int nuevoIndice = (int)Math.round((porcentajeNuevo / 100.0) * indiceSecreto);

        if(nuevoIndice <= indiceInferior)
        {
            nuevoIndice = indiceInferior + 1;
        }

        if(nuevoIndice >= indiceSecreto)
        {
            nuevoIndice = indiceSecreto - 1;
        }

        limiteInferior = palabrasOrdenadas.get(nuevoIndice);
        pistaUsada = true;

        return true;
    }

    public boolean pistaLimiteSuperior()
    {
        actualizarPalabrasOrdenadas();

        if(!limiteSuperiorEsPalabraReal())
        {
            return false;
        }

        int indiceSuperior = palabrasOrdenadas.indexOf(limiteSuperior);
        int indiceSecreto = palabrasOrdenadas.indexOf(palabraSecreta);
        int ultimoIndice = palabrasOrdenadas.size() - 1;

        if(indiceSuperior == -1 || indiceSuperior <= indiceSecreto + 1)
        {
            return false;
        }

        double porcentajeActual = getPorcentajeLimiteSuperior();
        double porcentajeNuevo = Math.min(99.0, porcentajeActual + 1.0);

        int distanciaTotal = ultimoIndice - indiceSecreto;
        int nuevoIndice = ultimoIndice - (int)Math.round((porcentajeNuevo / 100.0) * distanciaTotal);

        if(nuevoIndice >= indiceSuperior)
        {
            nuevoIndice = indiceSuperior - 1;
        }

        if(nuevoIndice <= indiceSecreto)
        {
            nuevoIndice = indiceSecreto + 1;
        }

        limiteSuperior = palabrasOrdenadas.get(nuevoIndice);
        pistaUsada = true;

        return true;
    }

    public char obtenerPrimeraLetra()
    {
        pistaUsada = true;
        return palabraSecreta.charAt(0);
    }

    public boolean limiteInferiorEsPalabraReal()
    {
        return palabrasOrdenadas.contains(limiteInferior);
    }

    public boolean limiteSuperiorEsPalabraReal()
    {
        return palabrasOrdenadas.contains(limiteSuperior);
    }

    public double getPorcentajeLimiteInferior()
    {
        actualizarPalabrasOrdenadas();

        int indiceSecreto = palabrasOrdenadas.indexOf(palabraSecreta);
        int indiceInferior = palabrasOrdenadas.indexOf(limiteInferior);

        if(indiceInferior == -1 || indiceSecreto <= 0)
        {
            return 0;
        }

        return (indiceInferior * 100.0) / indiceSecreto;
    }

    public double getPorcentajeLimiteSuperior()
    {
        actualizarPalabrasOrdenadas();

        int indiceSecreto = palabrasOrdenadas.indexOf(palabraSecreta);
        int indiceSuperior = palabrasOrdenadas.indexOf(limiteSuperior);
        int ultimoIndice = palabrasOrdenadas.size() - 1;

        if(indiceSuperior == -1 || indiceSecreto >= ultimoIndice)
        {
            return 0;
        }

        return ((ultimoIndice - indiceSuperior) * 100.0) / (ultimoIndice - indiceSecreto);
    }

    public boolean palabraExiste(String palabra)
    {
        return diccionario.existePalabra(palabra);
    }

    public boolean juegoTerminado()
    {
        return intentosActuales >= intentosMaximos;
    }

    public String getLimiteInferior()
    {
        return limiteInferior;
    }

    public String getLimiteSuperior()
    {
        return limiteSuperior;
    }

    public int getIntentosRestantes()
    {
        return intentosMaximos - intentosActuales;
    }

    public ArrayList<String> getIntentos()
    {
        return intentos;
    }

    public HashSet<Character> getLetrasUsadas()
    {
        return letrasUsadas;
    }

    public String getPalabraSecreta()
    {
        return palabraSecreta;
    }

    public Diccionario getDiccionario()
    {
        return diccionario;
    }

    public boolean pistaDisponible()
    {
        return !pistaUsada;
    }

    public ArrayList<Character> obtenerLetrasOrdenadas()
    {
        ArrayList<Character> lista = new ArrayList<>(letrasUsadas);
        lista.sort((a, b) -> Character.compare(a, b));

        return lista;
    }

    public void mostrarIntentosConLambda()
    {
        intentos.forEach(i -> System.out.println(i));
    }
}