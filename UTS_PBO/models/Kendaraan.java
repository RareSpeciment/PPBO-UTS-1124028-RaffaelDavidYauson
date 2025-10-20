import Enums.BahanBakar;
import Enums.KargoAble;
import java.util.ArrayList;

public abstract class Kendaraan {
    static ArrayList<Kendaraan> ObjectList = new ArrayList<Kendaraan>();
    static ArrayList<String> detaiList = new ArrayList<String>();

    BahanBakar bahanBakar;
    int kapasitasOrang;
    String nama;
    int jumblahRoda;
    KargoAble kargoAble;


    public Kendaraan(BahanBakar bahanBakar, int kapasitasOrang, String nama, int jumblahRoda){
        this.bahanBakar = bahanBakar;
        this.kapasitasOrang = kapasitasOrang;
        this.nama = nama;
        this.jumblahRoda = jumblahRoda;
    }

    public BahanBakar getBahanBakar() {
        return bahanBakar;
    }

    public int getKapasitasOrang() {
        return kapasitasOrang;
    }

    public String getNama() {
        return nama;
    }

    public int getJumblahRoda() {
        return jumblahRoda;
    }

    public KargoAble getKargoAble() {
        return kargoAble;
    }

    abstract String getDetails();

    String getDetails(int kecepatan) {
        return nama + " bisa mencapai kecepatan : " + kecepatan + " KM";
    }

    public static void addObject(Kendaraan obj) {
        ObjectList.add(obj);
        detaiList.add(obj.getDetails());
    }

    public static void printAllObjects() {
        System.out.println("=== DAFTAR SEMUA OBJEK 3D ===");
        if (ObjectList.isEmpty()) {
            System.out.println("Belum ada objek yang dibuat.");
        } else {
            for (int i = 0; i < ObjectList.size(); i++) {
                System.out.println("Objek ke-" + (i+1) + ":");
                System.out.println("  Nama: " + ObjectList.get(i).getClass().getSimpleName());
                System.out.println("  Kendaraan: " + detaiList.get(i));
                System.out.println();
            }
        }
    }

    public static int getObjectCount() {
        return ObjectList.size();
    }

    public void printData() {
        System.out.print("(" + this.getClass().getSimpleName() + ")");
        System.out.println("Kendaraan : " + getDetails());
    }
}
