
/**
 * Dibuja las caras del dado.
 * Dibujo del dado
 * @author (MIA ESPINOZA) 
 * @version (a version number or a date)
 */
public class DadoGrafico {
    private Square cuadrado;
    private Circle cl1;
    private Circle cl2;
    private Circle cl3;
    private Circle cl4;
    private Circle cl5;
    private Circle cl6;
    private Circle cl7;

    public DadoGrafico(int x, int y) {
        // Ajustamos posiciones relativas al dado
        cl1 = new Circle(35,x+80, y+80, "magenta");
        cl2 = new Circle(35,x+40, y+40, "magenta");
        cl3 = new Circle(35,x+120, y+120, "magenta");
        cl4 = new Circle(35,x+120, y+40, "magenta");
        cl5 = new Circle(35,x+40, y+120, "magenta");
        cl6 = new Circle(35,x+80, y+40, "magenta");
        cl7 = new Circle(35,x+80, y+120, "magenta");
        cuadrado = new Square(200, x, y, "black", true);
    }

    public void dibujarCara(int cara) {
        cuadrado.makeVisible();
        cl1.makeInvisible();
        cl2.makeInvisible();
        cl3.makeInvisible();
        cl4.makeInvisible();
        cl5.makeInvisible();
        cl6.makeInvisible();
        cl7.makeInvisible();
        switch(cara) {
            case 1:
                cl1.makeVisible();
                break;
            case 2:
                cl2.makeVisible();
                cl3.makeVisible();
                break;
            case 3:
                cl1.makeVisible();
                cl2.makeVisible();
                cl3.makeVisible();
                break;
            case 4:
                cl2.makeVisible();
                cl3.makeVisible();
                cl4.makeVisible();
                cl5.makeVisible();
                break;
            case 5:
                cl1.makeVisible();
                cl2.makeVisible();
                cl3.makeVisible();
                cl4.makeVisible();
                cl5.makeVisible();
                break;
            case 6:
                cl2.makeVisible();
                cl3.makeVisible();
                cl4.makeVisible();
                cl5.makeVisible();
                cl6.makeVisible();
                cl7.makeVisible();
                break;
            default:
                System.out.println("Valor de dado no válido");
        }
    
    }
}
