package gfg.strings.gfg_2396_a_program_to_check_if_strings_are_rotations_of_each_other.java;

// Problem: A Program To Check If Strings Are Rotations Of Each Other
// Source: https://www.geeksforgeeks.org/a-program-to-check-if-strings-are-rotations-of-each-other/

import java.util.*;
/**
 * Given two strings s1 and s2 of equal length, determine whether s2 is a rotation of s1.A string is
 * said to be a rotation of another if it can be obtained by shifting some leading characters of the
 * original string to its end without changing the order of characters.
 * Examples:
 * Input: s1 = "abcd", s2 = "cdab"Output: trueExplanation: After 2 right rotations, s1 will become
 * equal to s2.
 * Input: s1 = "aab", s2 = "aba"Output: trueExplanation: After 1 left rotation, s1 will become equal to
 * s2.
 * Input: s1 = "abcd", s2 = "acbd"Output: falseExplanation: Strings are not rotations of each other.
 * Table of Content
 * [Naive Approach] Generate All Rotations - O(n^2) Time and O(1) Space
 * [Expected Approach] KMP Algorithm - O(n) Time and O(n) Space
 */
public class Solution2396_AProgramToCheckIfStringsAreRotationsOfEachOther_Approach4   { 
      static   int []   computeLPSArray ( string   pat )   { 
          int   n   =   pat . Length ; 
          int []   lps   =   new   int [ n ]; 
    
          // Length of the previous longest prefix suffix 
          int   len   =   0 ; 

          // lps[0] is always 0 
          lps [ 0 ]   =   0 ; 

          // loop calculates lps[i] for i = 1 to n-1 
          int   i   =   1 ; 
          while   ( i   <   n )   { 
            
              // if the characters match, increment len  
              // and extend the matching prefix 
              if   ( pat [ i ]   ==   pat [ len ])   { 
                  len ++ ; 
                  lps [ i ]   =   len ; 
                  i ++ ; 
              } 
              
              // if there is a mismatch 
              else   { 
                  
                  // if len is not zero, update len to 
                  // last known prefix length 
                  if   ( len   !=   0 )   { 
                      len   =   lps [ len   -   1 ]; 
                  } 
                  
                  // No prefix matches, set lps[i] = 0 
                  // and move to the next character 
                  else   { 
                      lps [ i ]   =   0 ; 
                      i ++ ; 
                  } 
              } 
          } 
          return   lps ; 
      } 

      // function to check if s1 and s2 are rotations of each other 
      static   bool   areRotations ( string   s1 ,   string   s2 )   { 
          string   txt   =   s1   +   s1 ; 
          string   pat   =   s2 ; 
          
          // search the pattern string s2 in the concatenation string  
          int   n   =   txt . Length ; 
          int   m   =   pat . Length ; 

          // create lps[] that will hold the longest prefix suffix 
          // values for pattern 
          int []   lps   =   computeLPSArray ( pat ); 
    
          int   i   =   0 ;   
          int   j   =   0 ; 
          while   ( i   <   n )   { 
              if   ( pat [ j ]   ==   txt [ i ])   { 
                  j ++ ; 
                  i ++ ; 
              } 

              if   ( j   ==   m )    { 
                  return   true ; 
              } 

              // mismatch after j matches 
              else   if   ( i   <   n   &&   pat [ j ]   !=   txt [ i ])   { 
                
                  // do not match lps[0..lps[j-1]] characters, 
                  // they will match anyway 
                  if   ( j   !=   0 ) 
                      j   =   lps [ j   -   1 ]; 
                  else 
                      i ++ ; 
              } 
          } 
          return   false ; 
      } 

      static   void   Main ()   { 
          string   s1   =   "aab" ;   
          string   s2   =   "aba" ; 
          Console . WriteLine ( areRotations ( s1 ,   s2 )   ?   "true"   :   "false" ); 
      } 
 }
