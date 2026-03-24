public class Main {
    public static void main(String[] args) {

        System.out.println("=========================================");
        System.out.println("   TESTANDO A PILHA SIMPLES (VETOR)      ");
        System.out.println("=========================================");

        PilhaSimples pilhaSimples = new PilhaSimples(3);

        System.out.println("\n--- Empilhando (Push) ---");
        pilhaSimples.empilhar("Prato Azul");
        pilhaSimples.empilhar("Prato Verde");
        pilhaSimples.empilhar("Prato Vermelho");
        pilhaSimples.exibir();

        System.out.println("\n--- Testando limite (Cheia) ---");
        pilhaSimples.empilhar("Prato Amarelo");

        System.out.println("\n--- Desempilhando (Pop) - LIFO ---");
        String retirado = pilhaSimples.desempilhar();
        System.out.println("Elemento retirado: " + retirado);
        pilhaSimples.exibir();


        System.out.println("\n\n=========================================");
        System.out.println("   TESTANDO A PILHA DINÂMICA (NÓS)       ");
        System.out.println("=========================================");

        PilhaDinamica pilhaDinamica = new PilhaDinamica();

        System.out.println("\n--- Empilhando (Push) ---");
        pilhaDinamica.empilhar("Livro 1");
        pilhaDinamica.empilhar("Livro 2");
        pilhaDinamica.empilhar("Livro 3");
        pilhaDinamica.exibir();

        System.out.println("\n--- Desempilhando (Pop) - LIFO ---");
        System.out.println("Elemento retirado: " + pilhaDinamica.desempilhar());
        pilhaDinamica.exibir();

        System.out.println("\n--- Espiando o Topo (Peek) ---");
        System.out.println("Quem ficou no topo agora é: " + pilhaDinamica.espiarTopo());
    }
}