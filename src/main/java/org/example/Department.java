package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import util.Util;

@ToString
@EqualsAndHashCode
@Getter
/**
 * Class of Department
 * @author Vasilios Haralabopoulos
 */
public class Department {
    private String departmentId;
    @Setter private String departmentName;

    private static int nextId = 1;

    public Department(String departmentName) {
        this.departmentId = String.format("D%02d", nextId++);
        this.departmentName = Util.toTitleCase(departmentName);
    }

    /**
     * Determines whether a given department name is valid or not
     * @param departmentName the inserted department name
     * @return whether the name is valid or not
     */
    public static boolean isDepartmentNameValid(String departmentName) {
        if (departmentName == null || departmentName.isEmpty()) {
            return false;
        }

        for (int i = 0; i < departmentName.length(); i++) {
            if (!Character.isLetter(departmentName.charAt(i))) {
                if (departmentName.charAt(i) != ' ') {
                    return false;
                }
            }
        }
        return true;
    }
}
