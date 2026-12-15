package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@EqualsAndHashCode
@Getter
@Setter
public class Address {
    private int streetNo;
    private String street;
    private String city;
    private Province province;
    private String postalCode;

    public enum Province {
        AB, BC, MB, NB, NL, NS, ON, PE, QC, SK, NT, NU, YT
    }

    public static boolean isPostalCodeValid(String postalCode) {
        boolean result = false;

        if (postalCode == null || postalCode.length() != 6) {
            result = false;
        }
        for (int i = 0; i < 6; i++)
            if (i % 2 == 0) {
                if (Character.isLetter(i)) {
                    result = true;
                }
            } else {
                if (Character.isDigit(i)) {
                    result = true;
                }
            }

        return result;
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
}
