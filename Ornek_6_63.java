// Örnek-6.63: Klavyeden girilen n tane pozitif tamsayıdan en büyük çift tamsayıyı bulan program.
import java.util.Scanner;

public class Ornek_6_63 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("Kac adet pozitif tamsayi gireceksiniz: ");
		int n = input.nextInt();

		while (n <= 0) {
			System.out.print("Hatali giris! Pozitif bir tamsayi giriniz: ");
			n = input.nextInt();
		}

		int enb = -1;

		for (int i = 1; i <= n; i++) {
			System.out.print(i + ". pozitif tamsayiyi giriniz: ");
			int a = input.nextInt();

			while (a <= 0) {
				System.out.print("Hatali giris! Pozitif bir tamsayi giriniz: ");
				a = input.nextInt();
			}

			if (a % 2 == 0 && a > enb) {
				enb = a;
			}
		}

		if (enb != -1) {
			System.out.println("En buyuk cift tamsayi: " + enb);
		} else {
			System.out.println("Girilen sayilar arasinda cift tamsayi bulunamadi.");
		}
	}
}
/* örnek çıktı
Kac adet pozitif tamsayi gireceksiniz: 3
1. pozitif tamsayiyi giriniz: 2
2. pozitif tamsayiyi giriniz: 5
3. pozitif tamsayiyi giriniz: 9
En buyuk cift tamsayi: 2
*/
