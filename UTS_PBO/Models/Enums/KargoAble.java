package Enums;

public enum KargoAble {
    ABLE(0), UNABLE(1);
    private final int value;

    KargoAble(int value){
        this.value = value;
    }

    public int getValue(){
        return value;
    }
}
