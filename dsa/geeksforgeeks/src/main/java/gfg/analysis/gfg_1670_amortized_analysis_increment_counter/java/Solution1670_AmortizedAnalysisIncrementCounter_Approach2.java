package gfg.analysis.gfg_1670_amortized_analysis_increment_counter.java;

// Problem: Amortized Analysis Increment Counter
// Source: https://www.geeksforgeeks.org/amortized-analysis-increment-counter/

import java.util.*;
public   class   Solution1670_AmortizedAnalysisIncrementCounter_Approach2 { 

 public   static   void   Main ( String   [] args ) 
 { 
      String   st   =   "10010111" ; 
      char []   str   =   st . ToCharArray (); 
      int   lengthh   =   st . Length ; 
      int   i   =   lengthh   -   1 ; 
      
      while   ( str [ i ]   ==   '1' ) 
      { 
          str [ i ]   =   '0' ; 
          i -- ; 
      } 
      
      if   ( i   >=   0 ) 
          str [ i ]   =   '1' ; 
          
       Console . Write (   str ); 
 } 
 }
