import java.util.Random;
import java.util.Scanner;

public class OyunOlustur {
    Random rand = new Random();
    static Scanner input = new Scanner(System.in);
    int cevreMayinAdet;
    int kGirisiSatir=0;
    int kGirisiSutun=0;
    int satir;
    int sutun;
    String[][] mayinTarlasi;
    int mayinAdet;
    int mayinSatir;
    int mayinSutun;
    boolean[][] mayinKonumlar;

    OyunOlustur(int satir, int sutun){
        this.satir = satir;
        this.sutun = sutun;
        mayinTarlasi = new String[satir][sutun];
        mayinAdet = (satir*sutun)/4;
        this.cevreMayinAdet = 0;
    }

    void oyunKur(){
        mayinKonumlar = new boolean[this.satir][this.sutun];

        for(int i=0;i<this.satir;i++){
            for(int j=0;j<this.sutun;j++){
                mayinTarlasi[i][j] = "-";
            }
        }

        int a = 0;

        while (a < this.mayinAdet) {
            mayinSatir = rand.nextInt(this.satir);
            mayinSutun = rand.nextInt(this.sutun);
            if (!mayinKonumlar[mayinSatir][mayinSutun]) {
                mayinKonumlar[mayinSatir][mayinSutun] = true;
                a++;
            }
        }
        for(int i=0;i<this.satir;i++){
            for(int j=0;j<this.sutun;j++){
                System.out.print(mayinTarlasi[i][j]+" ");
            }
            System.out.println();
        }
    }

    void ilerleme(){
        boolean bastiMi = false;
        while (!bastiMi) {

                System.out.print("Satır: ");
                kGirisiSatir = input.nextInt();
                System.out.print("Sutun: ");
                kGirisiSutun = input.nextInt();

            if (mayinKonumlar[kGirisiSatir-1][kGirisiSutun-1]) {
                System.out.println("Mayına Bastınız Oyunu Kaybettiniz");
                for(int i=0;i<this.satir;i++){
                    for(int j=0;j<this.sutun;j++){
                        if(mayinKonumlar[i][j]) {
                        mayinTarlasi[i][j] = "*";
                        }
                        System.out.print(mayinTarlasi[i][j]+" ");
                    }
                    System.out.println();
                }
                bastiMi = true;
                break;
            }

            else {
                cevreKontrol();
                for(int i=0;i<this.satir;i++){
                    for(int j=0;j<this.sutun;j++){
                        mayinTarlasi[kGirisiSatir-1][kGirisiSutun-1] = String.valueOf(this.cevreMayinAdet) ;
                        System.out.print(mayinTarlasi[i][j]+" ");
                    }
                    System.out.println();
                }
            }
        }
    }

    void cevreKontrol(){
        cevreMayinAdet = 0;

        if (kGirisiSatir - 2 >= 0 &&
                mayinKonumlar[kGirisiSatir - 2][kGirisiSutun - 1]) {
            this.cevreMayinAdet++;
        }

        if (kGirisiSatir < this.satir &&
                mayinKonumlar[kGirisiSatir][kGirisiSutun - 1]) {
            this.cevreMayinAdet++;        }

        if (kGirisiSutun - 2 >= 0 &&
                mayinKonumlar[kGirisiSatir - 1][kGirisiSutun - 2]) {
            this.cevreMayinAdet++;
        }

        if (kGirisiSutun < this.sutun &&
                mayinKonumlar[kGirisiSatir - 1][kGirisiSutun]) {
            this.cevreMayinAdet++;
        }

        if (kGirisiSatir - 2 >= 0 && kGirisiSutun - 2 >= 0 &&
                mayinKonumlar[kGirisiSatir - 2][kGirisiSutun - 2]) {
            this.cevreMayinAdet++;
        }

        if (kGirisiSatir - 2 >= 0 && kGirisiSutun < this.sutun &&
                mayinKonumlar[kGirisiSatir - 2][kGirisiSutun]) {
            this.cevreMayinAdet++;
        }

        if (kGirisiSatir < this.satir && kGirisiSutun - 2 >= 0 &&
                mayinKonumlar[kGirisiSatir][kGirisiSutun - 2]) {
            this.cevreMayinAdet++;
        }

        if (kGirisiSatir < this.satir && kGirisiSutun < this.sutun &&
                mayinKonumlar[kGirisiSatir][kGirisiSutun]) {
            this.cevreMayinAdet++;
        }
    }
}