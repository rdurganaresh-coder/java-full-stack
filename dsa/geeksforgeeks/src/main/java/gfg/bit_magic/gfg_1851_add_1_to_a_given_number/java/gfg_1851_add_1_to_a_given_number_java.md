[← Back to topic](../../bit_magic_README.md)

# Add 1 To A Given Number (Java)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/add-1-to-a-given-number/](https://www.geeksforgeeks.org/add-1-to-a-given-number/)

---

Write a program to add one to a given number. The use of operators like '+', '-', '*', '/', '++', '--' ...etc are not allowed.   
**Examples:**
    
    
    Input:  12
    Output: 13
    
    Input:  6
    Output: 7 

**Method:** Adding 1 to a given number by importing add function and without using +,- etc. 

  
**Output**

**Time Complexity:** O(1)  
**Auxiliary Space:** O(1)

**Method 1**   
To add 1 to a number x (say 0011000111), flip all the bits after the rightmost 0 bit (we get 001100**0** 000). Finally, flip the rightmost 0 bit also (we get 0011001000) to get the answer.   

  
**Output**

**Time Complexity:** O(log2n)  
**Auxiliary Space:** O(1)

**Method 2**   
We know that the negative number is represented in 2's complement form on most of the architectures. We have the following lemma hold for 2's complement representation of signed numbers.  
Say, x is numerical value of a number, then  
**~x = -(x+1)** [ ~ is for bitwise complement ]  
(x + 1) is due to the addition of 1 in 2's complement conversion  
To get (x + 1) apply negation once again. So, the final expression becomes (-(~x)). 

  
**Output**

**Time Complexity:** O(1)  
**Auxiliary Space:** O(1)

**Example :**

Interpreting bits 1101 in 2's complement form yields numerical value as -(2^4 - 13) = -3. Applying '-' on the result leaves 3. The same analogy holds for decrement. Note that this method works only if the numbers are stored in 2's complement form.

---

## Java Solutions

### Approach 1 — [`Solution1851_Add1ToAGivenNumber_Approach1.java`](./Solution1851_Add1ToAGivenNumber_Approach1.java)

```java
import java.util.*;
import java.util.function.IntUnaryOperator;

public class Solution1851_Add1ToAGivenNumber_Approach1 {
  public static void main(String[] args) {
    // input
    int n = 6;

    // adding 1 to a given number and print the output
    // one line solution
    IntUnaryOperator addOne = x -> x + 1;
    System.out.println(addOne.applyAsInt(n));
  }
}
```

### Approach 2 — [`Solution1851_Add1ToAGivenNumber_Approach2.java`](./Solution1851_Add1ToAGivenNumber_Approach2.java)

```java
import java.util.*;
// Java code to add 
// one to a given number 
import java.io.*;
public class Solution1851_Add1ToAGivenNumber_Approach2 {

    static int addOne(int x)
    {
        int m = 1;
        
        // Flip all the set bits 
        // until we find a 0 
        while( (int)(x & m) >= 1)
        {
            x = x ^ m;
            m <<= 1;
        }
    
        // flip the rightmost 0 bit 
        x = x ^ m;
        return x;
    }
    
    /* Driver program to test above functions*/
    public static void main(String[] args)
    {
        System.out.println(addOne(13));
    }
}

// This code is contributed by prerna saini.
```

### Approach 3 — [`Solution1851_Add1ToAGivenNumber_Approach3.java`](./Solution1851_Add1ToAGivenNumber_Approach3.java)

```java
import java.util.*;
// Java code to Add 1 to a given number
import java.io.*;
public class Solution1851_Add1ToAGivenNumber_Approach3
{
    static int addOne(int x)
    {
         return (-(~x));
    }
    
    // Driver program
    public static void main(String[] args)
    {
        System.out.printf("%d", addOne(13));
    }
}

// This code is contributed 
// by Smitha Dinesh Semwal
```

### Approach 4 — [`Solution1851_Add1ToAGivenNumber_Approach4.java`](./Solution1851_Add1ToAGivenNumber_Approach4.java)

```java
import java.util.*;
public class Solution1851_Add1ToAGivenNumber_Approach4   { 

      static   int   addOne ( int   x ) 
      { 
          int   m   =   1 ; 
          
          // Flip all the set bits  
          // until we find a 0  
          while (   ( int )( x   &   m )   ==   1 ) 
          { 
              x   =   x   ^   m ; 
              m   <<=   1 ; 
          } 
      
          // flip the rightmost 0 bit  
          x   =   x   ^   m ; 
          return   x ; 
      } 
      
      // Driver code 
      public   static   void   Main () 
      { 
          Console . WriteLine ( addOne ( 13 )); 
      } 
 }
```

### Approach 5 — [`Solution1851_Add1ToAGivenNumber_Approach5.java`](./Solution1851_Add1ToAGivenNumber_Approach5.java)

```java
import java.util.*;
public class Solution1851_Add1ToAGivenNumber_Approach5 {
static   int   addOne(int   x) {
return(-(~ x));
}
// Driver program public   static   void   main(String[]   args) {
System .out .printf("%d" ,   addOne(13));
}

}
```

### Approach 6 — [`Solution1851_Add1ToAGivenNumber_Approach6.java`](./Solution1851_Add1ToAGivenNumber_Approach6.java)

```java
import java.util.*;
public class Solution1851_Add1ToAGivenNumber_Approach6 {
static   int   addOne(int   x) {
return(-(~ x));
}
// Driver program public   static   void   Main() {
Console .WriteLine(addOne(13));
}

}
```

## Tests

- [`Solution1851_Add1ToAGivenNumber_Approach1Test.java`](../../../../../../test/java/gfg/bit_magic/gfg_1851_add_1_to_a_given_number/java/Solution1851_Add1ToAGivenNumber_Approach1Test.java)
- [`Solution1851_Add1ToAGivenNumber_Approach2Test.java`](../../../../../../test/java/gfg/bit_magic/gfg_1851_add_1_to_a_given_number/java/Solution1851_Add1ToAGivenNumber_Approach2Test.java)
- [`Solution1851_Add1ToAGivenNumber_Approach3Test.java`](../../../../../../test/java/gfg/bit_magic/gfg_1851_add_1_to_a_given_number/java/Solution1851_Add1ToAGivenNumber_Approach3Test.java)
- [`Solution1851_Add1ToAGivenNumber_Approach4Test.java`](../../../../../../test/java/gfg/bit_magic/gfg_1851_add_1_to_a_given_number/java/Solution1851_Add1ToAGivenNumber_Approach4Test.java)
- [`Solution1851_Add1ToAGivenNumber_Approach5Test.java`](../../../../../../test/java/gfg/bit_magic/gfg_1851_add_1_to_a_given_number/java/Solution1851_Add1ToAGivenNumber_Approach5Test.java)
- [`Solution1851_Add1ToAGivenNumber_Approach6Test.java`](../../../../../../test/java/gfg/bit_magic/gfg_1851_add_1_to_a_given_number/java/Solution1851_Add1ToAGivenNumber_Approach6Test.java)
