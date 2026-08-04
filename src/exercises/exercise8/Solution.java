package exercises.exercise8;

// Exercise - String to Integer (atoi)

public class Solution {
    public int myAtoi(String s) {
        boolean theLastIsDigit = true;
        String number = "";
        for (char c : s.toCharArray()) {
            if ((c == '-' || c == '+') && number.length() == 0) {
                number += c;
            }else if(!Character.isDigit(c) && number.length() > 0) {
                theLastIsDigit = false;
            }else if (Character.isDigit(c) && theLastIsDigit) {
                number += c;
            }else if (!Character.isDigit(c) && number.length() == 0 && c != ' ') {
                return 0;
            }
        }
        int value = 0;
        char[] array = number.toCharArray();
        int sign = 1;

        for (int i = 0; i < array.length; i++) {

            if (array[i] == '-') {
                sign = -1;
                continue;
            }

            if (Character.isDigit(array[i])) {
                int digit = Character.getNumericValue(array[i]);

                if (value > (Integer.MAX_VALUE - digit) / 10) {
                    return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                }

                value = value * 10 + digit;
            }
        }

        return value * sign;
    }
}
