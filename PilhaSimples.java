public class PilhaSimples {
    private String[] elementos;
    private int topo;

    public PilhaSimples(int capacidade) {
        this.elementos = new String[capacidade];
        this.topo = -1;
        System.out.println("Pilha simples criada com capacidade para " + capacidade + " elementos.");
    }


    public void empilhar(String elemento) {
        if (estaCheia()) {
            System.out.println("Erro: A pilha está cheia. Não é possível empilhar '" + elemento + "'.");
        } else {
            this.topo++;
            this.elementos[this.topo] = elemento;
            System.out.println("Elemento '" + elemento + "' empilhado com sucesso!");
        }
    }

    public String desempilhar() {
        if (estaVazia()) {
            System.out.println("Erro: A pilha está vazia. Não há o que desempilhar.");
            return null;
        } else {
            String removido = this.elementos[this.topo];
            this.elementos[this.topo] = null;
            this.topo--;
            return removido;
        }
    }

    public String espiarTopo() {
        if (estaVazia()) {
            System.out.println("A pilha está vazia.");
            return null;
        }
        return this.elementos[this.topo];
    }


    public boolean estaVazia() {
        return this.topo == -1;
    }

    public boolean estaCheia() {
        return this.topo == this.elementos.length - 1;
    }


    public int contar() {
        return this.topo + 1;
    }

    public void exibir() {
        if (estaVazia()) {
            System.out.println("Pilha Vazia.");
            return;
        }
        System.out.println("--- Status da Pilha ---");
        for (int i = this.topo; i >= 0; i--) {
            System.out.println("[" + i + "] " + this.elementos[i] + (i == this.topo ? " <- TOPO" : ""));
        }
        System.out.println("-----------------------");
    }

    public void limpar() {
        for (int i = 0; i <= this.topo; i++) {
            this.elementos[i] = null;
        }
        this.topo = -1;
        System.out.println("Pilha esvaziada.");
    }
}