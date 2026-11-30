import java.util.Arrays;
import java.util.Scanner;

public class TekrarPratik {
    static boolean bulundu(int[]n, int value){
        for (int i : n){
            if (i==value){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Kaç Elemanlı Bir Dizi Oluşturacaksınız: ");
        int diziEleman = input.nextInt();
        int[] tekrar = new int[diziEleman];
        int[] tekrarEden = new int[diziEleman];
        int start=0;

        for (int i=0;i<diziEleman;i++){
            System.out.print(i+1 +". Eleman: ");
            tekrar[i]= input.nextInt();
        }

        for (int i=0;i<diziEleman;i++){
            for (int j=0;j<diziEleman;j++){
                if (i!=j&&tekrar[i]==tekrar[j]&&tekrarEden[i]%2==0){
                    if(!bulundu(tekrarEden, tekrar[i])) {
                        tekrarEden[start++] = tekrar[j];
                    }
                    break;
                }
            }
        }
        System.out.println(Arrays.toString(tekrarEden));
    }
}
