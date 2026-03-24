public class PilhaDinamica {
    private No topo;
    private int tamanho;

    public PilhaDinamica() {
        this.topo = null;
        this.tamanho = 0;
        System.out.println("Pilha dinâmica criada com sucesso!");
    }


    public void empilhar(String elemento) {
        No novoNo = new No(elemento);

        if (estaVazia()) {
            this.topo = novoNo;
        } else {
            novoNo.setProx(this.topo);
            this.topo = novoNo;
        }
        this.tamanho++;
        System.out.println("Elemento '" + elemento + "' empilhado com sucesso!");
    }

    public String desempilhar() {
        if (estaVazia()) {
            System.out.println("Erro: A pilha está vazia. Não há o que desempilhar.");
            return null;
        } else {
            String removido = this.topo.getConteudo();
            this.topo = this.topo.getProx();
            this.tamanho--;
            return removido;
        }
    }

    public String espiarTopo() {
        if (estaVazia()) {
            System.out.println("A pilha está vazia.");
            return null;
        }
        return this.topo.getConteudo();
    }


    public boolean estaVazia() {
        return this.topo == null;
    }


    public int contar() {
        return this.tamanho;
    }

    public void exibir() {
        if (estaVazia()) {
            System.out.println("Pilha Vazia.");
            return;
        }
        System.out.println("--- Status da Pilha Dinâmica ---");
        No aux = this.topo;
        int posicao = this.tamanho - 1;

        while (aux != null) {
            System.out.println("[" + posicao + "] " + aux.getConteudo() + (aux == this.topo ? " <- TOPO" : ""));
            aux = aux.getProx();
            posicao--;
        }
        System.out.println("--------------------------------");
    }

    public void limpar() {
        this.topo = null;
        this.tamanho = 0;
        System.out.println("Pilha dinâmica esvaziada.");
    }
}