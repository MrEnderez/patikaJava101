import java.util.Random;
import java.util.Scanner;

public class SayiBilmece {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();
        int sayi = rand.nextInt(99)+1;
        int deneme=5;
        int a = 0;
        System.out.println("Sayı Tahmin Etme Oyunu Başlıyor\nkalan Deneme Hakkı: "+deneme);
        do {
            if (deneme == 0) {
                System.out.println("**********************************************");
                System.out.println("Deneme Hakkınız Biti Kaybettiniz...\nTutulan Sayı: "+sayi);
                System.out.println("**********************************************");
                break;
            }
            System.out.print("Sayi Giriniz(1 İle 100 Arasında): ");
            int girilenSayi = input.nextInt();
            if (girilenSayi == sayi) {
                System.out.println("Sayıyı Bildiniz...");
                break;
            }
            else if (girilenSayi>=100||girilenSayi<=0){
                if(a == 0) {
                    System.out.println("Belirtilen Aralık Dışında Sayı Girdiniz Tekrarlanması Durumunda Deneme Hakkınızdan Düşecektir");
                    a++;
                }
                else {
                    deneme--;
                    if(deneme!=0) {
                        System.out.println("Kalan Deneme Hakkı: " + deneme);
                    }
                }
            }
            else if (girilenSayi < sayi) {
                deneme--;
                if(deneme!=0) {
                    System.out.println("Yukarı");
                    System.out.println("Kalan Deneme Hakkı: " + deneme);
                }
            }
            else if (girilenSayi > sayi) {
                deneme--;
                if(deneme!=0) {
                    System.out.println("Aşağı");
                    System.out.println("Kalan Deneme Hakkı: " + deneme);
                }
            }
        }
        while (deneme >= 0);
    }
}
