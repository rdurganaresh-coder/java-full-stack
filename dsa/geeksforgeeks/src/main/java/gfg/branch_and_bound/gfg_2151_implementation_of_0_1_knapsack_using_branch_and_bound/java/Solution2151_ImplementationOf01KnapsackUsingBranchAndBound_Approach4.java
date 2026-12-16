package gfg.branch_and_bound.gfg_2151_implementation_of_0_1_knapsack_using_branch_and_bound.java;

// Problem: Implementation Of 0 1 Knapsack Using Branch And Bound
// Source: https://www.geeksforgeeks.org/implementation-of-0-1-knapsack-using-branch-and-bound/

import java.util.*;
public   class   Solution2151_ImplementationOf01KnapsackUsingBranchAndBound_Approach4   { 
      static   Comparator < Item >   itemComparator   =   ( a ,   b )   ->   { 
          double   ratio1   =   ( double )   a . value   /   a . weight ; 
          double   ratio2   =   ( double )   b . value   /   b . weight ; 
          // Sorting in decreasing order of value per unit weight 
          return   Double . compare ( ratio2 ,   ratio1 );   
      }; 

      static   int   bound ( Node   u ,   int   n ,   int   W ,   Item []   arr )   { 
          if   ( u . weight   >=   W ) 
              return   0 ; 

          int   profitBound   =   u . profit ; 
          int   j   =   u . level   +   1 ; 
          float   totalWeight   =   u . weight ; 

          while   ( j   <   n   &&   totalWeight   +   arr [ j ] . weight   <=   W )   { 
              totalWeight   +=   arr [ j ] . weight ; 
              profitBound   +=   arr [ j ] . value ; 
              j ++ ; 
          } 

          if   ( j   <   n ) 
              profitBound   +=   ( int )   (( W   -   totalWeight )   *   arr [ j ] . value   /   arr [ j ] . weight ); 

          return   profitBound ; 
      } 

      static   int   knapsack ( int   W ,   Item []   arr ,   int   n )   { 
          Arrays . sort ( arr ,   itemComparator ); 
          PriorityQueue < Node >   priorityQueue   =   
            new   PriorityQueue <> (( a ,   b )   ->   Integer . compare ( b . bound ,   a . bound )); 
          Node   u ,   v ; 

          u   =   new   Node ( - 1 ,   0 ,   0 ); 
          priorityQueue . offer ( u ); 

          int   maxProfit   =   0 ; 

          while   ( ! priorityQueue . isEmpty ())   { 
              u   =   priorityQueue . poll (); 

              if   ( u . level   ==   - 1 ) 
                  v   =   new   Node ( 0 ,   0 ,   0 ); 
              else   if   ( u . level   ==   n   -   1 ) 
                  continue ; 
              else 
                  v   =   new   Node ( u . level   +   1 ,   u . profit ,   u . weight ); 

              v . weight   +=   arr [ v . level ] . weight ; 
              v . profit   +=   arr [ v . level ] . value ; 

              if   ( v . weight   <=   W   &&   v . profit   >   maxProfit ) 
                  maxProfit   =   v . profit ; 

              v . bound   =   bound ( v ,   n ,   W ,   arr ); 

              if   ( v . bound   >   maxProfit ) 
                  priorityQueue . offer ( v ); 

              v   =   new   Node ( u . level   +   1 ,   u . profit ,   u . weight ); 
              v . bound   =   bound ( v ,   n ,   W ,   arr ); 

              if   ( v . bound   >   maxProfit ) 
                  priorityQueue . offer ( v ); 
          } 

          return   maxProfit ; 
      } 

      public   static   void   main ( String []   args )   { 
          int   W   =   10 ; 
          Item []   arr   =   { 
              new   Item ( 2 ,   40 ), 
              new   Item ( 3.14f ,   50 ), 
              new   Item ( 1.98f ,   100 ), 
              new   Item ( 5 ,   95 ), 
              new   Item ( 3 ,   30 ) 
          }; 
          int   n   =   arr . length ; 

          int   maxProfit   =   knapsack ( W ,   arr ,   n ); 
          System . out . println ( "Maximum possible profit = "   +   maxProfit ); 
      } 
 }
