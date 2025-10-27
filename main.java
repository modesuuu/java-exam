import java.util.InputMismatchException;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double angka1 = 0;
        double angka2 = 0;
        double hasil = 0;
        int operasi = 0;
        boolean inputValid = false;

        System.out.println("===== SELAMAT DATANG =====");
        System.out.println("Pilihan Menu :\n1.Penjumlahan\n2.Pengurangan\n3.Perkalian\n4.Pembagian\n5.Modulus");

        inputValid = false;
        while(!inputValid){
            try{
                System.out.print("\nSilakan pilih no menu: ");
                operasi = input.nextInt();
                if(operasi >= 1 && operasi <= 5){
                    inputValid = true;
                }else{
                    System.out.println("\n\u001B[31m*error* SIlakan pilih angka Yang tertera\u001B[0m");
                }
            }catch(InputMismatchException e){
                System.out.println("\n\u001B[31m*error* Tidak valid, Silakan masukan kembali angka\u001B[0m");
                input.next();
            }
        }

        inputValid = false;
        while(!inputValid){
            try{
                System.out.print("Masukan angka1: ");
                angka1 = input.nextDouble();
                System.out.print("Masukan angka2: ");
                angka2 = input.nextDouble();
                inputValid = true;
            }catch(InputMismatchException e){
                System.out.println("\n\u001B[31m*error* Tidak valid, Silakan masukan kembali angka\u001B[0m");
                input.next();
            }
        }

        // operasi
        switch(operasi){
            case 1->{
                hasil = angka1 + angka2;
                System.out.println("\nHasil dari "+angka1+" + "+angka2+" = "+hasil);
            }
            case 2->{
                hasil = angka1 - angka2;
                System.out.println("\nHasil dari "+angka1+" - "+angka2+" = "+hasil);
            }
            case 3->{
                hasil = angka1 * angka2;
                System.out.println("\nHasil dari "+angka1+" X "+angka2+" = "+hasil);
            }
            case 4->{
                if(angka2 != 0){
                    hasil = angka1 / angka2;
                    System.out.println("\nHasil dari "+angka1+" / "+angka2+" = "+hasil);
                }else{
                    System.out.println("\nu001B[31mPembagian dengan 0 tidak valid\u001B[0m");
                }
            }
            case 5->{
                if(angka2 != 0){
                    hasil = angka1 % angka2;
                    System.out.println("\nHasil dari "+angka1+" % "+angka2+" = "+hasil);
                }else{
                    System.out.println("\nu001B[31mPembagian dengan 0 tidak valid\u001B[0m");
                }
            }default->System.out.println("Operasi tidaj valid");
        }
        input.close();
    }
}
