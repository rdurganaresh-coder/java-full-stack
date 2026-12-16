[← Back to topic](../../bit_magic_README.md)

# A Boolean Array Puzzle (Java)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/a-boolean-array-puzzle/](https://www.geeksforgeeks.org/a-boolean-array-puzzle/)

---

__Input:__ A array arr[] of two elements having value 0 and 1  
 __Output:__ Make both elements 0. 

__Specifications:__ Following are the specifications to follow.

1) It is guaranteed that one element is 0 but we do not know its position.  
2) We can't say about another element it can be 0 or 1.  
3) We can only complement array elements, no other operation like and, or, multi, division, .... etc.  
4) We can't use if, else and loop constructs.  
5) Obviously, we can't directly assign 0 to array elements.

There are several ways we can do it as we are sure that always one Zero is there. Thanks to devendraiiit for suggesting following 3 methods.

****Method 1****

****Time Complexity:**** O(1)

****Auxiliary Space:**** O(1)

****Method 2****

****Time Complexity:**** O(1)

****Auxiliary Space:**** O(1)

  
****Method 3****  
This method doesn't even need complement. 

****Time Complexity:**** O(1)

****Auxiliary Space:**** O(1) 

****Method 4****  
Thanks to ****purvi**** for suggesting this method.

****Time Complexity:**** O(1)

****Auxiliary Space:**** O(1)

There may be many more methods.  
Please write comments if you find the above codes incorrect, or find other ways to solve the same problem.

---

## Java Solutions

### Approach 1 — [`Solution1850_ABooleanArrayPuzzle_Approach1.java`](./Solution1850_ABooleanArrayPuzzle_Approach1.java)

```java
import java.util.*;
import java.io.*;

public class Solution1850_ABooleanArrayPuzzle_Approach1{

public static void changeToZero(int a[]) 
{ 
    a[a[1]] = a[1 - a[1]]; 
} 

// Driver code
public static void main(String args[])
{ 
    int[] arr;
    arr = new int[2];
    arr[0] = 1;
    arr[1] = 0;
    changeToZero(arr); 
    
    System.out.println("arr[0]= " + arr[0]); 
    System.out.println("arr[1]= " + arr[1]); 
} 
}

// This code is contributed by rohitsingh07052
```

### Approach 2 — [`Solution1850_ABooleanArrayPuzzle_Approach2.java`](./Solution1850_ABooleanArrayPuzzle_Approach2.java)

```java
import java.util.*;
public class Solution1850_ABooleanArrayPuzzle_Approach2   { 

      public   static   void   changeToZero ( int []   a ) 
      { 
          a [ a [ 1 ]]   =   a [ 1   -   a [ 1 ]]; 
      } 

      // Driver code 
      public   static   void   Main () 
      { 
          int []   arr ; 
          arr   =   new   int [ 2 ]; 
          arr [ 0 ]   =   1 ; 
          arr [ 1 ]   =   0 ; 
          changeToZero ( arr ); 

          Console . WriteLine ( "arr[0]= "   +   arr [ 0 ]); 
          Console . WriteLine ( "arr[1]= "   +   arr [ 1 ]); 
      } 
 }
```

## Tests

- [`Solution1850_ABooleanArrayPuzzle_Approach1Test.java`](../../../../../../test/java/gfg/bit_magic/gfg_1850_a_boolean_array_puzzle/java/Solution1850_ABooleanArrayPuzzle_Approach1Test.java)
- [`Solution1850_ABooleanArrayPuzzle_Approach2Test.java`](../../../../../../test/java/gfg/bit_magic/gfg_1850_a_boolean_array_puzzle/java/Solution1850_ABooleanArrayPuzzle_Approach2Test.java)
