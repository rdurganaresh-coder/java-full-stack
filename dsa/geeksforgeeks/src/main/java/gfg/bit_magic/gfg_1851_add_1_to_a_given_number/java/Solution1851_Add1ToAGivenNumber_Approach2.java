package gfg.bit_magic.gfg_1851_add_1_to_a_given_number.java;

// Problem: Add 1 To A Given Number
// Source: https://www.geeksforgeeks.org/add-1-to-a-given-number/

import java.util.*;
// Java code to add 
// one to a given number 
import java.io.*;
/**
 * Write a program to add one to a given number. The use of operators like '+', '-', '*', '/', '++',
 * '--' ...etc are not allowed. Examples:
 * Input:  12
 * Output: 13
 *
 * Input:  6
 * Output: 7
 * Method: Adding 1 to a given number by importing add function and without using +,- etc.
 * Time Complexity: O(1)Auxiliary Space: O(1)
 * Method 1 To add 1 to a number x (say 0011000111), flip all the bits after the rightmost 0 bit (we
 * get 0011000000). Finally, flip the rightmost 0 bit also (we get 0011001000) to get the answer.
 * Time Complexity: O(log2n)Auxiliary Space: O(1)
 * Method 2 We know that the negative number is represented in 2's complement form on most of the
 * architectures. We have the following lemma hold for 2's complement representation of signed
 * numbers.Say, x is numerical value of a number, then~x = -(x+1) [ ~ is for bitwise complement ](x +
 * 1) is due to the addition of 1 in 2's complement conversionTo get (x + 1) apply negation once again.
 * So, the final expression becomes (-(~x)).
 * Time Complexity: O(1)Auxiliary Space: O(1)
 * Example :
 * Interpreting bits 1101 in 2's complement form yields numerical value as -(2^4 - 13) = -3. Applying
 * '-' on the result leaves 3. The same analogy holds for decrement. Note that this method works only
 * if the numbers are stored in 2's complement form.
 */
public class Solution1851_Add1ToAGivenNumber_Approach2 {

    static int addOne(int x)
    {
        int m = 1;
        
        // Flip all the set bits 
        // until we find a 0 
        while( (int)(x & m) >= 1)
        {
            x = x ^ m;
            m <<= 1;
        }
    
        // flip the rightmost 0 bit 
        x = x ^ m;
        return x;
    }
    
    /* Driver program to test above functions*/
    public static void main(String[] args)
    {
        System.out.println(addOne(13));
    }
}

// This code is contributed by prerna saini.
