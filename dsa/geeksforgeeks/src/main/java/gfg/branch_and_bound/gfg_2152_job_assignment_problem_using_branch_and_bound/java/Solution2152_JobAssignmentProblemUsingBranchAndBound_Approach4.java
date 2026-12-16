package gfg.branch_and_bound.gfg_2152_job_assignment_problem_using_branch_and_bound.java;

// Problem: Job Assignment Problem Using Branch And Bound
// Source: https://www.geeksforgeeks.org/job-assignment-problem-using-branch-and-bound/

import java.util.*;
/**
 * There are n persons and n jobs that need to be completed, one job per person. Given an n x n cost
 * matrix mat[][], where mat[i][j] represents the time taken by person i to complete job j.
 * Assign exactly one distinct job to each person such that every person gets exactly one job, and
 * every job is assigned to exactly one person so that the total time taken across all assignments is
 * minimized.
 * Return this minimum total time.
 * Examples:
 * Input: n = 2, mat = [[3, 5], [10, 1]]Output: 4Explanation: Person 0 takes time 3 for job 0 and 5 for
 * job 1, person 1 takes time 10 for job 0 and 1 for job 1.The optimal assignment is job 0 to person 0
 * and job 1 to person 1: 3 + 1 = 4.
 * Input: n = 3, mat = [[2, 1, 2], [9, 8, 1], [1, 1, 1]]Output: 3Explanation: The optimal assignment
 * is:job 1 to person 0, job 2 to person 1,job 0 to person 2, giving a total cost of 1 + 1 + 1 = 3.
 * Table of Content
 * [Naive Approach] Generate All Assignments - O(n! x n) Time and O(n) Space
 * [Expected Approach] Hungarian (or Kuhn-Munkres) Algorithm - O(n ^ 3) Time and O(n ^ 2) Space
 */
public class Solution2152_JobAssignmentProblemUsingBranchAndBound_Approach4   { 

      // Initialize labels 
      static   void   initLabels ( int   n ,   int [,   ]   cost ,   int []   lx , 
                             int []   ly ) 
      { 
          Array . Fill ( lx ,   0 ); 
          Array . Fill ( ly ,   0 ); 

          for   ( int   x   =   0 ;   x   <   n ;   x ++ ) 
              for   ( int   y   =   0 ;   y   <   n ;   y ++ ) 
                  lx [ x ]   =   Math . Max ( lx [ x ],   cost [ x ,   y ]); 
      } 

      // Update labels when no augmenting path exists 
      static   void   updateLabels ( int   n ,   int []   lx ,   int []   ly , 
                               bool []   inS ,   bool []   inT , 
                               int []   slack ) 
      { 
          int   delta   =   int . MaxValue ; 

          // Find minimum slack 
          for   ( int   y   =   0 ;   y   <   n ;   y ++ ) 
              if   ( ! inT [ y ]) 
                  delta   =   Math . Min ( delta ,   slack [ y ]); 

          // Update labels 
          for   ( int   x   =   0 ;   x   <   n ;   x ++ ) 
              if   ( inS [ x ]) 
                  lx [ x ]   -=   delta ; 

          for   ( int   y   =   0 ;   y   <   n ;   y ++ ) 
              if   ( inT [ y ]) 
                  ly [ y ]   +=   delta ; 

          // Update slack values 
          for   ( int   y   =   0 ;   y   <   n ;   y ++ ) 
              if   ( ! inT [ y ]) 
                  slack [ y ]   -=   delta ; 
      } 

      // Add a worker to the alternating tree 
      static   void   addToTree ( int   x ,   int   parentX ,   int   n , 
                            int [,   ]   cost ,   int []   lx ,   int []   ly , 
                            bool []   inS ,   int []   par , 
                            int []   slack ,   int []   slackFrom ) 
      { 
          inS [ x ]   =   true ; 
          par [ x ]   =   parentX ; 

          // Update slack values 
          for   ( int   y   =   0 ;   y   <   n ;   y ++ )   { 
              if   ( lx [ x ]   +   ly [ y ]   -   cost [ x ,   y ]   <   slack [ y ])   { 
                  slack [ y ]   =   lx [ x ]   +   ly [ y ]   -   cost [ x ,   y ]; 
                  slackFrom [ y ]   =   x ; 
              } 
          } 
      } 

