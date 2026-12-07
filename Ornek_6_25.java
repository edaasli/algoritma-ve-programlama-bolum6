// Örnek-6.25: A != 0 olmak üzere klavyeden katsayıları girilen ikinci dereceden denklemin köklerini hesaplayan program.
import java.util.Scanner;
public class Ornek_6_25 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("A katsayısını giriniz: ");
		double a = input.nextDouble();
        while (a == 0) {
			System.out.print("A sıfır olamaz! Lütfen 0'dan farklı bir A değeri giriniz: ");
			a = input.nextDouble();
		}

		System.out.print("B katsayısını giriniz: ");
		double b = input.nextDouble();

		System.out.print("C katsayısını giriniz: ");
		double c = input.nextDouble();

		double delta = b * b - 4 * a * c;
		System.out.println("Diskriminant (Delta) = " + delta);

		if (delta > 0) {
			double x1 = (-b + Math.sqrt(delta)) / (2 * a);
			double x2 = (-b - Math.sqrt(delta)) / (2 * a);
			System.out.println("İki farklı gerçek kök vardır:");
			System.out.println("x1 = " + x1);
			System.out.println("x2 = " + x2);
		} else if (delta == 0) {
			double x = -b / (2 * a);
			System.out.println("Çakışık (tek) gerçek kök vardır:");
			System.out.println("x1 = x2 = " + x);
		} else {
			System.out.println("Gerçek kök yoktur (sanal kökler vardır).");
		}

		input.close();
	}
}
/* örnek çıktı
  A katsayısını giriniz: 1
B katsayısını giriniz: -5
C katsayısını giriniz: 6
Diskriminant (Delta) = 1.0
İki farklı gerçek kök vardır:
x1 = 3.0
x2 = 2.0
*/
