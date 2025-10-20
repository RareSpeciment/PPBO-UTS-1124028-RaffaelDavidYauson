import java.util.Scanner;

import Controller.kendaraanController;

public class Menu {
    Scanner sc = new Scanner(System.in);
    public void menu(){
        System.out.println("Menu :");
        System.out.println("1. Add new kendaraan");
        System.out.println("2. Print all");
        System.out.println("0. Exit");
        int pilihan = sc.nextInt();

        switch (pilihan) {
            case 1:
                Object();
            break;

            case 2:
                printAll();
            break;

            case 0:
            break;
        
            default:
            break;
        }
    }

    public void Object(){
        System.out.println("Menu :");
        System.out.println("1. Mobil");
        System.out.println("2. Truk");
        System.out.println("3. Helicopter");
        System.out.println("4. Pesawat");
        System.out.println("0. Back");
        int pilihan = sc.nextInt();

        switch (pilihan) {
            case 1:
                kendaraanController.Mobil();
            break;

            case 2:
                kendaraanController.Truk();
            break;

            case 3:
                kendaraanController.Helicopter();
            break;

            case 4:
                kendaraanController.Pesawat();
            break;

            case 0:
                menu();
            break;
        
            default:
            break;
        }
    }

    public void printAll(){
        kendaraanController.printAll();
    }
}
s