package aventura.app;

import java.util.Scanner;

/**
 * Clase principal del juego "Tu Propia Aventura".
 * Esqueleto para la Misión 1 (UD1-UD3).
 * VUESTRO TRABAJO es rellenar todos los TODO
 */
public class Juego {

    // --- NÚCLEO: Definición de Datos (FASE 1) ---
    // Esta parte os la damos HECHA. Es el "contrato" del núcleo.

    private static String descripcionJuego = "Despiertas con un dolor de cabeza del copón, notas el calor de una hoguera por detrás. " +
            "¡Parece que estás soñando!, no entiendes nada, solo quieres volver a casa y no sabes cómo " +
            "¿Cómo has llegado ahí? ¿No estabas con tus amigos hace nada?";

    // El mapa de habitaciones.
    // TODO: (Skin) ¡Rellenad esto con vuestras descripciones!
    private static String[] habitaciones = {
            "Estás en una cueva húmeda y llena de humo. Ves a unos trogloditas golpeando piedras junto a una hoguera y, al fondo, un portal vibrando en la oscuridad.",  // Posición 0 Prehistoria
            "El calor te golpea de golpe. Estás dentro de una cámara de piedra con antorchas, jeroglíficos por todas las paredes y otro portal al final del pasillo.", // Posición 1 Egipto
            "El aire aquí es helado. Estás en un salón de piedra oscuro con estandartes rotos, sombras que se alargan y un último portal brillando frente a ti.", // Posición 2 Edad Media
            "Todo el ruido desaparece. Estás en una habitación completamente blanca y vacía, viendo un único botón rojo en el centro.", // Posición 3 Sala blanca
            "La luz blanca se apaga y vuelve el sonido amortiguado de la música. Estás de rodillas en el suelo sucio de un baño, abrazado al váter y vomitando.", // Posición 4 Cuarto de baño
            // Borra las habitaciones y escribe las tuyas
    };

    // Los objetos que hay en cada habitación.
    // TODO: (Skin) Rellenad esto con vuestros objetos
    private static String[][] objetosMapa = {
            {"trozo de carne cruda", "piedra de sílex" , "palo grueso"},           // Objetos en Habitación 0 Prehistoria
            {"papiro desgastado", "escarabajo dorado", "cántaro con agua"},           // Objetos en Habitación 1 Egipto
            {"capa de lana gruesa", "llave de hierro oxidada", "cáliz de plata"},      // Objetos en Habitación 2 Edad Media
            {"espejo de mano", "vaso de plástico", "pulsera de fiesta"},      // Objetos en Habitación 3 Sala blanca
            {"botella de agua", "toalla húmeda", "móvil vibrando"},      // Objetos en Habitación 4 Cuarto de baño
    };

    // El inventario del jugador. Tamaño fijo.
    private static String[] inventario = new String[5];

    // Variable que guarda la posición actual del jugador
    private static int habitacionActual = 0; // Empezamos en la primera habitación

    // --- FIN DE LA DEFINICIÓN DE DATOS ---


    public static void main(String[] args) {
        // Puedes utilizar la clase MiEntradaSalida, que viviría en el paquete io
        Scanner scanner = new Scanner(System.in);
        boolean jugando = true;

        System.out.println("¡Bienvenido a 'TU PROPIA AVENTURA'!");
        System.out.println("------------------------------------------");

        // TODO 1a: Muestra la descripción general del juego

        // TODO 1b: Muestra la descripción de la primera habitación
        // Pista: System.out.println(habitaciones[...]);


        // TODO 2: Iniciar el bucle principal del juego (game loop)
        while (jugando) {

            // TODO 3: Leer el comando del usuario por teclado
            System.out.print("\n> ");
            //String comando = ...;

            /*
            TODO 4: Crear un 'switch' o una estructura 'if-else if'
             para procesar el 'comando' del usuario.
             Debe gestionar como mínimo: "ayuda", "mirar", "inventario",
             "ir derecha", "ir izquierda", "coger [objeto]" y "salir".
             */


        }

        System.out.println("¡Gracias por jugar!");
        scanner.close();
    }

    /*
    (Opcional - Buenas Prácticas)
    Si el 'switch' se vuelve muy grande, podéis crear métodos privados
    para organizar el código, por ejemplo:
    private static void procesarComandoCoger(String comando) { ... }
    private static void mostrarInfoHabitacion() { ... }
    */
}