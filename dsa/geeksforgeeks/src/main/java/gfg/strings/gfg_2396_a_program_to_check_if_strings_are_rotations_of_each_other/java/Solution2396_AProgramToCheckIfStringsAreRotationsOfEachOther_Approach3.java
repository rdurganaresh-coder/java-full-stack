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
public class Solution2396_AProgramToCheckIfStringsAreRotationsOfEachOther_Approach3   { 

      static   bool   areRotations ( string   s1 ,   string   s2 )   { 
          int   n   =   s1 . Length ; 

          // generate and check all possible rotations of s1 
          for   ( int   i   =   0 ;   i   <   n ;   ++ i )   { 
              
              // if current rotation is equal to s2 return true 
              if   ( s1   ==   s2 )   { 
                  return   true ; 
              } 

              // Right rotate s1 
              char   last   =   s1 [ s1 . Length   -   1 ]; 
              s1   =   last   +   s1 . Substring ( 0 ,   s1 . Length   -   1 ); 
          } 
          return   false ; 
      } 

      static   void   Main ()   { 
          string   s1   =   "aab" ; 
          string   s2   =   "aba" ; 

          Console . WriteLine ( areRotations ( s1 ,   s2 )   ?   "true"   :   "false" ); 
      } 
 }
