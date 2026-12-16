package gfg.branch_and_bound.gfg_2152_job_assignment_problem_using_branch_and_bound.java;

// Problem: Job Assignment Problem Using Branch And Bound
// Source: https://www.geeksforgeeks.org/job-assignment-problem-using-branch-and-bound/

import java.util.*;
public   class   Solution2152_JobAssignmentProblemUsingBranchAndBound_Approach3   { 
      static   int   ans ; 

      // Recursive function to assign jobs to persons 
      static   void   AssignJobs ( int   person ,   int [,   ]   mat , 
                             bool []   vis ,   int   cost ) 
      { 
          int   n   =   mat . GetLength ( 0 ); 

          // If all persons are assigned jobs 
          if   ( person   ==   n )   { 
              ans   =   Math . Min ( ans ,   cost ); 
              return ; 
          } 

          // Try assigning every unassigned job 
          for   ( int   job   =   0 ;   job   <   n ;   job ++ )   { 
              if   ( ! vis [ job ])   { 
                  vis [ job ]   =   true ; 

                  // Assign current job to current person 
                  AssignJobs ( person   +   1 ,   mat ,   vis , 
                             cost   +   mat [ person ,   job ]); 

                  // Backtrack 
                  vis [ job ]   =   false ; 
              } 
          } 
      } 

      // Function to find the minimum assignment cost 
      static   int   assignmentProb ( int [,   ]   mat ) 
      { 
          int   n   =   mat . GetLength ( 0 ); 

          ans   =   int . MaxValue ; 
          bool []   vis   =   new   bool [ n ]; 

          AssignJobs ( 0 ,   mat ,   vis ,   0 ); 

          return   ans ; 
      } 

      // Driver code 
      public   static   int   Main () 
      { 
          int [,   ]   mat   =   {   {   3 ,   5   },   {   10 ,   1   }   }; 

          Console . WriteLine ( assignmentProb ( mat )); 
          return   0 ; 
      } 
 }
