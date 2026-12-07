//Ornek-6.22. Klavyeden eleman sayısı girilen bir kümenin belirtilen kombinasyonlarının sayısını hesaplayan program.
import java.util.Scanner;

public class Ornek_6_22 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("Kümenin eleman sayısını giriniz: ");
		int n = input.nextInt();

		System.out.print("Seçilecek eleman sayısını giriniz: ");
		int r = input.nextInt();

		while (n < 0 || r < 0 || r > n) {
			System.out.println("Hatalı giriş! n ve r negatif olamaz, ayrıca r değeri n'den büyük olamaz.");
			System.out.print("n değerini tekrar giriniz: ");
			n = input.nextInt();
			System.out.print("r değerini tekrar giriniz: ");
			r = input.nextInt();
		}

		int f1 = 1;
		for (int i = 1; i <= n; i++) {
			f1 = f1 * i;
		}

		int f2 = 1;
		for (int i = 1; i <= r; i++) {
			f2 = f2 * i;
		}

		int f3 = 1;
		for (int i = 1; i <= (n - r); i++) {
			f3 = f3 * i;
		}

		int kombinasyon = f1 / (f2 * f3);
		System.out.println("C(" + n + ", " + r + ") = " + kombinasyon);

		input.close();
	}
}
/* örnek çıktı
Kümenin eleman sayısını giriniz: 9
Seçilecek eleman sayısını giriniz: 7
C(9, 7) = 36
*/
