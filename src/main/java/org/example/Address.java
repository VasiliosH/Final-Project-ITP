package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@EqualsAndHashCode
@Getter
@Setter
/**
 * Class of Address
 * @author Vasilios Haralabopoulos
 */
public class Address {
    private int streetNo;
    private String street;
    private String city;
    private Province province;
    private String postalCode;

    public enum Province {
        AB, BC, MB, NB, NL, NS, ON, PE, QC, SK, NT, NU, YT
    }

    public Address(int streetNo, String street, String city, Province province, String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.streetNo = streetNo;
            this.street = street;
            this.city = city;
            this.province = province;
            this.postalCode = postalCode;
        } else {
            this.streetNo = -1;
            this.street = null;
            this.city = null;
            this.province = null;
            this.postalCode = null;
        }
    }

    /**
     * Determines whether the inserted postal code is valid or not
     * @param postalCode The inserted postal code
     * @return Whether the postal code is valid or not
     */
    public static boolean isPostalCodeValid(String postalCode) {
        if (postalCode == null || postalCode.length() != 6) {
            return false;
        }

        boolean result = true;

        for (int i = 0; i < 6; i++) {
            if (i % 2 == 0) {
                if (!Character.isLetter(postalCode.charAt(i))) {
                    result = false;
                }
            } else {
                if (!Character.isDigit(postalCode.charAt(i))) {
                    result = false;
                }
            }
        }
        return result;
    }
}
