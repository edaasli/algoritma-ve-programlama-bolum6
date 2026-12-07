// Örnek-6.43: Klavyeden girilen hipotenüs uzunluğuna göre tüm kenarları tamsayı ve hipotenüsü belirtilen değerden küçük tüm dik üçgenleri bulan program.
import java.util.Scanner;

public class Ornek_6_43 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("Hipotenüs üst sınırını giriniz: ");
		int h = input.nextInt();

		while (h <= 0) {
			System.out.print("Hatalı giriş! Pozitif bir tamsayı giriniz: ");
			h = input.nextInt();
		}

		System.out.println("Hipotenüsü " + h + " değerinden küçük dik üçgenler: ");

		for (int a = 1; a < h; a++) {
			for (int b = a; b < h; b++) {
				double c = Math.sqrt(a * a + b * b);

				if (c < h && c == (int) c) {
					System.out.println(a + " - " + b + " - " + (int) c);
				}
			}
		}
	}
}
/* örnek çıktı
  Hipotenüs üst sınırını giriniz: 20
Hipotenüsü 20 değerinden küçük dik üçgenler: 
3 - 4 - 5
5 - 12 - 13
6 - 8 - 10
8 - 15 - 17
9 - 12 - 15
*/
