package vetorNumeros.app;

import vetorNumeros.service.VetorService;

public class ProgramaPrincipal {
public static void main(String[] args) {
    VetorService vetor = new VetorService();
    try { vetor.executarVetor(); } catch (java.util.concurrent.CancellationException ignored) { /* Usuário cancelou. */ }
}
}

