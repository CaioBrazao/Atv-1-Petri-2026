public class ListaSimples implements ListaOperacoes {
    String [] lista;
    public ListaSimples(int tamanho) {
        this.lista = new String[tamanho];
        System.out.println("Lista criada com sucesso! Existem " + tamanho + " posições disponíveis.");
    }

    public void adicionarElemento(String elemento) {
        if(!this.estaCheia()) {
            this.lista[encontrarPosicao()] = elemento;
            System.out.println("Elemento " + elemento + "  adicionado com sucesso!");
        }
    }

    public boolean estaCheia() {
        for (int i = 0; i < this.lista.length; i++) {
            if(this.lista[i] == null) {
                return false;
            }
        }
        System.out.println("Não há espaço disponível na lista.");
        return true;
    }

    public boolean estaVazia() {
        for (int i = 0; i < this.lista.length; i++) {
            if(this.lista[i] != null) {
                return false;
            }
        }
        return true;
    }

    private int encontrarPosicao() {
        int i;
        for (i = 0; i < this.lista.length; i++) {
            if(this.lista[i] == null) {
               break;
            }
        }
        return i;
    }

    public void exibirElementos() {
        for (int i = 0; i < this.lista.length; i++) {
            System.out.println("Lista[" + i + "] = " + this.lista[i]);
        }
    }

    public void removerElemento(String elemento) {
        boolean removido = false;
        if(!estaVazia()) {
            for (int i = 0; i < this.lista.length; i++) {
                if(this.lista[i] != null && this.lista[i].equals(elemento)) {
                    this.lista[i] = null;
                    removido = true;
                }
            }
        }
        if(removido) {
            System.out.println("O elemento " + elemento + " foi removido com sucesso!");
        } else {
            System.out.println("O elemento " + elemento + " não existe na lista.");
        }
    }

    public void buscarElemento(String elemento) {
        boolean encontrado = false;
        if(!estaVazia()) {
            for (int i = 0; i < this.lista.length; i++) {
                if(this.lista[i] != null && this.lista[i].equals(elemento)) {
                    encontrado = true;
                }
            }
        }
        if(encontrado) {
            System.out.println("O elemento " + elemento + " existe na lista!");
        } else {
            System.out.println("O elemento " + elemento + " não existe na lista.");
        }
    }

    @Override
    public int contar() {
        int c = 0;
        for (int i = 0; i < this.lista.length; i++) {
            if(this.lista[i] != null) c++;
        }
        return c;
    }

    @Override
    public int removerTodas(String elemento) {
        int removidos = 0;
        int write = 0;
        int n = contar();
        for (int read = 0; read < n; read++) {
            if(this.lista[read] != null && this.lista[read].equals(elemento)) {
                removidos++;
            } else {
                this.lista[write++] = this.lista[read];
            }
        }
        // limpar o restante
        for (int k = write; k < this.lista.length; k++) {
            this.lista[k] = null;
        }
        if(removidos > 0) System.out.println("Foram removidas " + removidos + " ocorrências de " + elemento + ".");
        return removidos;
    }

    @Override
    public int adicionarVarios(String[] elementos) {
        int adicionados = 0;
        for (String el : elementos) {
            if(this.estaCheia()) break;
            this.adicionarElemento(el);
            adicionados++;
        }
        return adicionados;
    }

    @Override
    public String obter(int indice) {
        if(indice < 0) return null;
        int n = contar();
        if(indice >= n) return null;
        return this.lista[indice];
    }

    @Override
    public boolean inserir(int indice, String elemento) {
        int n = contar();
        if(indice < 0 || indice > n) return false;
        if(estaCheia()) {
            System.out.println("Não há espaço para inserir.");
            return false;
        }
        for (int i = n; i > indice; i--) {
            this.lista[i] = this.lista[i-1];
        }
        this.lista[indice] = elemento;
        return true;
    }

    @Override
    public String removerPorIndice(int indice) {
        int n = contar();
        if(indice < 0 || indice >= n) return null;
        String removido = this.lista[indice];
        for (int i = indice; i < n-1; i++) {
            this.lista[i] = this.lista[i+1];
        }
        this.lista[n-1] = null;
        System.out.println("Elemento " + removido + " removido da posição " + indice + ".");
        return removido;
    }

    @Override
    public void limpar() {
        for (int i = 0; i < this.lista.length; i++) this.lista[i] = null;
        System.out.println("Lista limpa.");
    }

    @Override
    public int ultimoIndiceDe(String elemento) {
        int last = -1;
        int n = contar();
        for (int i = 0; i < n; i++) {
            if(this.lista[i] != null && this.lista[i].equals(elemento)) last = i;
        }
        return last;
    }

    @Override
    public int contarOcorrencias(String elemento) {
        int c = 0;
        int n = contar();
        for (int i = 0; i < n; i++) {
            if(this.lista[i] != null && this.lista[i].equals(elemento)) c++;
        }
        return c;
    }

    @Override
    public int substituir(String antigo, String novo) {
        int trocados = 0;
        int n = contar();
        for (int i = 0; i < n; i++) {
            if(this.lista[i] != null && this.lista[i].equals(antigo)) {
                this.lista[i] = novo;
                trocados++;
            }
        }
        if(trocados > 0) System.out.println("Substituídas " + trocados + " ocorrências de " + antigo + ".");
        return trocados;
    }
}
