package gfg.combinatorial.gfg_2157_possible_strings_length_can_formed_given_string.java;

// Problem: Possible Strings Length Can Formed Given String
// Source: https://www.geeksforgeeks.org/possible-strings-length-can-formed-given-string/

import java.util.*;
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
public class Solution2157_PossibleStringsLengthCanFormedGivenString_Approach3   { 
      static   void   printAll ( string   str ) 
      { 
          /* Number of subsequences is (2**n -1)*/ 
          int   n   =   str . Length ; 
          int   opsize   =   ( int ) Math . Pow ( 2 ,   n ); 

          /* Generate all subsequences of a given string. 
            using counter 000..1 to 111..1*/ 
          for   ( int   counter   =   1 ;   counter   <   opsize ;   counter ++ )   { 
              var   subs   =   new   StringBuilder (); 
              for   ( int   j   =   0 ;   j   <   n ;   j ++ )   { 
                  /* Check if jth bit in the counter is set 
                     If set then print jth element from arr[] 
                  */ 
                  if   (( counter   &   ( 1   <<   j ))   !=   0 ) 
                      subs . Append ( str [ j ]); 
              } 

              /* Print all permutations of current subsequence 
              */ 
              char []   chars   =   subs . ToString (). ToCharArray (); 
              Array . Sort ( chars ); 
              do   { 
                  Console . Write ( new   string ( chars )   +   " " ); 
              }   while   ( nextPermutation ( chars )); 
          } 
      } 
      // next permutation function 
      static   bool   nextPermutation ( char []   arr ) 
      { 
          int   i   =   arr . Length   -   2 ; 
          while   ( i   >=   0   &&   arr [ i ]   >=   arr [ i   +   1 ]) 
              i -- ; 
          if   ( i   <   0 ) 
              return   false ; 
          int   j   =   arr . Length   -   1 ; 
          while   ( arr [ j ]   <=   arr [ i ]) 
              j -- ; 
          // Swap function 
          swap ( arr ,   i ,   j ); 
          // Reversing 
          reverse ( arr ,   i   +   1 ,   arr . Length   -   1 ); 
          return   true ; 
      } 
      // Swap function 
      static   void   swap ( char []   arr ,   int   i ,   int   j ) 
      { 
          char   temp   =   arr [ i ]; 
          arr [ i ]   =   arr [ j ]; 
          arr [ j ]   =   temp ; 
      } 
      // Reverse function 
      static   void   reverse ( char []   arr ,   int   i ,   int   j ) 
      { 
          while   ( i   <   j ) 
              swap ( arr ,   i ++ ,   j -- ); 
      } 

      // Driver program 
      public   static   void   Main ( string []   args ) 
      { 
          string   str   =   "abc" ; 
          printAll ( str ); 
      } 
 }
