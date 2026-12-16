package gfg.strings.gfg_2398_combinations_strings_can_used_dial_given_phone_number.java;

// Problem: Combinations Strings Can Used Dial Given Phone Number
// Source: https://www.geeksforgeeks.org/combinations-strings-can-used-dial-given-phone-number/

import java.util.*;
// Java program to print all possible key strings
// that can be used to dial a phone number.
import java.util.HashMap;

/**
 * Given a number, print all possible combinations of strings that can be used to dial the given number
 * in a phone with following specifications. In the given phone, we can dial, 2 using A or B or C, 3
 * using D or E or F, ................... 8 using T or U or V, 9 using W or X or Y or Z, 1 using only 1
 * 0 using 0. For example if 23, is the given phone number, the program should print AD, AE, AF, BD,
 * BE, BF, CD, CE, CF
 * The idea is to store digit to characters mapping in hash map. The map stores all characters that can
 * be used dial a digit. We place every possible character for current digit and recur for remaining
 * digits.
 * Algorithm:
 * Create a hash map with keys as digits from 0 to 9 and values as the set of characters associated
 * with each digit.
 * Define a recursive function printStrings that takes four arguments:a. phNo - the input phone
 * numberb. i - the index of the current digit being processedc. hm - the hash map of digit to
 * character setsd. str - the string of characters generated so far
 * Inside the printStrings function:a. Check if i has reached the end of the phone number. If yes,
 * print the generated string and return.b. Get the set of characters associated with the current digit
 * from the hash map.c. Iterate over each character in the set and:       i. Append the character to
 * the string str.       ii. Recursively call the printStrings function for the next digit.      iii.
 * Remove the last character from the string str.
 * Define a function printStringForNumber that takes one argument:a. phNo - the input phone number
 * Inside the printStringForNumber function, call the printStrings function with the arguments phNo, 0,
 * hm, and an empty string.
 * Below is Java implementation of this idea.
 * Implementation:
 * Time Complexity : O(2^n),  here n is length of string
 * Auxiliary Space : O(n)
 */
public class Solution2398_CombinationsStringsCanUsedDialGivenPhoneNumber_Approach1
{
    // A Recursive function to print all combinations
    // that can be used to dial a given number.
    // phNo ==> Given Phone Number
    // i ==> Current digit of phNo to be processed
    // hm ==> Stores characters that can be used to
    //         to dial a digit.
    // str ==> Current output string
    static void printStrings(String phNo, int i,
                    HashMap<Character, String> hm,
                    StringBuilder str)
    {
        // If all digits are processed, print output
        // string
        if (i == phNo.length())
        {
            System.out.print(str + " ");
            return;
        }

        // Get current digit of phNo, and recur for all
        // characters that can be used to dial it.
        String s = hm.get(phNo.charAt(i));
        for (int j = 0; j < s.length(); j++)
        {
            str.append(s.charAt(j));
            printStrings(phNo, i+1, hm, str);
            str.deleteCharAt(str.length()-1);
        }
    }

    // Prints all possible combinations of strings that
    // can be used to dial c[].
    static void printStringForNumber(String phNo)
    {
        // Create a HashMap
        HashMap<Character, String> hm =
                    new HashMap<Character, String>();

        // For every digit, store characters that can
        // be used to dial it.
        hm.put('2', "ABC");
        hm.put('3', "DEF");
        hm.put('4', "GHI");
        hm.put('5', "JKL");
        hm.put('6', "MNO");
        hm.put('7', "PQRS");
        hm.put('8', "TUV");
        hm.put('9', "WXYZ");
        hm.put('1', "1");
        hm.put('0', "0");

        // Create a string to store a particular output
        // string
        StringBuilder str = new StringBuilder();

        // Call recursive function
        printStrings(phNo, 0, hm, str);
    }

    // Driver code to test above methods
    public static void main(String args[])
    {
        // Prints
        printStringForNumber("23");
    }
}
