[← Back to topic](../../matrix_README.md)

# Bisymmetric Matrix (Java)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/bisymmetric-matrix/](https://www.geeksforgeeks.org/bisymmetric-matrix/)

---

A [Bisymmetric matrix ](https://en.wikipedia.org/wiki/Bisymmetric_matrix)is a square matrix that is symmetric about both of its main diagonals. Given a matrix of size **n x n**. The task is to check if it is bisymmetric or not.

**Examples :**
    
    
    **Input :** n = 3, m[][] = { { 1, 2, 3 },
                             { 2, 5, 2 },
                             { 3, 2, 1 } };
                     
    **Output :** Yes
    Given matrix is symmetric along both the diagonal.
    
    **Input :** n = 3, m[][] = { { 1, 2, 3 },
                             { 9, 5, 2 },
                             { 3, 2, 1 } };
    **Output :** No

The idea is to check if the given matrix is symmetric along both the diagonal or not. For diagonal from top-left to bottom-right, check if element at m[i][j] is equal to m[j][i]. For diagonal from top-right to bottom-left, check if element at m[i][j] is equal to m[n - j - 1][n - i - 1].  
If both the above condition is true, then the given matrix is Bisymmetric matrix, otherwise not. 

**Implementation:**

  
**Output**

---

## Java Solutions

### Approach 1 — [`Solution1160_BisymmetricMatrix_Approach1.java`](./Solution1160_BisymmetricMatrix_Approach1.java)

```java
import java.util.*;
// Java Program to check if a given matrix
// is Bisymmetric matrix
import java.io.*;

public class Solution1160_BisymmetricMatrix_Approach1 {

    static int MAX = 100;
    
    // Return if the given 
    // matrix is Bisymmetric matrix
    static boolean checkBisymmetric(int m[][], 
                        int n)
    {
        
        // Checking Across Forward Diagonal
        for (int i = 0; i < n; i++) 
            for (int j = 0; j < i; j++) 
    
                // check if corresponding 
                // position element are equal.
                if (m[i][j] != m[j][i]) 
                    return false;
                
        // Backward Diagonal
        for (int i = 0; i < n; i++) 
    
            // for each column, 
            // upto main diagonal
            for (int j = 0; j < n - i; j++) 
    
                // check if corresponding 
                // position element are equal.
                if (m[i][j] != m[n - j - 1]
                                [n - i - 1]) 
                    return false;
    
        return true;
    }
    
    // Driven Code
    public static void main (String[] args)
    {
        int n = 3;
        
        int m[][] = { { 1, 2, 3 },
                      { 2, 5, 2 },
                      { 3, 2, 1 } };

        if(checkBisymmetric(m, n))
            System.out.println( "Yes");
        else
            System.out.println( "No");
    }
}

// This code is contributed by anuj_67.
```

### Approach 2 — [`Solution1160_BisymmetricMatrix_Approach2.java`](./Solution1160_BisymmetricMatrix_Approach2.java)

```java
import java.util.*;
public class Solution1160_BisymmetricMatrix_Approach2   { 

      //static int MAX = 100; 
      
      // Return if the given  
      // matrix is Bisymmetric matrix 
      static   bool   checkBisymmetric ( int   [,] m ,   
                          int   n ) 
      { 
          
          // Checking Across Forward Diagonal 
          for   ( int   i   =   0 ;   i   <   n ;   i ++ )   
              for   ( int   j   =   0 ;   j   <   i ;   j ++ )   
      
                  // check if corresponding  
                  // position element are equal. 
                  if   ( m [ i , j ]   !=   m [ j , i ])   
                      return   false ; 
                  
          // Backward Diagonal 
          for   ( int   i   =   0 ;   i   <   n ;   i ++ )   
      
              // for each column,  
              // upto main diagonal 
              for   ( int   j   =   0 ;   j   <   n   -   i ;   j ++ )   
      
                  // check if corresponding  
                  // position element are equal. 
                  if   ( m [ i , j ]   !=   m [ n   -   j   -   1 , 
                                  n   -   i   -   1 ])   
                      return   false ; 
      
          return   true ; 
      } 
      
      // Driven Code 
      public   static   void   Main   () 
      { 
          int   n   =   3 ; 
          
          int   [,] m   =   {   {   1 ,   2 ,   3   }, 
                      {   2 ,   5 ,   2   }, 
                      {   3 ,   2 ,   1   }   }; 

          if ( checkBisymmetric ( m ,   n )) 
              Console . WriteLine (   "Yes" ); 
          else 
              Console . WriteLine (   "No" ); 
      } 
 }
```

## Tests

- [`Solution1160_BisymmetricMatrix_Approach1Test.java`](../../../../../../test/java/gfg/matrix/gfg_1160_bisymmetric_matrix/java/Solution1160_BisymmetricMatrix_Approach1Test.java)
- [`Solution1160_BisymmetricMatrix_Approach2Test.java`](../../../../../../test/java/gfg/matrix/gfg_1160_bisymmetric_matrix/java/Solution1160_BisymmetricMatrix_Approach2Test.java)
