// Örnek-6.50: Bilgisayarın ürettiği 1-99 arası bir tamsayının tahmin edilme oyunu ("sayı bulma oyunu") programı.
import java.util.Scanner;

public class Ornek_6_50 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		int bs = (int) (Math.random() * 99) + 1;
		int sayac = 0;
		int tahmin = 0;

		System.out.println("1 ile 99 arasında bir sayı tuttum. Tahmin et!");

		while (tahmin != bs) {
			System.out.print("Tahmininiz: ");
			tahmin = input.nextInt();
			sayac = sayac + 1;

			if (tahmin > bs) {
				System.out.println("Daha küçük sayı giriniz.");
			} else if (tahmin < bs) {
				System.out.println("Daha büyük sayı giriniz.");
			}
		}

		System.out.println(sayac + ". tahminde buldunuz!");
	}
}
/*
1 ile 99 arasında bir sayı tuttum. Tahmin et!
Tahmininiz: 25
Daha büyük sayı giriniz.
Tahmininiz: 58
Daha büyük sayı giriniz.
Tahmininiz: 97
Daha küçük sayı giriniz.
Tahmininiz: 75
Daha küçük sayı giriniz.
Tahmininiz: 65
Daha büyük sayı giriniz.
Tahmininiz: 70
Daha küçük sayı giriniz.
Tahmininiz: 68
Daha küçük sayı giriniz.
Tahmininiz: 66
8. tahminde buldunuz!
*/
