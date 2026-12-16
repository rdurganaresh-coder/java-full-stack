package gfg.branch_and_bound.gfg_2151_implementation_of_0_1_knapsack_using_branch_and_bound.java;

// Problem: Implementation Of 0 1 Knapsack Using Branch And Bound
// Source: https://www.geeksforgeeks.org/implementation-of-0-1-knapsack-using-branch-and-bound/

import java.util.*;
public   class   Solution2151_ImplementationOf01KnapsackUsingBranchAndBound_Approach5 
 { 
      public   static   bool   Compare ( Item   a ,   Item   b ) 
      { 
          double   r1   =   ( double ) a . value   /   a . weight ; 
          double   r2   =   ( double ) b . value   /   b . weight ; 
          return   r1   >   r2 ; 
      } 

      public   static   int   Bound ( Node   u ,   int   n ,   int   W ,   Item []   arr ) 
      { 
          if   ( u . weight   >=   W ) 
              return   0 ; 

          int   profitBound   =   u . profit ; 
          int   j   =   u . level   +   1 ; 
          int   totWeight   =   ( int ) u . weight ; 

          while   ( j   <   n   &&   totWeight   +   ( int ) arr [ j ]. weight   <=   W ) 
          { 
              totWeight   +=   ( int ) arr [ j ]. weight ; 
              profitBound   +=   arr [ j ]. value ; 
              j ++ ; 
          } 

          if   ( j   <   n ) 
              profitBound   +=   ( int )(( W   -   totWeight )   *   arr [ j ]. value   /   arr [ j ]. weight ); 

          return   profitBound ; 
      } 

      public   static   int   KnapsackSolution ( int   W ,   Item []   arr ,   int   n ) 
      { 
          Array . Sort < Item > ( arr ,   Compare ); 

          Queue < Node >   q   =   new   Queue < Node > (); 
          Node   u ,   v ; 
          int   maxProfit   =   0 ; 

          u . level   =   - 1 ; 
          u . profit   =   0 ; 
          u . weight   =   0 ; 
          q . Enqueue ( u ); 

          while   ( q . Count   >   0 ) 
          { 
              u   =   q . Dequeue (); 

              if   ( u . level   ==   - 1 ) 
                  v . level   =   0 ; 

              if   ( u . level   ==   n   -   1 ) 
                  continue ; 

              v . level   =   u . level   +   1 ; 
              v . weight   =   u . weight   +   arr [ v . level ]. weight ; 
              v . profit   =   u . profit   +   arr [ v . level ]. value ; 

              if   ( v . weight   <=   W   &&   v . profit   >   maxProfit ) 
                  maxProfit   =   v . profit ; 

              v . bound   =   Bound ( v ,   n ,   W ,   arr ); 

              if   ( v . bound   >   maxProfit ) 
                  q . Enqueue ( v ); 

              v . weight   =   u . weight ; 
              v . profit   =   u . profit ; 
              v . bound   =   Bound ( v ,   n ,   W ,   arr ); 

              if   ( v . bound   >   maxProfit ) 
                  q . Enqueue ( v ); 
          } 

          return   maxProfit ; 
      } 

      public   static   void   Main ( string []   args ) 
      { 
          int   W   =   10 ; 
          Item []   arr   =   new   Item [ 5 ]   {   new   Item   {   weight   =   2 ,   value   =   40   }, 
                                     new   Item   {   weight   =   3.14f ,   value   =   50   }, 
                                     new   Item   {   weight   =   1.98f ,   value   =   100   }, 
                                     new   Item   {   weight   =   5 ,   value   =   95   }, 
                                     new   Item   {   weight   =   3 ,   value   =   30   }   }; 
          int   n   =   arr . Length ; 

          Console . WriteLine ( "Maximum possible profit = {0}" ,   KnapsackSolution ( W ,   arr ,   n )); 
      } 
 }
