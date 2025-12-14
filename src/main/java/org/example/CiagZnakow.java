package org.example;

import java.util.Arrays;

public class CiagZnakow {
    private String ciag;

    public CiagZnakow(String ciag) {
        this.ciag = ciag;
    }
    public int zwrocPierwszaCyfre(){
        for (char c :
                this.ciag.toCharArray()) {
            if(48 <= (int) c && (int) c <= 57){
                return Integer.parseInt(String.valueOf(c));
            }
        }
        return -1;
    }
    public int zwrocOstatiaCyfre(){
        for (int i = this.ciag.length()-1; i>=0; i--) {
            if(48 <= this.ciag.charAt(i) && this.ciag.charAt(i) <= 57){
                return Integer.parseInt(String.valueOf(this.ciag.charAt(i)));
            }
        }
        return -1;
    }
    public int zwrocLiczbeDwucyfrowa(){
        if(this.zwrocPierwszaCyfre() != -1 && this.zwrocOstatiaCyfre() != -1){
            int dziesiatki = this.zwrocPierwszaCyfre()*10;
            return dziesiatki + this.zwrocOstatiaCyfre();
        }
        return -1;
    }
}
