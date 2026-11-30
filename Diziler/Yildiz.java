import java.util.Arrays;

public class Yildiz {
    public static void main(String[] args) {
        String[][] bHarfi= new String[7][4];
        for(int j=0;j<bHarfi.length;j++){
            for(int k=0;k<bHarfi[j].length;k++){
                if (j==0||j==3||j==6){
                    bHarfi[j][k]=" * ";
                    System.out.print(bHarfi[j][k]);
                }
                else if (k==0||k==3){
                    bHarfi[j][k]=" * ";
                    System.out.print(bHarfi[j][k]);
                }
                else{
                    bHarfi[j][k]="   ";
                    System.out.print(bHarfi[j][k]);
                }
            }
            System.out.println();
        }
    }
}
