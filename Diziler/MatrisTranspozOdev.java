public class MatrisTranspozOdev {
    public static void main(String[] args) {
        int[][] dizi = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
        };

        System.out.println("Dizi: ");
        for(int k=0;k<dizi.length;k++){
            for(int j=0;j<dizi[k].length;j++){
                System.out.print(dizi[k][j]+" ");
            }
            System.out.println();
        }

        int[][] diziTranspoz=new int[dizi[0].length][dizi.length];

        for(int k=0;k<dizi[0].length;k++){
            for(int j=0;j<dizi.length;j++){
                diziTranspoz[k][j]=dizi[j][k];
            }
        }
        System.out.println();


        System.out.println("DiziTranspoz: ");
        for(int k=0;k<dizi[0].length;k++){
            for(int j=0;j<dizi.length;j++){
                System.out.print(diziTranspoz[k][j]+" ");
            }
            System.out.println();
        }
    }
}
