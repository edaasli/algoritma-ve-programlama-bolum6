// Alıştırma-2: Klavyeden üç kenarı girilen üçgenin türünü (eşkenar, ikizkenar veya çeşitkenar) tespit eden program.
import java.util.Scanner;

public class Alistirma_2 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("1. kenar uzunlugunu giriniz: ");
		double a = input.nextDouble();

		System.out.print("2. kenar uzunlugunu giriniz: ");
		double b = input.nextDouble();

		System.out.print("3. kenar uzunlugunu giriniz: ");
		double c = input.nextDouble();

		if (a <= 0 || b <= 0 || c <= 0 || a + b <= c || a + c <= b || b + c <= a) {
			System.out.println("Girilen kenar uzunluklari bir ucgen olusturmaz.");
		} else if (a == b && b == c) {
			System.out.println("Eskenar ucgen.");
		} else if (a == b || a == c || b == c) {
			System.out.println("Ikizkenar ucgen.");
		} else {
			System.out.println("Cesitkenar ucgen.");
		}
	}
}
/*
1. kenar uzunlugunu giriniz: 6
2. kenar uzunlugunu giriniz: 8
3. kenar uzunlugunu giriniz: 12
Cesitkenar ucgen.
  */
