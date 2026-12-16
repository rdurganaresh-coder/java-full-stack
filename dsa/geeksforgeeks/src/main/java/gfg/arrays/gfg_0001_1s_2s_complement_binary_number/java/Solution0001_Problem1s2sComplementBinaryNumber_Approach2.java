package gfg.arrays.gfg_0001_1s_2s_complement_binary_number.java;

// Problem: 1s 2s Complement Binary Number
// Source: https://www.geeksforgeeks.org/1s-2s-complement-binary-number/

import java.util.*;
/**
 * Given a binary number represented as a string, the task is to find its 1's complement and 2's
 * complement.
 * 1's complement is obtained by flipping every bit (0 -> 1 and 1 -> 0).
 * 2's complement is obtained by adding 1 to the 1's complement.
 * Examples:
 * Input:s = "0111"Output:["1000", "1001"]
 * Explanation:
 * 1's Complement = 1000
 * 2's Complement = 1001
 * Input:s = "1100"Output:["0011", "0100"]
 * Explanation:
 * 1's Complement = 0011
 * 2's Complement = 0100
 * Traverse the binary string and flip every bit:
 * Replace 0 with 1.
 * Replace 1 with 0.
 * Compute the 1's complement.
 * Starting from the least significant bit (LSB), add 1.
 * Propagate the carry until it becomes 0.
 * If no 0 is found while adding 1, insert 1 at the beginning of the result.
 * Algorithm
 * Traverse the binary string and flip every bit to obtain the 1's complement.
 * Copy the 1's complement.
 * Traverse from right to left to add 1.
 * If no 0 is found while adding, prepend 1.
 * Return both complements.
 * Output
 * Time Complexity: O(n), as each bit is traversed at most twice-once to compute the 1's complement and
 * once to add 1 for the 2's complement.
 * Auxiliary Space: O(n), as an additional string or character array is used to store the complements.
 */
public class Solution0001_Problem1s2sComplementBinaryNumber_Approach2   { 

      // Function to find 1's complement 
      static   string   onesComplement ( string   s )   { 

          // Traverse each bit and flip it 
          char []   result   =   s . ToCharArray (); 

          for   ( int   i   =   0 ;   i   <   s . Length ;   i ++ )   { 
              if   ( result [ i ]   ==   '0' ) 
                  result [ i ]   =   '1' ; 
              else 
                  result [ i ]   =   '0' ; 
          } 

          return   new   string ( result ); 
      } 

      // Function to find 2's complement 
      static   string   twosComplement ( string   s )   { 

          // Get 1's complement of the binary number 
          char []   result   =   onesComplement ( s ). ToCharArray (); 

          bool   carry   =   true ; 

          // Add 1 to the 1's complement 
          for   ( int   i   =   result . Length   -   1 ;   i   >=   0   &&   carry ;   i -- )   { 

              // If we find '0', change it to '1' 
              // and stop the addition 
              if   ( result [ i ]   ==   '0' )   { 
                  result [ i ]   =   '1' ; 
                  carry   =   false ; 
              } 

              // If we find '1', change it to '0' 
              // and continue the carry 
              else   { 
                  result [ i ]   =   '0' ; 
              } 
          } 

          // If carry still remains, 
          // add '1' at the beginning 
          if   ( carry )   { 
              return   "1"   +   new   string ( result ); 
          } 

          return   new   string ( result ); 
      } 

      // Function to compute both 1's and 2's complements 
      static   string []   findComplement ( string   s )   { 

          // Compute 1's complement 
          string   ones   =   onesComplement ( s ); 

          // Compute 2's complement 
          string   twos   =   twosComplement ( s ); 

          return   new   string []   {   ones ,   twos   }; 
      } 

      // Driver code 
      public   static   void   Main ()   { 

          string   s   =   "1001" ; 

          string []   result   =   findComplement ( s ); 

          Console . WriteLine ( result [ 0 ]   +   " "   +   result [ 1 ]); 
      } 
 }
