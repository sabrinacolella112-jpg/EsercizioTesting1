import static org.junit.Assert.*;
import org.junit.Test;


 public class MainTest {
    @Test
   public void calcoloSomma() {
        int risultato = Main.calcoloSomma(2,5);
        assertEquals(7, risultato);
    }
}