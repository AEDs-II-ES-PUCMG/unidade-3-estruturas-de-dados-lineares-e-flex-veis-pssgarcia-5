import java.util.NoSuchElementException;

public class Pilha<E> {

	private Celula<E> topo;
	private Celula<E> fundo;

	public Pilha() {

		Celula<E> sentinela = new Celula<E>();
		fundo = sentinela;
		topo = sentinela;

	}

	public boolean vazia() {
		return fundo == topo;
	}

	public void empilhar(E item) {

		topo = new Celula<E>(item, topo);
	}

	public E desempilhar() {

		E desempilhado = consultarTopo();
		topo = topo.getProximo();
		return desempilhado;

	}

	public E consultarTopo() {

		if (vazia()) {
			throw new NoSuchElementException("Nao há nenhum item na pilha!");
		}

		return topo.getItem();

	}

	/**
	 * Cria e devolve uma nova pilha contendo os primeiros numItens elementos
	 * do topo da pilha atual.
	 * 
	 * Os elementos são mantidos na mesma ordem em que estavam na pilha original.
	 * Caso a pilha atual possua menos elementos do que o valor especificado,
	 * uma exceção será lançada.
	 *
	 * @param numItens o número de itens a serem copiados da pilha original.
	 * @return uma nova instância de Pilha<E> contendo os numItens primeiros elementos.
	 * @throws IllegalArgumentException se a pilha não contém numItens elementos.
	 */
	public Pilha<E> subPilha(int numItens) {
		if (numItens < 0) {
			throw new IllegalArgumentException("numItens não pode ser negativo.");
		}

		Pilha<E> temp = new Pilha<>();
		Pilha<E> resultado = new Pilha<>();

		int contador = 0;
		while (!this.vazia() && contador < numItens) {
			temp.empilhar(this.desempilhar());
			contador++;
		}

		while (!temp.vazia()) {
			E item = temp.desempilhar();
			this.empilhar(item);      
			resultado.empilhar(item); 
		}

		return resultado;
	}

	public void mostrar() {
        Pilha<E> aux = new Pilha<>();

        if (this.vazia()) {
            System.out.println("(vazia)");
            return;
        }

        while (!this.vazia()) {
            E item = this.desempilhar();
            System.out.println(item);
            aux.empilhar(item);
        }

        while (!aux.vazia()) {
            this.empilhar(aux.desempilhar());
        }
    }
}