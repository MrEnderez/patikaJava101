import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Nasıl Bir Oyun Kuralım\nSatır: ");
        int satir=input.nextInt();
        System.out.print("Sütun: ");
        int sutun=input.nextInt();
        OyunOlustur oyun = new OyunOlustur(satir,sutun);
        oyun.oyunKur();
        oyun.ilerleme();
    }
}