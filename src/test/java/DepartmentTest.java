import org.example.Address;
import org.example.Department;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DepartmentTest {
    @Test
    void testIsDepartmentNameValid_LowerCase() {
        String input = "sciences";
        Boolean expected = true;
        Boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_UpperCase() {
        String input = "SCIENCES";
        Boolean expected = true;
        Boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_Null() {
        String input = null;
        Boolean expected = false;
        Boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_Empty() {
        String input = "";
        Boolean expected = false;
        Boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_Symbols() {
        String input = "!@#$%^";
        Boolean expected = false;
        Boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_Numbers() {
        String input = "123456";
        Boolean expected = false;
        Boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }
}
