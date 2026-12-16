[← Back to topic](../../combinatorial_README.md)

# Cartesian Product Two Sets (Java)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/cartesian-product-two-sets/](https://www.geeksforgeeks.org/cartesian-product-two-sets/)

---

Let A and B be two sets, Cartesian product****A × B**** is the set of all ordered pair of elements from A and B   
****A × B = {{x, y} : x ? A, y ? B}****  

> Let A = {a, b, c} and B = {d, e, f}   
> The Cartesian product of two sets is   
> A x B = {a, d}, {a, e}, {a, f}, {b, d}, {b, e}, {b, f}, {c, d}, {c, e}, {c, f}}  
> A has 3 elements and B also has 3 elements. The Cartesian Product has 3 x 3 = 9 elements.  
> In general, if there are m elements in set A and n elements in B, the number of elements in the Cartesian Product is ****m x n****

****Given two finite non-empty sets, write a program to print****[****Cartesian Product****](https://www.geeksforgeeks.org/maths/cartesian-product-of-sets/)****.****  
****Examples :****

> ****Input :**** A = {1, 2}, B = {3, 4}  
> ****Output :**** A × B = {{1, 3}, {1, 4}, {2, 3}, {2, 4}}
> 
> ****Input :**** A = {1, 2, 3} B = {4, 5, 6}  
> ****Output :**** A × B = {{1, 4}, {1, 5}, {1, 6}, {2, 4},   
>  {2, 5}, {2, 6}, {3, 4}, {3, 5}, {3, 6}} 

  
**Output**

****Time complexity:**** O(M*N) where M and N are size of given sets  
****Auxiliary space:**** O(1) because it is using constant space for variables

  
****Practical Examples:****   
1) A set of playing cards is Cartesian product of a four element set to a set of 13 elements.  
2) A two dimensional coordinate system is a Cartesian product of two sets of real numbers.  
****Reference:****   
[https://en.wikipedia.org/wiki/Cartesian_product](https://en.wikipedia.org/wiki/Cartesian_product)

---

## Java Solutions

### Approach 1 — [`Solution2159_CartesianProductTwoSets_Approach1.java`](./Solution2159_CartesianProductTwoSets_Approach1.java)

```java
// Java Program to find the
// Cartesian Product of Two Sets
import java.io.*;
import java.util.*;

public class Solution2159_CartesianProductTwoSets_Approach1 {

    static void findCart(int arr1[], int arr2[], int n,
                         int n1)
    {
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n1; j++)
                System.out.print("{" + arr1[i] + ", "
                                 + arr2[j] + "}, ");
    }
    // Driver code
    public static void main(String[] args)
    {

        // first set
        int arr1[] = { 1, 2, 3 };

        // second set
        int arr2[] = { 4, 5, 6 };

        int n1 = arr1.length;
        int n2 = arr2.length;
        findCart(arr1, arr2, n1, n2);
    }
}

// This code is contributed by Nikita Tiwari.
```

### Approach 2 — [`Solution2159_CartesianProductTwoSets_Approach2.java`](./Solution2159_CartesianProductTwoSets_Approach2.java)

```java
import java.util.*;
public class Solution2159_CartesianProductTwoSets_Approach2   { 

      static   void   findCart ( int []   arr1 ,   int []   arr2 ,   int   n , 
                           int   n1 ) 
      { 
          for   ( int   i   =   0 ;   i   <   n ;   i ++ ) 
              for   ( int   j   =   0 ;   j   <   n1 ;   j ++ ) 
                  Console . Write ( "{"   +   arr1 [ i ]   +   ", "   +   arr2 [ j ] 
                                +   "}, " ); 
      } 

      // Driver code 
      public   static   void   Main () 
      { 

          // first set 
          int []   arr1   =   {   1 ,   2 ,   3   }; 

          // second set 
          int []   arr2   =   {   4 ,   5 ,   6   }; 

          int   n1   =   arr1 . Length ; 
          int   n2   =   arr2 . Length ; 

          findCart ( arr1 ,   arr2 ,   n1 ,   n2 ); 
      } 
 }
```

## Tests

- [`Solution2159_CartesianProductTwoSets_Approach1Test.java`](../../../../../../test/java/gfg/combinatorial/gfg_2159_cartesian_product_two_sets/java/Solution2159_CartesianProductTwoSets_Approach1Test.java)
- [`Solution2159_CartesianProductTwoSets_Approach2Test.java`](../../../../../../test/java/gfg/combinatorial/gfg_2159_cartesian_product_two_sets/java/Solution2159_CartesianProductTwoSets_Approach2Test.java)
