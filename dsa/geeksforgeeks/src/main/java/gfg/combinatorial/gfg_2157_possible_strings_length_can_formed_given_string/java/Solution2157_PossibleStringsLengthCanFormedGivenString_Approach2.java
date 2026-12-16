package gfg.combinatorial.gfg_2157_possible_strings_length_can_formed_given_string.java;

// Problem: Possible Strings Length Can Formed Given String
// Source: https://www.geeksforgeeks.org/possible-strings-length-can-formed-given-string/

import java.util.*;
import java.util.Arrays;

/**
 * Given a string of distinct characters, print all possible strings of any length that can be formed
 * from given string characters. Examples:
 * Input: abcOutput: a b c abc ab ac bc bac bca          cb ca ba cab cba acbInput: abcdOutput: a b ab
 * ba c ac ca bc cb abc acb bac         bca cab cba d ad da bd db abd adb bad          bda dab dba cd
 * dc acd adc cad cda dac          dca bcd bdc cbd cdb dbc dcb abcd abdc          acbd acdb adbc adcb
 * bacd badc bcad bcda          bdac bdca cabd cadb cbad cbda cdab cdba          dabc dacb dbac dbca
 * dcab dcba
 * Approach 1:
 * The generation of all strings include the following steps.
 * 1) Generate all subsequences of given string.
 * 2) For every subsequence 'subs', print all permutations of 'subs' Below is C++ implementation. It
 * uses next_permutation function in C++.
 * Time complexity: O(n * 2^n * n!)Auxiliary Space : O(2^n * n)
 * Approach 2 :
 * Generate all possible combinations of the given string using a bitmask.
 * For each combination, generate all possible permutations of the characters in that combination.
 * Print each permutation.
 * Below is the code for the above approach:
 * Time complexity : O(n * 2^n * n!)
 * Auxiliary Space : O(n)
 */
public class Solution2157_PossibleStringsLengthCanFormedGivenString_Approach2 {

    static void printAll(String str) {
        int n = str.length();
        // Total number of possible combinations
        int combos = (1 << n);

        // Generate all possible combinations
        for (int i = 1; i < combos; i++) {
            StringBuilder curr_combination = new StringBuilder();
            // Generate current combination using bitmask
            for (int j = 0; j < n; j++) {
                if ((i & (1 << j)) != 0)
                    curr_combination.append(str.charAt(j));
            }

            // Generate all possible permutations of the current combination
            char[] curr_combination_chars = curr_combination.toString().toCharArray();
            Arrays.sort(curr_combination_chars);
            do {
                System.out.print(new String(curr_combination_chars) + " ");
            } while (nextPermutation(curr_combination_chars));
        }
    }

    // Function to generate next permutation
    static boolean nextPermutation(char[] arr) {
        int i = arr.length - 2;
        while (i >= 0 && arr[i] >= arr[i + 1])
            i--;

        if (i < 0)
            return false;

        int j = arr.length - 1;
        while (arr[j] <= arr[i])
            j--;

        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

        Arrays.sort(arr, i + 1, arr.length);

        return true;
    }

    // Driver code
    public static void main(String[] args) {
        String str = "abc";
        printAll(str);
    }
}
