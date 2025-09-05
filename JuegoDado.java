
/**
 * juego de tres dados se tiran los tres dados 
 * gana el jugardor que tiene 3 valores iguales o la suma de los dados es mayor a 14
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class JuegoDado
{
    private Dado dado1;
    private Dado dado2;
    private Dado dado3;
    
    public JuegoDado(){
        dado1=new Dado();
        dado2=new Dado();
        dado3=new Dado();
    }
    public void lanzar3Dados(){
        dado1.lanzar();
        dado2.lanzar();
        dado3.lanzar();
    }
    public boolean sonLos3Iguales(){
        if (dado1.getCaraActual()==dado2.getCaraActual() && dado1.getCaraActual()==dado3.getCaraActual()){
            return true;
        }
        else {
            return false;
        }
    }
    
    public int[] getValores() {//retorna el valor de cada dado
    return new int[] { dado1.getCaraActual(), dado2.getCaraActual(), dado3.getCaraActual() };
}
    public int suma3Dados(){
        return dado1.getCaraActual()+dado2.getCaraActual()+dado3.getCaraActual();
    }
    public boolean ganador(){
        return sonLos3Iguales()||suma3Dados()>14;
    }
    public void jugar(){
        lanzar3Dados();
        System.out.println(dado1);
        System.out.println(dado3);
        System.out.println(dado2);
        System.out.println("La suma es: " + suma3Dados());
        if(ganador()){
            System.out.println("Felicidades has ganado");
        }else{
            System.out.println("Suerte a la proxima");
        }
        //tambien puede ser Strin resultado=ganador()?"felicidades":"suerte a la proxima"; operador ternario despues se imprime resultado
   
        
    }
}