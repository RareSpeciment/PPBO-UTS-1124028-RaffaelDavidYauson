import Enums.BahanBakar;
import Enums.KargoAble;

public abstract class Pesawat extends Kendaraan{
    Boolean statusPesawat;  
    public Pesawat(BahanBakar bahanBakar, int kapasitasOrang, String nama, int jumblahRoda, KargoAble kargoAble,Boolean statusPesawat){
        super(bahanBakar, kapasitasOrang, nama, jumblahRoda);
        this.statusPesawat = statusPesawat;
        this.kargoAble = kargoAble;
    }

    @Override
    String getDetails() {
        return "Bahan bakar : " + bahanBakar +  " Bisa menampung : " + kapasitasOrang + " Biasa dipanggil : " + nama + " Beroda : " + jumblahRoda + "Kargoable ? : " + kargoAble + " Pesawat Tempur ? :" + statusPesawat;
    }

    //Overloading
    String getDetails(int kecepatan) {
        return nama + " bisa mencapai kecepatan : " + kecepatan + " KM";
    }
    
    @Override
    public void printData() {
        super.printData();
        System.out.println(getDetails(120));
    }
}   
