package Controller;

import java.util.Scanner;
import models.Mobil;
import models.Truk;
import models.Pesawat;
import models.Helicopter;
import views.Menu;

public class kendaraanController {
    static Scanner sc = new Scanner(System.in);
    static Menu menu = new Menu();

    public static void Mobil(){
        System.out.println("Please Choose Fuel for this car : (0). Bensin | (1). Diesel | (2). Avtur");
        int bahanBakar = sc.nextInt();

        System.out.println("Please Insert Many People that can fit : ");
        int People = sc.nextInt();

        System.out.println("Please Insert The Name Of The Car : ");
        String Car_name = sc.nextLine();
        int ban = 4;

        models.Kendaraan A = new Mobil(bahanBakar, People, Car_name, ban) {};
        A.printData();
        models.Kendaraan.addObject(A);

        System.out.println("Kendaraan berhasil ditambahkan ke ArrayList!");
        System.out.println("Total Kendaraan sekarang: " + models.Kendaraan.getObjectCount());
        System.out.println();
        menu.menu();
    }

    public static void Truk(){
        int bahanBakar = 1;
        int People = 3;

        System.out.println("Please Insert The Name Of The Car : ");
        String Car_name = sc.nextLine();

        System.out.println("Berapa Ban yang ada di truk ? :");
        int ban = sc.nextInt();

        models.Kendaraan B = new Truk(bahanBakar, People, Car_name, ban) {};
        B.printData();
        models.Kendaraan.addObject(B);

        System.out.println("Kendaraan berhasil ditambahkan ke ArrayList!");
        System.out.println("Total Kendaraan sekarang: " + models.Kendaraan.getObjectCount());
        System.out.println();
        menu.menu();
    }

    public static void Helicopter(){
        int bahanBakar = 2;

        System.out.println("Please Insert Many People that can fit : ");
        int People = sc.nextInt();

        System.out.println("Please Insert The Name Of The Car : ");
        String Car_name = sc.nextLine();
        int ban = 4;

        System.out.println("Jumblah baling Baling : ");
        int Baling = sc.nextInt();

        models.Kendaraan C = new Helicopter(bahanBakar, People, Car_name, ban, Baling) {};
        C.printData();
        models.Kendaraan.addObject(C);

        System.out.println("Kendaraan berhasil ditambahkan ke ArrayList!");
        System.out.println("Total Kendaraan sekarang: " + models.Kendaraan.getObjectCount());
        System.out.println();
        menu.menu();
    }

    public static void Pesawat(){
        System.out.println("Please Choose Fuel for this car : (0). Bensin | (1). Diesel | (2). Avtur");
        int bahanBakar = 2;

        System.out.println("Please Insert Many People that can fit : ");
        int People = sc.nextInt();

        System.out.println("Please Insert The Name Of The Car : ");
        String Car_name = sc.nextLine();
        
        System.out.println("Pesawat Temput atau Tidak : (0). Pesawat Temput (1).bukan");
        String Tempur = sc.nextLine();

        int ban = 4;

        models.Kendaraan D = new Mobil(bahanBakar, People, Car_name, ban, Tempur) {};
        D.printData();
        modles.Kendaraan.addObject(D);

        System.out.println("Kendaraan berhasil ditambahkan ke ArrayList!");
        System.out.println("Total Kendaraan sekarang: " + models.Kendaraan.getObjectCount());
        System.out.println();
        menu.menu();
    }

    public static void printAll(){
        models.Kendaraan.printAllObjects();
        menu.menu();
    }
}