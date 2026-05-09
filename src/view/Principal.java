package view;

import controller.OrdenarControl;
import br.elinos.ListaGenerica.Lista;

public class Principal {

	public static void main(String[] args) {
		OrdenarControl control = new OrdenarControl();
		Lista<Integer> lista = new Lista<>();
		
		int[] valores = {10,5,8,1,9,2,4,7,3,6};
		
		for (int v : valores) {
			try {
				lista.addLast(v);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
				
		System.out.print("Antes: [ ");
		mostrarLista(lista);
		System.out.print("]\n");
		
		try {
			control.sort(lista);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		System.out.print("Depois: [ ");
		mostrarLista(lista);
		System.out.print("]\n");
	}
	
	public static void mostrarLista(Lista<Integer> l) {
		int tamanho = l.size();
		
		for (int i = 0; i < tamanho; i ++) {
			try {
				System.out.print(l.get(i) + " ");
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}
}
