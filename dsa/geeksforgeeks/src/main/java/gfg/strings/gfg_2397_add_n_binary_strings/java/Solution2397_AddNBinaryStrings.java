package gfg.strings.gfg_2397_add_n_binary_strings.java;

// Problem: Add N Binary Strings
// Source: https://www.geeksforgeeks.org/add-n-binary-strings/

import java.util.*;
// Java program to add n binary strings

/**
 * Given n binary strings, the task is to find their sum which is also a binary string.
 * Examples:
 * Input:  arr = ["1101", "111"]Output: "10100"Explanation:Input : arr = ["1", "10", "11"]Output :
 * "110"
 */
public class Solution2397_AddNBinaryStrings {
  	
    // Function to trim leading zeros from a binary string
    static String trimLeadingZeros(String s) {

        // Find the position of the first '1'
        int firstOne = s.indexOf('1');
        return (firstOne == -1) ? "0"
                                : s.substring(firstOne);
    }

    // Function to add two binary strings 
    static String addTwoBinary(String s1, String s2) {
      
        // Trim Leading Zeros
        s1 = trimLeadingZeros(s1);
        s2 = trimLeadingZeros(s2);
        
        int n = s1.length();
        int m = s2.length();

        // Swap the strings if s1 is of smaller length
        if (n < m) {
            return addTwoBinary(s2, s1);
        }

        int j = m - 1;
        int carry = 0;
        StringBuilder result = new StringBuilder();

        // Traverse both strings from the end
        for (int i = n - 1; i >= 0; i--) {

            // Current bit of s1
            int bit1 = s1.charAt(i) - '0';
            int sum = bit1 + carry;

            // If there are remaining bits in s2, add them
            // to the sum
            if (j >= 0) {

                // Current bit of s2
                int bit2 = s2.charAt(j) - '0';
                sum += bit2;
                j--;
            }

            // Calculate the result bit and update carry
            int bit = sum % 2;
            carry = sum / 2;

            // Update the current bit in result
            result.append((char)(bit + '0'));
        }

        // If there's any carry left, update the result
        if (carry > 0)
            result.append('1');

        return result.reverse().toString();
    }
  
    // function to add n binary strings
    static String addBinary(String arr[]) {
        String res = "0";
        for (int i = 0; i < arr.length; i++) {
            res = addTwoBinary(res, arr[i]);
        }
        return res;
    }

    public static void main(String[] args) {
        String arr[] = {"1", "10", "11"};
        System.out.println(addBinary(arr));
    }
}
