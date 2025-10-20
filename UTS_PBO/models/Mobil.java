import Enums.BahanBakar;

public abstract class Mobil extends Kendaraan{
    public Mobil(BahanBakar bahanBakar, int kapasitasOrang, String nama, int jumblahRoda){
        super(bahanBakar, kapasitasOrang, nama, jumblahRoda);
    }

    @Override
    String getDetails() {
        return "Bahan bakar : " + bahanBakar +  " Bisa menampung : " + kapasitasOrang + " Biasa dipanggil : " + nama + " Beroda : " + jumblahRoda;
    }

    //Overloading
    String getDetails(int kecepatan) {
        return nama + " bisa mencapai kecepatan : " + kecepatan + " KM";
    }

    @Override
    public void printData() {
        super.printData();
        System.out.println(getDetails(175));
    }
}
