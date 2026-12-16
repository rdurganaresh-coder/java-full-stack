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
public class Solution2157_PossibleStringsLengthCanFormedGivenString_Approach4 
 { 
      static   void   Main ( string []   args ) 
      { 
          string   str   =   "abc" ; 
          PrintAll ( str ); 
      } 

      static   void   PrintAll ( string   str ) 
      { 
          int   n   =   str . Length ; 
          // Total number of possible combinations 
          int   combos   =   ( 1   <<   n ); 

          // Generate all possible combinations 
          for   ( int   i   =   1 ;   i   <   combos ;   i ++ ) 
          { 
              List < char >   currCombination   =   new   List < char > (); 
              // Generate current combination using bitmask 
              for   ( int   j   =   0 ;   j   <   n ;   j ++ ) 
              { 
                  if   (( i   &   ( 1   <<   j ))   !=   0 ) 
                      currCombination . Add ( str [ j ]); 
              } 

              // Generate all possible permutations of the current combination 
              currCombination . Sort (); 
              GeneratePermutations ( currCombination ,   0 ); 
          } 
      } 

      static   void   GeneratePermutations ( List < char >   combination ,   int   startIndex ) 
      { 
          if   ( startIndex   ==   combination . Count ) 
          { 
              Console . Write ( new   string ( combination . ToArray ())   +   " " ); 
              return ; 
          } 

          for   ( int   i   =   startIndex ;   i   <   combination . Count ;   i ++ ) 
          { 
              Swap ( combination ,   startIndex ,   i ); 
              GeneratePermutations ( combination ,   startIndex   +   1 ); 
              Swap ( combination ,   startIndex ,   i );   // Backtrack 
          } 
      } 

      static   void   Swap ( List < char >   list ,   int   i ,   int   j ) 
      { 
          char   temp   =   list [ i ]; 
          list [ i ]   =   list [ j ]; 
          list [ j ]   =   temp ; 
      } 
 }
