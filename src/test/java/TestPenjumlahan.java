import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TestPenjumlahan {

    Tambah angka = new Tambah();

    @Test
    public void testPenjumlahan1() {
        System.out.println("Dieksekusi Penjumlahan 1");
        Assertions.assertEquals(10, angka.angka(5,5));
    }

    @Test
    public void testPenjumlahan2() {
        System.out.println("Dieksekusi Penjumlahan 2");
        Assertions.assertEquals(9, angka.angka(5,4));
    }
}
