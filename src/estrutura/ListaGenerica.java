package estrutura;

/**
 *
 * Usa um array interno de Object[] que dobra de tamanho quando necessário
 * (estratégia de crescimento amortizado O(1) por inserção).
 *
 * Operações principais:
 *   adicionar(T)       → O(1) amortizado
 *   adicionar(int, T)  → O(n)
 *   obter(int)         → O(1)
 *   remover(int)       → O(n)
 *   remover(T)         → O(n)
 *   contem(T)          → O(n)
 *   tamanho()          → O(1)
 *   estaVazia()        → O(1)
 *   limpar()           → O(1)
 */
public class ListaGenerica<T> {

    private static final int CAPACIDADE_INICIAL = 10;

    private Object[] dados;
    private int tamanho;

    // ------------------------------------------------------------------ //
    //  Construtores
    // ------------------------------------------------------------------ //

    public ListaGenerica() {
        dados = new Object[CAPACIDADE_INICIAL];
        tamanho = 0;
    }

    public ListaGenerica(int capacidadeInicial) {
        if (capacidadeInicial < 1) {
            throw new IllegalArgumentException("Capacidade inicial deve ser >= 1");
        }
        dados = new Object[capacidadeInicial];
        tamanho = 0;
    }

    // ------------------------------------------------------------------ //
    //  Inserção
    // ------------------------------------------------------------------ //

    /** Adiciona o elemento ao final da lista. */
    public void adicionar(T elemento) {
        garantirCapacidade(tamanho + 1);
        dados[tamanho] = elemento;
        tamanho++;
    }

    /** Insere o elemento na posição indicada, deslocando os seguintes. */
    public void adicionar(int indice, T elemento) {
        verificarIndiceInsercao(indice);
        garantirCapacidade(tamanho + 1);
        // Desloca elementos para a direita
        for (int i = tamanho; i > indice; i--) {
            dados[i] = dados[i - 1];
        }
        dados[indice] = elemento;
        tamanho++;
    }

    // ------------------------------------------------------------------ //
    //  Acesso
    // ------------------------------------------------------------------ //

    /** Retorna o elemento no índice especificado. */
    public T obter(int indice) {
        verificarIndice(indice);
        return (T) dados[indice];
    }

    /** Substitui o elemento no índice e retorna o valor anterior. */
    public T definir(int indice, T elemento) {
        verificarIndice(indice);
        T anterior = (T) dados[indice];
        dados[indice] = elemento;
        return anterior;
    }

    // ------------------------------------------------------------------ //
    //  Remoção
    // ------------------------------------------------------------------ //

    /** Remove e retorna o elemento no índice especificado. */
    public T remover(int indice) {
        verificarIndice(indice);
        T removido = (T) dados[indice];
        // Desloca elementos para a esquerda
        for (int i = indice; i < tamanho - 1; i++) {
            dados[i] = dados[i + 1];
        }
        dados[tamanho - 1] = null; // evita memory leak
        tamanho--;
        return removido;
    }

    /**
     * Remove a primeira ocorrência do objeto (comparação via equals).
     * @return true se o elemento foi encontrado e removido.
     */
    public boolean remover(T elemento) {
        int indice = indiceDe(elemento);
        if (indice == -1) return false;
        remover(indice);
        return true;
    }

    /** Esvazia a lista sem liberar o array interno. */
    public void limpar() {
        for (int i = 0; i < tamanho; i++) {
            dados[i] = null;
        }
        tamanho = 0;
    }

    // ------------------------------------------------------------------ //
    //  Busca
    // ------------------------------------------------------------------ //

    /**
     * Retorna o índice da primeira ocorrência do elemento,
     * ou -1 se não encontrado.
     */
    public int indiceDe(T elemento) {
        if (elemento == null) {
            for (int i = 0; i < tamanho; i++) {
                if (dados[i] == null) return i;
            }
        } else {
            for (int i = 0; i < tamanho; i++) {
                if (elemento.equals(dados[i])) return i;
            }
        }
        return -1;
    }

    /** Verifica se o elemento está presente na lista. */
    public boolean contem(T elemento) {
        return indiceDe(elemento) != -1;
    }

    // ------------------------------------------------------------------ //
    //  Informações gerais
    // ------------------------------------------------------------------ //

    /** Número de elementos armazenados. */
    public int tamanho() {
        return tamanho;
    }

    /** Retorna true se a lista não contém nenhum elemento. */
    public boolean estaVazia() {
        return tamanho == 0;
    }

    // ------------------------------------------------------------------ //
    //  Utilitários
    // ------------------------------------------------------------------ //

    /**
     * Retorna um array de Object[] contendo apenas os elementos válidos.
     * Útil para iteração for-each externa com índice.
     */
    public Object[] paraArray() {
        Object[] copia = new Object[tamanho];
        for (int i = 0; i < tamanho; i++) {
            copia[i] = dados[i];
        }
        return copia;
    }

    @Override
    public String toString() {
        if (tamanho == 0) return "[]";
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < tamanho; i++) {
            sb.append(dados[i]);
            if (i < tamanho - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    // ------------------------------------------------------------------ //
    //  Métodos internos privados
    // ------------------------------------------------------------------ //

    /** Dobra a capacidade do array interno quando necessário. */
    private void garantirCapacidade(int capacidadeMinima) {
        if (capacidadeMinima > dados.length) {
            int novaCapacidade = dados.length * 2;
            if (novaCapacidade < capacidadeMinima) {
                novaCapacidade = capacidadeMinima;
            }
            Object[] novoDados = new Object[novaCapacidade];
            for (int i = 0; i < tamanho; i++) {
                novoDados[i] = dados[i];
            }
            dados = novoDados;
        }
    }

    private void verificarIndice(int indice) {
        if (indice < 0 || indice >= tamanho) {
            throw new IndexOutOfBoundsException(
                    "Índice " + indice + " inválido para lista de tamanho " + tamanho);
        }
    }

    private void verificarIndiceInsercao(int indice) {
        if (indice < 0 || indice > tamanho) {
            throw new IndexOutOfBoundsException(
                    "Índice de inserção " + indice + " inválido para lista de tamanho " + tamanho);
        }
    }
}
