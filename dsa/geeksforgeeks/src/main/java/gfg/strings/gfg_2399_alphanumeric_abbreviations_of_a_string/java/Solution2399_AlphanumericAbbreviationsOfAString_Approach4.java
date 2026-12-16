package gfg.strings.gfg_2399_alphanumeric_abbreviations_of_a_string.java;

// Problem: Alphanumeric Abbreviations Of A String
// Source: https://www.geeksforgeeks.org/alphanumeric-abbreviations-of-a-string/

import java.util.*;
public   class   Solution2399_AlphanumericAbbreviationsOfAString_Approach4 { 

      private   static   void   printans ( String   str ) 
      { 
          string   ans   =   "" ; 
          int   counter   =   0 ; 
          foreach   ( char   ch   in   str )   { 
              if   ( ch   ==   '-' )   { 
                  counter ++ ; 
              } 
              else   { 
                  if   ( counter   >   0 ) 
                      ans   =   ans   +   counter ; 
                  counter   =   0 ; 
                  ans   =   ans   +   ch ; 
              } 
          } 
          if   ( counter   >   0 ) 
              ans   =   ans   +   counter ; 
          Console . WriteLine ( ans ); 
      } 

      public   static   void   Main () 
      { 

          string   str   =   "ANKS" ; 

          int   n   =   str . Length ; 
          int   limit   =   1   <<   n ; 
          for   ( int   i   =   0 ;   i   <   limit ;   i ++ )   { 
              int   counter   =   i ,   idx   =   0 ; 
              string   abb   =   "" ; 
              for   ( int   b   =   0 ;   b   <   n ;   b ++ )   { 
                  int   bit   =   counter   %   2 ; 
                  counter   /=   2 ; 
                  if   ( bit   ==   1 )   { 
                      abb   =   abb   +   "-" ; 
                  } 
                  else   { 
                      abb   =   abb   +   str [ idx ]; 
                  } 
                  idx ++ ; 
              } 
              printans ( abb ); 
          } 
      } 
 }
