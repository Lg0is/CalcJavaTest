package core.classes.Dominio;
import java.util.Scanner;

public class Calculadora {
    Scanner input = new Scanner(System.in);
    public double somarDoisNumeros(){
        double primeiroNumero;
        System.out.println("insira primeiro numero:");
        primeiroNumero = input.nextDouble();
        if (primeiroNumero == 0){
            return 0;
        }

        return primeiroNumero;
    }
    public double somarDoisNumeros1(){
        double segundoNumero;
        System.out.println("insira o segundo numero");
        segundoNumero = input.nextDouble();
        if(segundoNumero == 0){
            return 0;
        }

        return segundoNumero;
    }
    public double resultado (double num1, double num2){
        return 0;


    }
    
}
