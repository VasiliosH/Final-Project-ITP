package util;

/**
 * Class of Util
 * @author Vasilios Haralabopoulos
 */
public class Util {
    /**
     * Turns a given string into title case, where everything is lowercase except for the first letter of every word
     * @param str The string to put into title case
     * @return The string in title case
     */
    public static String toTitleCase(String str) {
        if (str == null ) {
            return null;
        } else if (str.isEmpty()) {
            return "";
        }

        String result = "";

        for (String word : str.split(" ")) {
            result += word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase() + " ";
        }

        return result.trim();
    }
}
