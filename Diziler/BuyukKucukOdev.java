import java.util.Arrays;
import java.util.Scanner;

public class BuyukKucukOdev {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Kaç Elemanlı Bir Dizi Oluşturmak İstersiniz: ");
        int diziEleman = sc.nextInt();
        int[] buyukKucuk = new int[diziEleman];

        for(int i=0;i<buyukKucuk.length;i++){
            System.out.print(i+1 + ". Eleman: ");
            buyukKucuk[i] = sc.nextInt();
        }

        for(int i=0;i<buyukKucuk.length;i++){
            for(int j=0;j<buyukKucuk.length;j++){
                if(i!=j){
                    if(buyukKucuk[i]<buyukKucuk[j]){
                        int temp= buyukKucuk[j];
                        buyukKucuk[j] = buyukKucuk[i];
                        buyukKucuk[i] = temp;
                    }
                }
            }
        }
        System.out.println(Arrays.toString(buyukKucuk));
    }
}
