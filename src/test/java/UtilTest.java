import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import util.Util;

public class UtilTest {
    @Test
    void testToTitleCase_AllLowerCase() {
        String input = "sciences";
        String expected = "Sciences";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_AllUpperCase() {
        String input = "SCIENCES";
        String expected = "Sciences";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_Spaces() {
        String input = "cOMPUTER sCIENCES";
        String expected = "Computer Sciences";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_Symbols() {
        String input = "!@#$%^";
        String expected = "!@#$%^";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_Null() {
        String input = null;
        String expected = null;
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_Empty() {
        String input = "";
        String expected = "";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }
}
