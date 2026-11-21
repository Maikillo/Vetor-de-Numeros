package vetorNumeros.service;

import javax.swing.JOptionPane;

public class VetorService {

    public void executarVetor() {

        int[] numero = new int[5];
        long soma = 0;
        double media = 0;
        int maior = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;

        String numeroPar = "";
        String numeroImpar = "";

        for (int i = 0; i < numero.length; i++){
            numero[i] = lerInteiro("Digite um número: " + (i + 1));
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
        media = (double) soma / numero.length;
        JOptionPane.showMessageDialog(null, "Soma: " + soma + "\nMaior: " + maior + "\nMenor: " + menor + "\nMédia: " + media + "\nNúmeros pares: " + numeroPar + "\nNúmeros ímpares: " + numeroImpar);
    }
    private Integer lerInteiro(String mensagem) {
        while (true) {
            String valor = JOptionPane.showInputDialog(mensagem);
            if (valor == null) throw new java.util.concurrent.CancellationException();
            try { return Integer.valueOf(valor.trim()); }
            catch (NumberFormatException e) { JOptionPane.showMessageDialog(null, "Digite um número inteiro válido."); }
        }
    }
}

