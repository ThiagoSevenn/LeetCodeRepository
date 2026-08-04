package exercises.exercise7;

// Exercise - Reverse Integer

public class Solution {
    // Overflow implementation with Integer.MAX_VALUE and Integer.MIN_VALUE
    // public int reverse(int x) {
    //     int reversed = 0;
    //     while (x != 0) {

    //         int digit = x % 10;
    //         x /= 10;

    //         // Overflow
    //         if (reversed > Integer.MAX_VALUE / 10 || (reversed == Integer.MAX_VALUE / 10 && digit > 7)) {
    //             return 0;
    //         }
    //         if (reversed < Integer.MIN_VALUE / 10 || (reversed == Integer.MIN_VALUE / 10 && digit < -8)) {
    //             return 0;
    //         }

    //         reversed = reversed * 10 + digit;
    //     }
    //     return reversed;
    // }

    // Solution with manipulation of strings
    public int reverse(int x) {
        try {
            int reversedNumber = 0;
            String number = Integer.toString(x);;
            if (x < 0) {
                number = number.substring(1,number.length());
                reversedNumber = Integer.parseInt("-" + reverseNumber(number));
            }else{
                reversedNumber = Integer.parseInt(reverseNumber(number));
            }
            return reversedNumber;
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public String reverseNumber(String number){
        String reversedNumber = "";
        for (int i = number.length() - 1; i >= 0; i--) {
            reversedNumber += number.charAt(i);
        }
        return reversedNumber;
    }
}
