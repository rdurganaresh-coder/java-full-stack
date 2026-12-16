[← Back to topic](../../branch_and_bound_README.md)

# Job Assignment Problem Using Branch And Bound (Java)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/job-assignment-problem-using-branch-and-bound/](https://www.geeksforgeeks.org/job-assignment-problem-using-branch-and-bound/)

---

There are ****n**** persons and ****n**** jobs that need to be completed, one job per person. Given an ****n x n**** cost matrix ****mat[][]**** , where mat[i][j] represents the time taken by person i to complete job j.

Assign exactly one distinct job to each person such that every person gets exactly one job, and every job is assigned to exactly one person so that the total time taken across all assignments is minimized.

Return this minimum total time.

****Examples:****

> ****Input:**** n = 2, mat[][] = [[3, 5], [10, 1]]  
> ****Output:**** 4  
> ****Explanation:****  
>  Person 0 takes time 3 for job 0 and 5 for job 1,   
> person 1 takes time 10 for job 0 and 1 for job 1.  
> The optimal assignment is job 0 to person 0 and job 1 to person 1: 3 + 1 = 4.
> 
> ![c](./images/gfg_2152_job_assignment_problem_using_branch_and_bound_diagram_1.webp)
> 
> ****Input:**** n = 3, mat[][] = [[2, 1, 2], [9, 8, 1], [1, 1, 1]]  
> ****Output:**** 3  
> ****Explanation:**** The optimal assignment is:  
> job 1 to person 0,   
> job 2 to person 1,  
> job 0 to person 2,   
> giving a total cost of 1 + 1 + 1 = 3.
> 
> ![sss](./images/gfg_2152_job_assignment_problem_using_branch_and_bound_diagram_2.webp)

