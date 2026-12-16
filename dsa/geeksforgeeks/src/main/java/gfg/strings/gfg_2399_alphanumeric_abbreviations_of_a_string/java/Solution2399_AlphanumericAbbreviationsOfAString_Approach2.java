package gfg.strings.gfg_2399_alphanumeric_abbreviations_of_a_string.java;

// Problem: Alphanumeric Abbreviations Of A String
// Source: https://www.geeksforgeeks.org/alphanumeric-abbreviations-of-a-string/

import java.io.*;
import java.util.*;

/**
 * Given a string of characters of length less than 10. We need to print all the alpha-numeric
 * abbreviation of the string. The alpha-numeric abbreviation is in the form of characters mixed with
 * the digits which is equal to the number of skipped characters of a selected substring.
 * So, whenever a substring of characters is skipped, you have to replace it with the digit denoting
 * the number of characters in the substring. There may be any number of skipped substrings of a
 * string. No two substrings should be adjacent to each other. Hence, no two digits are adjacent in the
 * result. For a clearer idea, see the example.
 * Examples:
 * Input: ANKS Output:ANKS (nothing is replaced)ANK1 (S is replaced) AN1S (K is replaced)AN2  (KS is
 * replaced)A1KS (N is replaced)A1K1 (N and S are replaced)A2S (NK is replaced)A3 (NKS is replaced)1NKS
 * (A is replaced)1NK1 (A and S are replaced)1N1S (A and N is replaced)1N2 (A and KS are replaced)2KS
 * (AN is replaced)2K1 (AN and S is replaced)3S (ANK is replaced)4 (ANKS is replaced)
 * Input: ABCOutput: ABCAB1 A1C A2 1BC 1B1 2C 3Note: 11C is not valid because no two digits should be
 * adjacent, 2C is the correct one because AB is a substring, not A and B individually
 * The idea is to start with an empty string. At every step, we have two choices.
 * Consider character as it is.
 * Add character to count. If there is no count, then use 1.
 * You can see how each character can either add up to the result as a character or as a digit. This
 * further gives rise to 2^n abbreviations at the end where n is the length of string.
 * Implementation:
 * Time Complexity: O(2^N), Where N is the length of the input string. Auxiliary Space: O(2^N)
 * Algorithm : 1. Let string of length n = 3 , str = "ABC" binary value between 0 to 7 will helps in
 * deciding which character to be used or which character will be replaced If for let say n = 6 ,
 * binary = 110 consider each binary bit position as index bit = 1 means it will be replaced and 0
 * means we are not changing that index character and 0 means it remain as it is
 * Implementation:
 * Time Complexity: O(2^N), Where N is the length of the input string. Auxiliary Space: O(N), for
 * storing strings in a temporary string.
 */
public class Solution2399_AlphanumericAbbreviationsOfAString_Approach2 {

    private static void printans(String str)
    {
        String ans = "";
        int counter = 0;
        for (char ch : str.toCharArray()) {
            if (ch == '-') {
                counter++;
            }
            else {
                if (counter > 0)
                    ans = ans + counter;
                counter = 0;
                ans = ans + ch;
            }
        }
        if (counter > 0)
            ans = ans + counter;
        System.out.println(ans);
    }

    public static void main(String[] args)
    {

        String str = "ANKS";

        int n = str.length();
        int limit = 1 << n;
        for (int i = 0; i < limit; i++) {
            int counter = i, idx = 0;
            String abb = "";
            for (int b = 0; b < n; b++) {
                int bit = counter % 2;
                counter /= 2;
                if (bit == 1) {
                    abb = abb + "-";
                }
                else {
                    abb = abb + str.charAt(idx);
                }
                idx++;
            }
            printans(abb);
        }
    }
}
