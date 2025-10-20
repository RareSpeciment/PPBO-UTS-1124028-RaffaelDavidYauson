package Enums;

public enum BahanBakar {
    BENSIN(0), DIESEL(1), AVTUR(2);
    private final int value;

    BahanBakar(int value){
        this.value = value;
    }

    public int getValue(){
        return value;
    }
}
