package controller;

import br.elinos.ListaGenerica.Lista;

public class OrdenarControl {
	
	public void sort(Lista<Integer> lista) throws Exception {
		if (lista.isEmpty()) {
			throw new Exception("Lista vazia");
		}
		int tamanho = lista.size();
		
		for (int i = 0; i < tamanho - 1; i ++) {
			for (int j = 0; j < tamanho - 1; j++) {
				Integer atual = lista.get(j);
				Integer proximo = lista.get(j + 1);
				
				if (atual > proximo) {
					lista.remove(j);
					lista.add(proximo, j);
					
					lista.remove(j + 1);
					lista.add(atual, j + 1);
				}
			}
		}
	}
}
