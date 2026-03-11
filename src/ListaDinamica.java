public class ListaDinamica implements ListaOperacoes {
    No inicio;

    public ListaDinamica() {
        this.inicio = new No(null);
        System.out.println("Lista dinâmica criada com sucesso!");
    }

    public void adicionarElemento(String elemento) {

        if(inicioEstaVazio()) {
            this.inicio.setConteudo(elemento);
        } else {
            No aux = this.inicio;
            No novoNo = new No(elemento);
            while(aux.getProx() != null) {
                aux = aux.getProx();
            }
            aux.setProx(novoNo);
        }
    }

    public void exibir() {
        if(inicioEstaVazio()) {
            System.out.println("Não existem elementos na lista dinâmica.");
        } else {
            No aux = this.inicio;


            while(aux != null) {
                System.out.println(aux.getConteudo());
                aux = aux.getProx();
            }
            
        }
    }

    @Override
    public int contar() {
        if(inicioEstaVazio()) return 0;
        int c = 0;
        No aux = this.inicio;
        while(aux != null) {
            if(aux.getConteudo() != null) c++;
            aux = aux.getProx();
        }
        return c;
    }

    @Override
    public int removerTodas(String elemento) {
        int removidos = 0;
        if(inicioEstaVazio()) return 0;

        
        while(!inicioEstaVazio() && this.inicio.getConteudo() != null && this.inicio.getConteudo().equals(elemento)) {
            removidos++;
            if(this.inicio.getProx() == null) {
                this.inicio.setConteudo(null);
                return removidos;
            } else {
                this.inicio = this.inicio.getProx();
            }
        }

        No prev = this.inicio;
        No curr = prev.getProx();
        while(curr != null) {
            if(curr.getConteudo() != null && curr.getConteudo().equals(elemento)) {
                removidos++;
                prev.setProx(curr.getProx());
                curr = prev.getProx();
            } else {
                prev = curr;
                curr = curr.getProx();
            }
        }
        if(removidos > 0) System.out.println("Foram removidas " + removidos + " ocorrências de " + elemento + ".");
        return removidos;
    }

    @Override
    public int adicionarVarios(String[] elementos) {
        int adicionados = 0;
        for (String el : elementos) {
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
        No aux = this.inicio;
        int i = 0;
        while(aux != null) {
            if(aux.getConteudo() != null) {
                if(i == indice) return aux.getConteudo();
                i++;
            }
            aux = aux.getProx();
        }
        return null;
    }

    @Override
    public boolean inserir(int indice, String elemento) {
        if(indice < 0) return false;
        int n = contar();
        if(indice > n) return false;

        if(inicioEstaVazio()) {
            if(indice == 0) {
                this.inicio.setConteudo(elemento);
                return true;
            } else {
                return false;
            }
        }

        if(indice == 0) {
            No novo = new No(elemento);
            novo.setProx(this.inicio);
            this.inicio = novo;
            return true;
        }

        No aux = this.inicio;
        int i = 0;
        while(aux != null && i < indice - 1) {
            if(aux.getConteudo() != null) i++;
            aux = aux.getProx();
        }
        if(aux == null) return false;
        No novoNo = new No(elemento);
        novoNo.setProx(aux.getProx());
        aux.setProx(novoNo);
        return true;
    }

    @Override
    public String removerPorIndice(int indice) {
        if(indice < 0) return null;
        int n = contar();
        if(indice >= n) return null;
        if(inicioEstaVazio()) return null;

        if(indice == 0) {
            String removido = this.inicio.getConteudo();
            if(this.inicio.getProx() == null) {
                this.inicio.setConteudo(null);
            } else {
                this.inicio = this.inicio.getProx();
            }
            System.out.println("Elemento " + removido + " removido da posição 0.");
            return removido;
        }

        No prev = this.inicio;
        int i = 0;
        while(prev != null && i < indice - 1) {
            if(prev.getConteudo() != null) i++;
            prev = prev.getProx();
        }
        if(prev == null || prev.getProx() == null) return null;
        String removido = prev.getProx().getConteudo();
        prev.setProx(prev.getProx().getProx());
        System.out.println("Elemento " + removido + " removido da posição " + indice + ".");
        return removido;
    }

    @Override
    public void limpar() {
        this.inicio = new No(null);
        System.out.println("Lista dinâmica limpa.");
    }

    @Override
    public int ultimoIndiceDe(String elemento) {
        int last = -1;
        int i = 0;
        No aux = this.inicio;
        while(aux != null) {
            if(aux.getConteudo() != null && aux.getConteudo().equals(elemento)) last = i;
            if(aux.getConteudo() != null) i++;
            aux = aux.getProx();
        }
        return last;
    }

    @Override
    public int contarOcorrencias(String elemento) {
        int c = 0;
        No aux = this.inicio;
        while(aux != null) {
            if(aux.getConteudo() != null && aux.getConteudo().equals(elemento)) c++;
            aux = aux.getProx();
        }
        return c;
    }

    @Override
    public int substituir(String antigo, String novo) {
        int trocados = 0;
        No aux = this.inicio;
        while(aux != null) {
            if(aux.getConteudo() != null && aux.getConteudo().equals(antigo)) {
                aux.setConteudo(novo);
                trocados++;
            }
            aux = aux.getProx();
        }
        if(trocados > 0) System.out.println("Substituídas " + trocados + " ocorrências de " + antigo + ".");
        return trocados;
    }

    private boolean inicioEstaVazio() {
        if(this.inicio.getConteudo() == null) {
            return true;
        } else {
            return false;
        }
    }

    public void removerElemento(String elemento) {
        if(inicioEstaVazio()) {
            System.out.println("Não há elementos a serem removidos.");
        } else {
            if(procurarElemento(elemento)) {
               
                if(this.inicio.getProx() == null) {
                    System.out.println("Elemento " + elemento + " removido!");
                    this.inicio.setConteudo(null);
                }
               
                else if(this.inicio.getProx() != null) {
                    No aux = this.inicio;
                    while(aux != null) {
                        if (this.inicio.getConteudo().equals(elemento)) {
                            System.out.println("Elemento " + elemento + " removido!");
                            this.inicio = this.inicio.getProx();
                            return;
                        } else if(aux.getProx().getConteudo().equals(elemento)) {
                            System.out.println("Elemento " + elemento + " removido!");
                            aux.setProx(aux.getProx().getProx());
                            return;
                        }
                        aux = aux.getProx();
                    }
                }
            }
        }
    }

    public boolean procurarElemento(String elemento) {
        if(inicioEstaVazio()) {
            System.out.println("Não há elementos a serem procurados.");
        } else {
            No aux = this.inicio;
            while(aux != null) {
                if(aux.getConteudo().equals(elemento)) {
                    System.out.println("Elemento " + elemento + " encontrado!");
                    return true;
                }
                aux = aux.getProx();
            }
            System.out.println("Elemento " + elemento + " não existe na lista.");
        }
        return false;
    }
}
