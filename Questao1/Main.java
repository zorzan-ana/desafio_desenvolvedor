package Questao1;

public class Main {
    public static void main(String[] args) {
        int indice = 12;
        int soma = 0;
        int k = 1;

        while (k < indice) {
            k = k + 1;
            soma = soma + k;
        }

        System.out.println("Valor da variável SOMA: " + soma); 
        
        //Resultado
        // O valor mostrado no console será 77
    }
}