package exercises.exercise6;

// Exercise - Zigzag Conversion

public class Solution {
    
    // Incorrect solution due to a "Time Limit Exceeded" response.
    // public String convert(String s, int numRows) {
    //     char[][] matrix = new char[numRows][calculateColumns(s, numRows)];
    //     int op = 1;
    //     int column = 0;
    //     int row = 0;
    //     for (int stringIdx = 0; stringIdx < s.length();) {
    //         for (; ((row < numRows) && (row >= 0) && stringIdx != s.length()); row += op) {
    //             if ((row == numRows - 1) || ((row == 0) && (column != 0))) {
    //                 op *= -1;
    //             }
    //             if (((op == -1) && (row != numRows - 1)) || ((row == 0) && (column != 0))) column++;
    //             matrix[row][column] = s.charAt(stringIdx);
    //             stringIdx++;
    //         }
    //     }
    //     StringBuilder sb = new StringBuilder("");
    //     for (int i = 0; i < matrix.length; i++) {
    //         for (int j = 0; j < matrix[i].length; j++) {
    //             if (matrix[i][j] != '\u0000') {
    //                 sb.append(matrix[i][j]);
    //             }
    //         }
    //     }
    //     return sb.toString();
    // }
    // private int calculateColumns(String s, int numRows){
    //     int idx = 0, columns = 0;
    //     int op = 1;
    //     for (int i = 0; i < s.length(); i++) {
    //         if ((idx == numRows - 1) || ((idx == 0) && (columns != 0))) {
    //             op *= -1;
    //         }
    //         if ((idx == 0) || ((op == -1) && (idx != numRows - 1))) {
    //             columns++;
    //         }
    //         idx += op;
    //     }
    //     return columns;
    // }

    // Correct solution
    public String convert(String s, int numRows) {
        if (numRows == 1 || numRows >= s.length()) {
            return s;
        }

        StringBuilder[] rows = new StringBuilder[numRows];
        for (int i = 0; i < numRows; i++) {
            rows[i] = new StringBuilder();
        }

        int curRow = 0;
        boolean goingDown = true;
        for (char c : s.toCharArray()) {
            rows[curRow].append(c);
            if (curRow == 0) {
                goingDown = true;
            } else if (curRow == numRows - 1) {
                goingDown = false;
            }
            curRow += goingDown ? 1 : -1;
        }

        StringBuilder result = new StringBuilder();
        for (StringBuilder row : rows) {
            result.append(row);
        }

        return result.toString();
        }
}
