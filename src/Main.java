import java.util.Scanner;

public class Main {

    static char[][] tablero = new char[3][3]; // matriz del tablero
    static Scanner scanner = new Scanner(System.in); // leer datos del usuario

    public static void main(String[] args) {
        mostrarBienvenida(); // mostrar título
        iniciarTablero();    // inicializar tablero
        jugar();             // iniciar el juego
    }

    // Mostrar título del juego
    static void mostrarBienvenida(){
        System.out.printf("""
        =================================
        |         JUEGO DEL GATO        |
        =================================
        | Jugador 1 = X                 |
        | Jugador 2 = O                 |
        | Ingresa fila y columna (1-3)  |
        =================================
        """);
    }

    // Llenar el tablero con espacios vacíos
    static void iniciarTablero(){
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                tablero[i][j] = ' '; // cada casilla inicia vacía
            }
        }
    }

    // Mostrar el tablero en consola
    static void mostrarTablero(){
        for(int i = 0; i < 3; i++){

            for(int j = 0; j < 3; j++){
                System.out.print(" " + tablero[i][j] + " ");

                if(j < 2){
                    System.out.print("|"); // separador vertical
                }
            }

            System.out.println();

            if(i < 2){
                System.out.println("---+---+---"); // separador horizontal
            }
        }
    }

    // Método que controla el juego
    static void jugar(){

        char jugador = 'X'; // empieza jugador 1
        int fila, columna;
        int movimientos = 0; // contar jugadas

        while(true){

            mostrarTablero();

            System.out.println("\nTurno del jugador " + jugador);

            // Validar entrada correcta
            System.out.print("Fila (1-3): ");
            fila = scanner.nextInt() - 1;

            System.out.print("Columna (1-3): ");
            columna = scanner.nextInt() - 1;

            // Validar rango
            if(fila < 0 || fila > 2 || columna < 0 || columna > 2){
                System.out.println("❌ Opción inválida. Intenta de nuevo.");
                continue; // regresa al inicio del ciclo
            }

            // Validar si está ocupada
            if(tablero[fila][columna] == ' '){

                tablero[fila][columna] = jugador;
                movimientos++;

                // Verificar si ganó
                if(verificarGanador(jugador)){
                    mostrarTablero();
                    System.out.println("🎉 ¡Ganó el jugador " + jugador + "!");
                    break; // terminar juego
                }

                // Verificar empate
                if(movimientos == 9){
                    mostrarTablero();
                    System.out.println("🤝 ¡Es un empate!");
                    break;
                }

                // Cambiar jugador
                if(jugador == 'X'){
                    jugador = 'O';
                }else{
                    jugador = 'X';
                }

            }else{
                System.out.println("⚠️ Esa posición ya está ocupada.");
            }
        }
    }

    // Método para verificar si alguien ganó
    static boolean verificarGanador(char j){

        // Filas
        for(int i = 0; i < 3; i++){
            if(tablero[i][0] == j && tablero[i][1] == j && tablero[i][2] == j){
                return true;
            }
        }

        // Columnas
        for(int i = 0; i < 3; i++){
            if(tablero[0][i] == j && tablero[1][i] == j && tablero[2][i] == j){
                return true;
            }
        }

        // Diagonales
        if(tablero[0][0] == j && tablero[1][1] == j && tablero[2][2] == j){
            return true;
        }

        if(tablero[0][2] == j && tablero[1][1] == j && tablero[2][0] == j){
            return true;
        }

        return false; // nadie ha ganado
    }
}