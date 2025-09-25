
public class EsercitazioniJava {

	public static void main(String args[]) {
		// stampaFor();
		// sommaNumeri();
		// multiplo();
		// arraySemplice();
		// arraySomma();
		// arrayCondizione();
		// contaElementi();
		// serieInversa();
		// trovaIlMassimo();
		// contaPari();
		// sommaCondizionata();
		// mediaElementi();
		// nuovoArray();
		// minEmax();
		// contaPariDispari();
		// multipli();
		arrayInverso();
	}

	public static void stampaFor() {
		for (int i = 1; i <= 20; i++) {
			System.out.print(i + "\t");
		}
	}

	public static void sommaNumeri() { // Calcola e stampa la somma di tutti i numeri da 1 a 50.

		int somma = 0;
		for (int i = 1; i <= 50; i++) {
			somma += i;

		}
		System.out.println(somma);
	}

	public static void multiplo() {

		for (int i = 1; i <= 100; i++) {
			if (i % 3 == 0) {
				System.out.println(i);
			}

		}
	}

	public static void arraySemplice() { // Dato un array di interi [2, 5, 8, 12, 20], stampa ogni elemento.

		int[] array = { 2, 5, 8, 12, 20 };
		for (int i = 0; i < array.length; i++) {
			System.out.println(array[i]);
		}

	}

	public static void arraySomma() { // Dato un array di numeri [3, 7, 1, 9, 4], calcola e stampa la somma di tutti
										// gli elementi.

		int[] numeri = { 3, 7, 1, 9, 4 };

		int sommaElementi = 0;
		for (int i = 0; i < numeri.length; i++) {
			sommaElementi += numeri[i];

		}
		System.out.println(sommaElementi);
	}

	public static void arrayCondizione() { // Dato un array di numeri [10, 15, 20, 25, 30], stampa solo i numeri
											// maggiori di 18.
		int[] array = { 10, 15, 20, 25, 30 };

		for (int i = 0; i < array.length; i++) {
			if (array[i] > 18) {
				System.out.println(array[i]);
			}
		}
	}

	public static void contaElementi() { // Dato un array di numeri [2, 9, 4, 7, 12], conta quanti numeri sono maggiori
											// di 5.

		int[] array = { 2, 9, 4, 7, 12 };

		int conta = 0;
		for (int i = 0; i < array.length; i++) {
			if (array[i] > 5) {
				conta++;

			}
		}
		System.out.println("Nell'array 'array' sono presenti " + conta + " numeri maggiori di 5!");

	}

	public static void serieInversa() { // Stampa i numeri da 20 a 1 in ordine decrescente.

		for (int i = 20; i > 0; i--) {
			System.out.println(i);

		}

	}

	public static void trovaIlMassimo() { // Dato un array di numeri interi [3, 8, 12, 5, 20, 7], stampa il numero più
											// grande.

		int[] array = { 3, 8, 12, 5, 20, 7 };
		int max = array[0];
		for (int i = 0; i < array.length; i++) {
			if (array[i] > max) {
				max = array[i];

			}
		}
		System.out.println(max);

	}

	public static void contaPari() { // Dato un array [4, 9, 2, 7, 6, 11, 14], conta quanti numeri pari ci sono e
										// stampali.
		int[] array = { 4, 9, 2, 7, 6, 11, 14 };

		int pari = 0;
		for (int i = 0; i < array.length; i++) {
			if (array[i] % 2 == 0) {
				pari++;

			}
		}
		System.out.println(pari);
	}

	public static void sommaCondizionata() { // Dato un array [5, 10, 15, 20, 25, 30], calcola e stampa la somma di
												// tutti i numeri maggiori di 15.

		int[] array = { 5, 10, 15, 20, 25, 30 };

		int somma = 0;
		for (int i = 0; i < array.length; i++) {
			if (array[i] > 15) {
				somma += array[i];
			}
		}
		System.out.println(somma);

	}

	public static void mediaElementi() { // Dato un array [2, 4, 6, 8, 10], calcola e stampa la media di tutti i valori.

		int[] arr = { 2, 4, 6, 8, 10 };

		int somma = 0;
		// double media = 0;
		for (int i = 0; i < arr.length; i++) {
			somma += arr[i];

		}
		System.out.println("La media è = " + somma / arr.length);

	}

	public static void nuovoArray() { // Dato un array [1, 2, 3, 4, 5], stampa gli elementi in ordine inverso, ma
										// senza modificare l’array originale.

		int[] array = { 1, 2, 3, 4, 5 };

		for (int i = array.length - 1; i >= 0; i--) {
			System.out.println(array[i]);
		}
	}

	// Dato un array [12, 5, 20, 3, 9], stampa sia il numero più piccolo sia il
	// numero più grande.
	public static void minEmax() {
		int[] arr = { 12, 5, 20, 3, 9 };
		int min = arr[0];
		int max = arr[0];
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > max) {
				max = arr[i];
			}
			if (arr[i] < min) {
				min = arr[i];
			}
			// System.out.println(max);
		}
		System.out.println("Il maggiore è " + max + " il minore è " + min);
	}

	public static void contaPariDispari() { // Dato un array [4, 7, 2, 9, 10, 15], stampa: Quanti numeri pari ci sono
											// Quanti numeri dispari ci sono

		int[] array = { 4, 7, 2, 9, 10, 15 };

		int pari = 0;
		int dispari = 0;

		for (int i = 0; i < array.length; i++) {
			if (array[i] % 2 == 0) {
				pari++;
			}
			if (array[i] % 2 != 0) {
				dispari++;

			}
		}
		System.out.println("I numeri pari sono " + pari);
		System.out.println("I numeri dispari sono " + dispari);

	}

	public static void multipli() { // Dato un array [3, 5, 6, 9, 12, 14], calcola e stampa la somma solo dei numeri
									// multipli di 3.

		int[] array = { 3, 5, 6, 9, 12, 14 };
		int somma = 0;
		for (int i = 0; i < array.length; i++) {
			int numero = array[i];
			if (numero % 3 == 0) {
				somma += numero;
			}

		}
		System.out.println(somma);
	}

	public static void arrayInverso() { // Dato un array [1, 2, 3, 4, 5, 6], stampa gli elementi in ordine inverso,
										// senza creare un nuovo array.

		int[] array = { 1, 2, 3, 4, 5, 6 };

		for (int i = array.length - 1; i >= 0; i--) {
			System.out.println(array[i]);
		}
	}

}