      // Find an augmenting path 
      static   void   augment ( int   n ,   int [,   ]   cost ,   int []   lx , 
                          int []   ly ,   int []   xy ,   int []   yx , 
                          bool []   inS ,   bool []   inT ,   int []   slack , 
                          int []   slackFrom ,   int []   par , 
                          int []   matched ) 
      { 
          // Matching is complete 
          if   ( matched [ 0 ]   ==   n ) 
              return ; 

          int   x   =   0 ,   y   =   0 ,   root   =   0 ; 
          int []   q   =   new   int [ n   +   1 ]; 
          int   wr   =   0 ,   rd   =   0 ; 

          Array . Fill ( inS ,   false ); 
          Array . Fill ( inT ,   false ); 
          Array . Fill ( par ,   - 1 ); 

          // Start BFS from an unmatched worker 
          for   ( x   =   0 ;   x   <   n ;   x ++ )   { 
              if   ( xy [ x ]   ==   - 1 )   { 
                  q [ wr ++ ]   =   root   =   x ; 
                  par [ x ]   =   - 2 ; 
                  inS [ x ]   =   true ; 
                  break ; 
              } 
          } 

          // Initialize slack values 
          for   ( y   =   0 ;   y   <   n ;   y ++ )   { 
              slack [ y ]   =   lx [ root ]   +   ly [ y ]   -   cost [ root ,   y ]; 
              slackFrom [ y ]   =   root ; 
          } 

          while   ( true )   { 
              // BFS on equality graph 
              while   ( rd   <   wr )   { 
                  x   =   q [ rd ++ ]; 

                  for   ( y   =   0 ;   y   <   n ;   y ++ )   { 
                      if   ( cost [ x ,   y ]   ==   lx [ x ]   +   ly [ y ] 
                          &&   ! inT [ y ])   { 
                          // Found an augmenting path 
                          if   ( yx [ y ]   ==   - 1 ) 
                              break ; 

                          inT [ y ]   =   true ; 
                          q [ wr ++ ]   =   yx [ y ]; 

                          addToTree ( yx [ y ],   x ,   n ,   cost ,   lx ,   ly , 
                                    inS ,   par ,   slack , 
                                    slackFrom ); 
                      } 
                  } 

                  if   ( y   <   n ) 
                      break ; 
              } 

              if   ( y   <   n ) 
                  break ; 

              // No augmenting path, update labels 
              updateLabels ( n ,   lx ,   ly ,   inS ,   inT ,   slack ); 

              wr   =   rd   =   0 ; 

              for   ( y   =   0 ;   y   <   n ;   y ++ )   { 
                  if   ( ! inT [ y ]   &&   slack [ y ]   ==   0 )   { 
                      if   ( yx [ y ]   ==   - 1 )   { 
                          x   =   slackFrom [ y ]; 
                          break ; 
                      } 

                      inT [ y ]   =   true ; 

                      if   ( ! inS [ yx [ y ]])   { 
                          q [ wr ++ ]   =   yx [ y ]; 

                          addToTree ( yx [ y ],   slackFrom [ y ],   n , 
                                    cost ,   lx ,   ly ,   inS ,   par , 
                                    slack ,   slackFrom ); 
                      } 
                  } 
              } 

              if   ( y   <   n ) 
                  break ; 
          } 

          // Augment the matching 
          if   ( y   <   n )   { 
              matched [ 0 ] ++ ; 

              for   ( int   cx   =   x ,   cy   =   y ,   ty ;   cx   !=   - 2 ; 
                   cx   =   par [ cx ],   cy   =   ty )   { 
                  ty   =   xy [ cx ]; 
                  yx [ cy ]   =   cx ; 
                  xy [ cx ]   =   cy ; 
              } 

              augment ( n ,   cost ,   lx ,   ly ,   xy ,   yx ,   inS ,   inT , 
                      slack ,   slackFrom ,   par ,   matched ); 
          } 
      } 

      // Hungarian Algorithm 
      static   int   hungarian ( int   n ,   int [,   ]   cost ) 
      { 
          int   total   =   0 ; 

          int []   matched   =   {   0   }; 

          int []   xy   =   new   int [ n ]; 
          int []   yx   =   new   int [ n ]; 

          int []   lx   =   new   int [ n ]; 
          int []   ly   =   new   int [ n ]; 

          bool []   inS   =   new   bool [ n ]; 
          bool []   inT   =   new   bool [ n ]; 

          int []   slack   =   new   int [ n ]; 
          int []   slackFrom   =   new   int [ n ]; 

          int []   par   =   new   int [ n ]; 

          Array . Fill ( xy ,   - 1 ); 
          Array . Fill ( yx ,   - 1 ); 

          initLabels ( n ,   cost ,   lx ,   ly ); 

          augment ( n ,   cost ,   lx ,   ly ,   xy ,   yx ,   inS ,   inT ,   slack , 
                  slackFrom ,   par ,   matched ); 

          // Calculate maximum matching weight 
          for   ( int   x   =   0 ;   x   <   n ;   x ++ ) 
              total   +=   cost [ x ,   xy [ x ]]; 

          return   total ; 
      } 

      // Function to find the minimum assignment cost 
      static   int   assignmentProb ( int [,   ]   mat ) 
      { 
          int   n   =   mat . GetLength ( 0 ); 

          int [,   ]   cost   =   new   int [ n ,   n ]; 

          // Negate costs to convert minimization into 
          // maximization 
          for   ( int   i   =   0 ;   i   <   n ;   i ++ ) 
              for   ( int   j   =   0 ;   j   <   n ;   j ++ ) 
                  cost [ i ,   j ]   =   - mat [ i ,   j ]; 

          // Negate the answer to get the minimum cost 
          return   - hungarian ( n ,   cost ); 
      } 

      public   static   void   Main () 
      { 
          int [,   ]   mat   =   {   {   3 ,   5   },   {   10 ,   1   }   }; 
          Console . WriteLine ( assignmentProb ( mat )); 
      } 
 }
