package tema2_prueba;

import java.util.Scanner;

public class PiramideSumas {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String resp;

		do {
			int numero= leerEntero(sc, "Introduzca un número: ");// HCO20251031 - añadir ;

			while (numero < 0 || numero > 20) {// HCO20251031 - AND sustituido por OR
				numero = leerEntero(sc, "**Valor fuera de rango** Introduzca un número entre 0 y 20: ");
			}

			System.out.println("\nSu pirámide de sumas es la siguiente:\n" + piramide(numero));

			System.out.print("¿Quiere hacer otra pirámide? (s/n) ");
			resp = sc.next().trim().toUpperCase(); // HCO20251031 - Quitamos "String" porque ya la hemos declarado
													// arriba, en la linea 9

		} while (resp.equals("S"));// HCO20251031 - Añadimos un parentesis de cierre que falta

		borrarConsola();
		System.out.println("¡¡¡PROGRAMA FINALIZADO!!!");
	
		sc.close();
	}

	private static int leerEntero(Scanner sc, String mensaje) {
		System.out.print(mensaje);
		while (!sc.hasNextInt()) {
			System.out.print("**Valor no válido** Introduzca un número entero: ");
			sc.next();
		}
		return sc.nextInt();
	}
	public static void borrarConsola() {

		for (int i = 0; i < 23; i++) {
			System.out.println();
		}
	}

	
	public static String piramide(int num) {
		String res = "";
		int n = num;

		while (n >= 0) {// HCO20251031 -quitamos < y añadimos >=
			int cont = 1;
			int total = 0;
			res += n + " => 0 ";

			while (cont <= n) {// HCO20251031 -añado { y tambien }
				res += "+ " + cont + " ";
				total += cont;
				cont += 1;
			}
			if (n != 0) {
				res += "= " + total;
			}

			res += "\n";
			n -= 1;
		}

		return res;// HCO20251031 - Cambiamos "Resultado" por res que es nuestra variable real.
	}


}

