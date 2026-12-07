// Örnek-6.40: Klavyeden girilen b tamsayısına göre a^3 - a^2 = b şartını sağlayan 0 < a < 100 tamsayısını bulan program.
import java.util.Scanner;

public class Ornek_6_40 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("b tamsayısını giriniz: ");
		int b = input.nextInt();

		int bulundu = 0;

		for (int a = 1; a < 100; a++) {
			if (a * a * a - a * a == b) {
				System.out.println("Şartı sağlayan a tamsayısı = " + a);
				bulundu = 1;
			}
		}

		if (bulundu == 0) {
			System.out.println("0 ile 100 arasında bu şartı sağlayan bir a tamsayısı yoktur.");
		}
	}
}
/* örnek çıktı
b tamsayısını giriniz: 4
Şartı sağlayan a tamsayısı = 2
*/
