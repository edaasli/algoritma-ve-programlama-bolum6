// Örnek-6.37: Klavyeden girilen pozitif iki tamsayının bölünmesiyle elde edilen bölüm ve kalanı bölme ve mod alma operatörleri kullanmadan hesaplayan program.
import java.util.Scanner;

public class Ornek_6_37 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("Bölünen pozitif tamsayıyı giriniz: ");
		int x = input.nextInt();

		while (x <= 0) {
			System.out.print("Hatalı giriş! Bölünen sayı 0'dan büyük olmalıdır, tekrar giriniz: ");
			x = input.nextInt();
		}

		System.out.print("Bölen pozitif tamsayıyı giriniz: ");
		int y = input.nextInt();

		while (y <= 0) {
			System.out.print("Hatalı giriş! Bölen sayı 0'dan büyük olmalıdır, tekrar giriniz: ");
			y = input.nextInt();
		}

		int bolum = 0;
		int kalan = x;

		while (kalan >= y) {
			kalan = kalan - y;
			bolum++;
		}

		System.out.println("Bölüm = " + bolum);
		System.out.println("Kalan = " + kalan);

	}
}
/* örnek çıktı
Bölünen pozitif tamsayıyı giriniz: 58
Bölen pozitif tamsayıyı giriniz: 45
Bölüm = 1
Kalan = 13
*/
