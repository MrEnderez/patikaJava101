import java.util.Arrays;
import java.util.Scanner;

public class SinyalOdev {
    public  static void main(String[] args) {
        System.out.print("Kaç Elemanlı Bir Dizi Oluşturmak İstersiniz: ");
        Scanner input = new Scanner(System.in);
        int diziEleman = input.nextInt();
        int[] sinyal =  new int[diziEleman];

        for(int i=0;i<diziEleman;i++){
            System.out.print(i+1 + ". Eleman: ");
            sinyal[i]=input.nextInt();
        }

        System.out.println(Arrays.toString(sinyal));
        int[] dizi  = new int[diziEleman];
        for(int i=0;i<diziEleman;i++) {
            int sayi = 1;
            boolean start=false;
            for (int j = 0; j < diziEleman; j++) {
                if (i != j && sinyal[i] == sinyal[j]) {
                    sayi++;
                    dizi[i] = sinyal[i];
                    if(i!=j&&sinyal[i]==dizi[j]) {
                        start=true;
                    }
                }
            }
            if (sayi > 1&&start==true) {
                System.out.println(sinyal[i] + " Sayısı " + sayi + " Kere Tekrar Ediyor");
            }
        }
    }
}