[Try It Yourself![redirect icon](./images/gfg_2152_job_assignment_problem_using_branch_and_bound_diagram_3.svg)](https://www.geeksforgeeks.org/problems/assignment-problem3016/1)

Table of Content

  * [Naive Approach] Generate All Assignments - O(n! × n) Time and O(n) Space 
  * [Expected Approach] Hungarian (or Kuhn–Munkres) Algorithm - O(n ^ 3) Time and O(n ^ 2) Space

### [Naive Approach] Generate All Assignments - O(n! × n) Time and O(n) Space 

> The idea is to generate all possible permutations of the n jobs. 
> 
> Each permutation represents an assignment of jobs to employees, where the ith employee is assigned the ith job in that permutation. 
> 
> For every permutation, calculate the total assignment cost and return the minimum among all possible assignments.

Working of Approach:

  * Start with the first person and try assigning every job that has not been assigned yet.
  * After assigning a job, recursively assign jobs to the remaining persons while keeping track of the current total cost.
  * Once all persons have been assigned a unique job, compare the total cost with the current minimum and update the answer if needed.
  * Backtrack by unassigning the current job and try the next available job for the current person.
  * After exploring all possible job assignments, return the minimum total assignment cost found.

  
**Output**

### [Expected Approach] Hungarian (or Kuhn–Munkres) Algorithm - O(n ^ 3) Time and O(n ^ 2) Space

> The idea is to model the problem as a weighted bipartite graph and use the Hungarian Algorithm to repeatedly find and augment optimal matchings until every person is assigned a unique job with minimum total cost.

Why does this approach work?

  * The algorithm maintains valid labels (potentials) so that no assignment can have a cost lower than the current bound.
  * It only matches edges in the equality graph, where the labels exactly match the edge cost.
  * If a complete assignment cannot be formed, it updates the labels to create new equality edges without losing any optimal solution.
  * Each augmentation increases the number of assigned person-job pairs by one.
  * Once every person is matched, the matching satisfies the optimality conditions of the Hungarian Algorithm, so no other assignment can have a smaller total cost.

Therefore, the algorithm always finds the minimum-cost assignment.

Let us understand with an example:  
Input: n = 2, mat[][] = [[3, 5], [10, 1]]

  * Negate all costs to convert the minimization problem into a maximization problem: {{-3, -5}, {-10, -1}}.
  * Initialize the worker labels as the maximum value in each row: lx = {-3, -1} and ly = {0, 0}.
  * The algorithm first matches Worker 0 → Job 0, then Worker 1 → Job 1 by finding augmenting paths in the equality graph.
  * A perfect matching is obtained with total negated cost (-3) + (-1) = -4.
  * Negating the result gives the minimum assignment cost: 4.

  
**Output**

---

## Java Solutions

### Approach 1 — [`Solution2152_JobAssignmentProblemUsingBranchAndBound_Approach1.java`](./Solution2152_JobAssignmentProblemUsingBranchAndBound_Approach1.java)

```java
import java.util.*;
import java.util.Arrays;

public class Solution2152_JobAssignmentProblemUsingBranchAndBound_Approach1 {
    static int ans;

    // Recursive function to assign jobs to persons
    static void assignJobs(int person, int[][] mat,
                           boolean[] vis, int cost)
    {
        int n = mat.length;

        // If all persons are assigned jobs
        if (person == n) {
            ans = Math.min(ans, cost);
            return;
        }

        // Try assigning every unassigned job
        for (int job = 0; job < n; job++) {
            if (!vis[job]) {
                vis[job] = true;

                // Assign current job to current person
                assignJobs(person + 1, mat, vis,
                           cost + mat[person][job]);

                // Backtrack
                vis[job] = false;
            }
        }
    }

    // Function to find the minimum assignment cost
    static int assignmentProb(int[][] mat)
    {
        int n = mat.length;

        ans = Integer.MAX_VALUE;
        boolean[] vis = new boolean[n];
        Arrays.fill(vis, false);

        assignJobs(0, mat, vis, 0);

        return ans;
    }

    // Driver code
    public static void main(String[] args)
    {
        int[][] mat = { { 3, 5 }, { 10, 1 } };

        System.out.println(assignmentProb(mat));
    }
}
```

### Approach 2 — [`Solution2152_JobAssignmentProblemUsingBranchAndBound_Approach2.java`](./Solution2152_JobAssignmentProblemUsingBranchAndBound_Approach2.java)

```java
import java.util.*;
import java.util.Arrays;

public class Solution2152_JobAssignmentProblemUsingBranchAndBound_Approach2 {
    static final int MAXN = 101; // supports n up to 100

    // cost matrix
    static int[][] cost = new int[MAXN][MAXN];

    // n workers/jobs, size of current matching
    static int n, matched;

    // labels for left (X) and right (Y) sides
    static int[] lx = new int[MAXN];
    static int[] ly = new int[MAXN];

    // xy[x] = job matched to worker x
    static int[] xy = new int[MAXN];

    // yx[y] = worker matched to job y
    static int[] yx = new int[MAXN];

    // sets S and T of the alternating tree
    static boolean[] inS = new boolean[MAXN];
    static boolean[] inT = new boolean[MAXN];
    static int[] slack = new int[MAXN];

    // slackFrom[y] = worker x responsible for slack[y]
    static int[] slackFrom = new int[MAXN];

    // par[x] = parent of x in the alternating tree
    static int[] par = new int[MAXN];

    // Initialize labels
    static void initLabels()
    {
        Arrays.fill(lx, 0);
        Arrays.fill(ly, 0);

        for (int x = 0; x < n; x++)
            for (int y = 0; y < n; y++)
                lx[x] = Math.max(lx[x], cost[x][y]);
    }

    // Update labels when no augmenting path exists
    static void updateLabels()
    {
        int delta = Integer.MAX_VALUE;

        // Find minimum slack
        for (int y = 0; y < n; y++)
            if (!inT[y])
                delta = Math.min(delta, slack[y]);

        // Update labels
        for (int x = 0; x < n; x++)
            if (inS[x])
                lx[x] -= delta;

        for (int y = 0; y < n; y++)
            if (inT[y])
                ly[y] += delta;

        // Update slack values
        for (int y = 0; y < n; y++)
            if (!inT[y])
                slack[y] -= delta;
    }

    // Add a worker to the alternating tree
    static void addToTree(int x, int parentX)
    {
        inS[x] = true;
        par[x] = parentX;

        // Update slack values
        for (int y = 0; y < n; y++) {
            if (lx[x] + ly[y] - cost[x][y] < slack[y]) {
                slack[y] = lx[x] + ly[y] - cost[x][y];
                slackFrom[y] = x;
            }
        }
    }

    // Find an augmenting path
    static void augment()
    {
        // Matching is complete
        if (matched == n)
            return;

        int x = 0, y = 0, root = 0;
        int[] q = new int[MAXN];
        int wr = 0, rd = 0;

        Arrays.fill(inS, false);
        Arrays.fill(inT, false);
        Arrays.fill(par, -1);

        // Start BFS from an unmatched worker
        for (x = 0; x < n; x++) {
            if (xy[x] == -1) {
                q[wr++] = root = x;
                par[x] = -2;
                inS[x] = true;
                break;
            }
        }

        // Initialize slack values
        for (y = 0; y < n; y++) {
            slack[y] = lx[root] + ly[y] - cost[root][y];
            slackFrom[y] = root;
        }

        while (true) {

            // BFS on equality graph
            while (rd < wr) {
                x = q[rd++];

                for (y = 0; y < n; y++) {
                    if (cost[x][y] == lx[x] + ly[y]
                        && !inT[y]) {

                        // Found an augmenting path
                        if (yx[y] == -1)
                            break;

                        inT[y] = true;
                        q[wr++] = yx[y];
                        addToTree(yx[y], x);
                    }
                }

                if (y < n)
                    break;
            }

            if (y < n)
                break;

            // No augmenting path, update labels
            updateLabels();

            wr = rd = 0;

            for (y = 0; y < n; y++) {
                if (!inT[y] && slack[y] == 0) {

                    if (yx[y] == -1) {
                        x = slackFrom[y];
                        break;
                    }

                    inT[y] = true;

                    if (!inS[yx[y]]) {
                        q[wr++] = yx[y];
                        addToTree(yx[y], slackFrom[y]);
                    }
                }
            }

            if (y < n)
                break;
        }

        // Augment the matching
        if (y < n) {
            matched++;

            for (int cx = x, cy = y, ty; cx != -2;
                 cx = par[cx], cy = ty) {
                ty = xy[cx];
                yx[cy] = cx;
                xy[cx] = cy;
            }

            augment();
        }
    }

    // Hungarian Algorithm
    static int hungarian()
    {
        int total = 0;

        matched = 0;

        Arrays.fill(xy, -1);
        Arrays.fill(yx, -1);

        initLabels();
        augment();

        // Calculate maximum matching weight
        for (int x = 0; x < n; x++)
            total += cost[x][xy[x]];

        return total;
    }

    // Function to find the minimum assignment cost
    static int assignmentProb(int[][] mat)
    {
        n = mat.length;

        // Negate costs to convert minimization into
        // maximization
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                cost[i][j] = -mat[i][j];

        // Negate the answer to get the minimum cost
        return -hungarian();
    }

    public static void main(String[] args)
    {
        int[][] mat = { { 3, 5 }, { 10, 1 } };
        System.out.println(assignmentProb(mat));
    }
}
```

### Approach 3 — [`Solution2152_JobAssignmentProblemUsingBranchAndBound_Approach3.java`](./Solution2152_JobAssignmentProblemUsingBranchAndBound_Approach3.java)

```java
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
```

### Approach 4 — [`Solution2152_JobAssignmentProblemUsingBranchAndBound_Approach4.java`](./Solution2152_JobAssignmentProblemUsingBranchAndBound_Approach4.java)

```java
import java.util.*;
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
```

## Tests

- [`Solution2152_JobAssignmentProblemUsingBranchAndBound_Approach1Test.java`](../../../../../../test/java/gfg/branch_and_bound/gfg_2152_job_assignment_problem_using_branch_and_bound/java/Solution2152_JobAssignmentProblemUsingBranchAndBound_Approach1Test.java)
- [`Solution2152_JobAssignmentProblemUsingBranchAndBound_Approach2Test.java`](../../../../../../test/java/gfg/branch_and_bound/gfg_2152_job_assignment_problem_using_branch_and_bound/java/Solution2152_JobAssignmentProblemUsingBranchAndBound_Approach2Test.java)
- [`Solution2152_JobAssignmentProblemUsingBranchAndBound_Approach3Test.java`](../../../../../../test/java/gfg/branch_and_bound/gfg_2152_job_assignment_problem_using_branch_and_bound/java/Solution2152_JobAssignmentProblemUsingBranchAndBound_Approach3Test.java)
- [`Solution2152_JobAssignmentProblemUsingBranchAndBound_Approach4Test.java`](../../../../../../test/java/gfg/branch_and_bound/gfg_2152_job_assignment_problem_using_branch_and_bound/java/Solution2152_JobAssignmentProblemUsingBranchAndBound_Approach4Test.java)
