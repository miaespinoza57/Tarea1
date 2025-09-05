import java.util.Scanner;

/**
 * Write a description of class Main here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Main {
    public static void main(String[] args) {
        JuegoDado juego = new JuegoDado();
        DadoGrafico dadoGrafico1 = new DadoGrafico(50, 50);
        DadoGrafico dadoGrafico2 = new DadoGrafico(300, 50);
        DadoGrafico dadoGrafico3 = new DadoGrafico(550, 50);
        int[] valores = juego.getValores();
        Scanner sc = new Scanner(System.in);
        String opcion = "";
        while (true) {
            System.out.println("Elige una opción:");
            System.out.println("1. Lanzar dados");
            System.out.println("2. Salir");
            System.out.print(">> ");
            opcion = sc.nextLine();
            if (opcion.equals("2")) {
                System.out.println("Juego terminado. ¡Gracias por jugar!");
                break;
            } else if (opcion.equals("1")) {
                juego.lanzar3Dados();
                valores = juego.getValores();
                dadoGrafico1.dibujarCara(valores[0]);
                dadoGrafico2.dibujarCara(valores[1]);
                dadoGrafico3.dibujarCara(valores[2]);
                System.out.println("Dado 1: " + valores[0] + " | Dado 2: " + valores[1] + " | Dado 3: " + valores[2]);
                System.out.println("Suma: " + juego.suma3Dados());
                if(juego.ganador()) {
                    System.out.println("Felicidades, ganaste!");
                } else {
                    System.out.println("Suerte a la próxima...");
                }
                System.out.println("-----------------------------");
            } else {
                System.out.println(" Opción inválida, intenta de nuevo.");
            }
        }

        sc.close();
        }
    
}
