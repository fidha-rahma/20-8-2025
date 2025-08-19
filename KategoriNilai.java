
import java.util.Scanner;

public class KategoriNilai {}
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
            System.out.println("Masukkan Nilai Anda : ");
        int nilai = input.nextInt();

        if(nilai >= 0 && nilai <= 50){
            System.out.println("nilai anda D");
        }else if(nilai >= 51 && nilai <= 69){
            System.out.println("nilai anda C");
        }else if(nilai >= 70 && nilai <= 80){
            System.out.println("nilai anda B");
        }else if(nilai >= 81 && nilai <= 94){
            System.out.println("nilai anda A");
        }else if(nilai >= 95 && nilai <= 100){
            System.out.println("nilai anda A+");



        
    }
    
}
