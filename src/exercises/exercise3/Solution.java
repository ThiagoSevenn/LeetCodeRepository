package exercises.exercise3;

import java.util.ArrayDeque;
import java.util.Deque;

// Exercise - Longest Substring Without Repeating Characters

public class Solution {
    // Solutions

    // More time-consuming solution 
    // public int lengthOfLongestSubstring(String s) {
    //     StringBuilder sc;
    //     int lenght = 0;
    //     int maxLenlenght = 0;
    //     if(s.length() == 1) return 1;
    //     for (int i = 0; i < s.length(); i++) {
    //         sc = new StringBuilder("" + s.charAt(i));
    //         maxLenlenght = (maxLenlenght < lenght) ? lenght : maxLenlenght;
    //         lenght = 1;
    //         for (int j = i + 1; j < s.length(); j++) {
    //             if(sc.indexOf("" + s.charAt(j)) == -1){
    //                 sc.append(s.charAt(j));
    //                 lenght++;
    //             }
    //             else break;
    //         }
    //     }
    //     return maxLenlenght;
    // }

    // Simple one
    public int lengthOfLongestSubstring(String s) {
        Deque<Character> deque = new ArrayDeque<>();
        int length = 0;
        for (char caracter : s.toCharArray()) {
            if(deque.contains(caracter)){
                while (deque.pop() != caracter);
            }
            deque.addLast(caracter);
            length = Math.max(length, deque.size());
        }
        return length;
    }
}
