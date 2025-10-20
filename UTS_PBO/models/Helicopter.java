import Enums.BahanBakar;

public abstract class Helicopter extends Kendaraan{
    int jumblahBaling;

    public Helicopter(BahanBakar bahanBakar, int kapasitasOrang, String nama, int jumblahRoda, int jumblahBaling){
        super(bahanBakar, kapasitasOrang, nama, jumblahRoda);
        this.jumblahBaling = jumblahBaling;
    }

    @Override
    String getDetails() {
        return "Bahan bakar : " + bahanBakar +  " Bisa menampung : " + kapasitasOrang + " Biasa dipanggil : " + nama + " Beroda : " + jumblahRoda + " Jumblah Baling : " + jumblahBaling;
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
