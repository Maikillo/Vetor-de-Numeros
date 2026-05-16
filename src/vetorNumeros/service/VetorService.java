package vetorNumeros.service;

import javax.swing.JOptionPane;

public class VetorService {

    public void executarVetor() {

        int[] numero = new int[5];
        int soma = 0;
        int media = 0;
        int maior = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;

        String numeroPar = "";
        String numeroImpar = "";

        for (int i = 0; i < numero.length; i++){
            numero[i] = Integer.parseInt(JOptionPane.showInputDialog("Digite um número: " + (i + 1)));
            soma += numero[i];
        }

        for(int i = 0; i < numero.length; i++){
            if(numero[i] < menor){
                menor = numero[i];
            }
            if(numero[i] > maior){
                maior = numero[i];
            }
            if(numero[i] % 2 == 0){
                numeroPar += numero[i] + " ";
            } else {
                numeroImpar += numero[i] + " ";
            }
        }
        media = soma / numero.length;
        JOptionPane.showMessageDialog(null, "Soma: " + soma + "\nMaior: " + maior + "\nMenor: " + menor + "\nMédia: " + media + "\nNúmeros pares: " + numeroPar + "\nNúmeros ímpares: " + numeroImpar);
    }
}
