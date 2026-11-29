import java.util.Scanner;

public class MinMaxPratik {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Kaç Elemanlı Bir Dizi Oluşturmak İstersiniz: ");
        int diziSayi= scan.nextInt();
        int[] sayilar = new int[diziSayi];

        for (int i = 0; i < diziSayi; i++) {
            System.out.print(i+1 +". Sayi: ");
            int sayi = scan.nextInt();
            sayilar[i]=sayi;
        }


        System.out.println("Dizi: " +Arrays.toString(sayilar));
        System.out.print("Bir Sayı Giriniz: ");
        int sayi = scan.nextInt();

        int kucukSayi=0,buyukSayi=0;
        for (int i = 0; i < sayilar.length; i++) {
            if (sayilar[i]<sayi){
                kucukSayi++;
            }
            if (sayilar[i]>sayi){
                buyukSayi++;
            }
        }
        int[] kucuk = new int[kucukSayi];
        int[] buyuk = new int[buyukSayi];
        int s=0,a=0;

        for (int j = 0 ;j<sayilar.length; j++) {
            if (sayilar[j]<sayi){
                kucuk[s]=sayilar[j];
                s++;
            }
            if (sayilar[j]>sayi){
                buyuk[a]=sayilar[j];
                a++;
            }
        }

        int min = 0, max = 0;

        if (kucuk.length > 0) {
            min = kucuk[0];

            for (int i = 1; i < kucuk.length; i++) {
                if (kucuk[i] > min) {
                    min = kucuk[i];
                }
            }
        }

        if (buyuk.length > 0) {
            max = buyuk[0];

            for (int i = 1; i < buyuk.length; i++) {
                if (buyuk[i] < max) {
                    max = buyuk[i];
                }
            }
        }

        System.out.println("En Yakın Küçük: " + min);
        System.out.println("En Yakın Büyük: " + max);
    }
}