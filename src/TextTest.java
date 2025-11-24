
import org.junit.jupiter.api.Test;
import static org.junit.Assert.assertEquals;

public class TextTest{

@Test
    //Testa att raderna inte ger ett nollvärde
public void TestaRaderEjGerNoll() {
    TextStatistik statistik = new TextStatistik();
    assertEquals(0, statistik.getAntalRader());
    assertEquals(0, statistik.getAntalTecken());
}

@Test
// testa att raderna ökar
public void TestRadOkar() {
    TextStatistik statistik = new TextStatistik();
    statistik.laggTillRad("Hej");
    assertEquals(1, statistik.getAntalRader());
    }

    @Test
//Test för att tecken räknas korrekt
public void TestaTeckenRaknas(){
    TextStatistik statistik = new TextStatistik();
    statistik.laggTillRad("Hej");
    statistik.laggTillRad("Solstråle");
    assertEquals(12, statistik.getAntalTecken());
}
}


