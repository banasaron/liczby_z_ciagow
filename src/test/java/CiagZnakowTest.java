import org.example.CiagZnakow;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CiagZnakowTest {
    @Test
    public void  zwrocPierwszaCyfreZLewej(){
        //given
        CiagZnakow ciagZnakow = new CiagZnakow("1abc2");
        //when
        int cyfraDziesiatek = ciagZnakow.zwrocPierwszaCyfre();
        //then
        Assertions.assertEquals(1, cyfraDziesiatek);
    }
    @Test
    public void  zwrocPierwszaCyfreZPrawej(){
        //given
        CiagZnakow ciagZnakow = new CiagZnakow("pqr3stu8vwx");
        //when
        int cyfraJednosci = ciagZnakow.zwrocOstatiaCyfre();
        //then
        Assertions.assertEquals(8, cyfraJednosci);
    }
    @Test
    public void  zwrocLiczbeDwucyfrowa(){
        //given
        CiagZnakow ciagZnakow = new CiagZnakow("a1b2c3d4e5f");
        //when
        int liczba = ciagZnakow.zwrocLiczbeDwucyfrowa();
        //then
        Assertions.assertEquals(15, liczba);
    }

}
