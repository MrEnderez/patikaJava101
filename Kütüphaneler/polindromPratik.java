import java.util.Scanner;

public class polindromPratik{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Kelime Giriniz: ");
        String kelime=input.nextLine();
        tersKelime(kelime);
    }
    static void tersKelime(String kelime){
        String ters="";
        for(int j = kelime.length(); j > 0; j--){
            ters += kelime.charAt(j-1)+"";
        }
        System.out.println("Kelime: "+kelime+"\nKelimenin Tersi: "+ters);
        if(kelime.equals(ters)){
            System.out.println("Kelime Polindromdur");
        }
        else{
            System.out.println("Kelime Polindrom Değildir");
        }
    }
}