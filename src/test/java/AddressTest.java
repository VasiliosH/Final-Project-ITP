import org.example.Address;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AddressTest {
    @Test
    void testIsPostalCodeValid_LowerCase() {
        String input = "a1b2c3";
        Boolean expected = true;
        Boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_UpperCase() {
        String input = "A1B2C3";
        Boolean expected = true;
        Boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_Symbols() {
        String input = "!@#$%^";
        Boolean expected = false;
        Boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_Short() {
        String input = "a1b2";
        Boolean expected = false;
        Boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_Long() {
        String input = "a1b2c3d4";
        Boolean expected = false;
        Boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_Null() {
        String input = null;
        Boolean expected = false;
        Boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_Empty() {
        String input = "";
        Boolean expected = false;
        Boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }
}
