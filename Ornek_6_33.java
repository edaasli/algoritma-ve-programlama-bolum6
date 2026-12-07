// Örnek-6.33: Klavyeden girilen yılın artık yıl olup olmadığını test eden program.
import java.util.Scanner;

public class Ornek_6_33 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("Lütfen 4000'den küçük pozitif bir yıl giriniz: ");
		int yil = input.nextInt();

		while (yil <= 0 || yil >= 4000) {
			System.out.print("Hatalı giriş! Lütfen 1 ile 3999 arasında bir yıl giriniz: ");
			yil = input.nextInt();
		}

		if ((yil % 4 == 0 && yil % 100 != 0) || (yil % 400 == 0)) {
			System.out.println(yil + " yılı artık yıldır.");
		} else {
			System.out.println(yil + " yılı artık yıl değildir.");
		}

		input.close();
	}
}
/* örnek çıktı
  Lütfen 4000'den küçük pozitif bir yıl giriniz: 2026
2026 yılı artık yıl değildir.
*/
