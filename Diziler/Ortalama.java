import java.util.Scanner;

public class Ortalama {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Kaç Sayının Harmonik Ortalamasını Alacaksınız: ");
        int ortSayi = input.nextInt();

        double sum=0;
        double[] harmonik = new double[ortSayi];

        for (int i=0; i<ortSayi; i++) {
            System.out.print(i+1 + ". Sayi: ");
            int sayi = input.nextInt();
            harmonik[i] = 1.0 / sayi;
            sum += harmonik[i];
        }
        double harmonikOrt=ortSayi/sum;
        System.out.println("Harmonik Ortalama: "+harmonikOrt);
    }
}
