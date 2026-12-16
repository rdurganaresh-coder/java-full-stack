[← Back to topic](../../arrays_README.md)

# 1s 2s Complement Binary Number (Java)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/1s-2s-complement-binary-number/](https://www.geeksforgeeks.org/1s-2s-complement-binary-number/)

---

Given a binary number represented as a string, the task is to find its 1's complement and 2's complement.

  * 1's complement is obtained by flipping every bit (0 -> 1 and 1 -> 0). 
  * 2's complement is obtained by adding 1 to the 1's complement.

****Examples:****

> ****Input:****` s = "0111"`  
> ****Output:****`["1000", "1001"]`
> 
> ****Explanation:****
> 
>   * 1's Complement = 1000
>   * 2's Complement = 1001
> 

> ****Input:****` s = "1100"`  
> ****Output:****`["0011", "0100"]`
> 
> ****Explanation:****
> 
>   * 1's Complement = 0011
>   * 2's Complement = 0100
> 

### 1's Complement

Traverse the binary string and flip every bit:

  * Replace 0 with 1. 
  * Replace 1 with 0.

### 2's Complement

  * Compute the 1's complement. 
  * Starting from the least significant bit (LSB), add 1. 
  * Propagate the carry until it becomes 0. 
  * If no 0 is found while adding 1, insert 1 at the beginning of the result.

****Algorithm****

  1. Traverse the binary string and flip every bit to obtain the 1's complement. 
  2. Copy the 1's complement. 
  3. Traverse from right to left to add ****1****. 
  4. If no ****0**** is found while adding, prepend ****1****. 
  5. Return both complements.

****Output****

****Time Complexity:**** O(n), as each bit is traversed at most twice—once to compute the 1's complement and once to add 1 for the 2's complement.

****Auxiliary Space:**** O(n), as an additional string or character array is used to store the complements.

---

## Java Solutions

### Approach 1 — [`Solution0001_Problem1s2sComplementBinaryNumber_Approach1.java`](./Solution0001_Problem1s2sComplementBinaryNumber_Approach1.java)

```java
// Java program to find 1's and 2's
// complement of a binary number

import java.util.*;

public class Solution0001_Problem1s2sComplementBinaryNumber_Approach1 {

    // Function to find 1's complement
    static String onesComplement(String s) {

        // Traverse each bit and flip it
        StringBuilder result = new StringBuilder(s);

        for (int i = 0; i < s.length(); i++) {
            if (result.charAt(i) == '0')
                result.setCharAt(i, '1');
            else
                result.setCharAt(i, '0');
        }

        return result.toString();
    }

    // Function to find 2's complement
    static String twosComplement(String s) {

        // Get 1's complement of the binary number
        StringBuilder result = new StringBuilder(onesComplement(s));

        boolean carry = true;

        // Add 1 to the 1's complement
        for (int i = result.length() - 1; i >= 0 && carry; i--) {

            // If we find '0', change it to '1'
            // and stop the addition
            if (result.charAt(i) == '0') {
                result.setCharAt(i, '1');
                carry = false;
            }

            // If we find '1', change it to '0'
            // and continue the carry
            else {
                result.setCharAt(i, '0');
            }
        }

        // If carry still remains,
        // add '1' at the beginning
        if (carry) {
            result.insert(0, '1');
        }

        return result.toString();
    }

    // Function to compute both 1's and 2's complements
    static String[] findComplement(String s) {

        // Compute 1's complement
        String ones = onesComplement(s);

        // Compute 2's complement
        String twos = twosComplement(s);

        return new String[] { ones, twos };
    }

    // Driver code
    public static void main(String[] args) {

        String s = "1001";

        String[] result = findComplement(s);

        System.out.println(result[0] + " " + result[1]);
    }
}
```

### Approach 2 — [`Solution0001_Problem1s2sComplementBinaryNumber_Approach2.java`](./Solution0001_Problem1s2sComplementBinaryNumber_Approach2.java)

```java
import java.util.*;
public class Solution0001_Problem1s2sComplementBinaryNumber_Approach2   { 

      // Function to find 1's complement 
      static   string   onesComplement ( string   s )   { 

          // Traverse each bit and flip it 
          char []   result   =   s . ToCharArray (); 

          for   ( int   i   =   0 ;   i   <   s . Length ;   i ++ )   { 
              if   ( result [ i ]   ==   '0' ) 
                  result [ i ]   =   '1' ; 
              else 
                  result [ i ]   =   '0' ; 
          } 

          return   new   string ( result ); 
      } 

      // Function to find 2's complement 
      static   string   twosComplement ( string   s )   { 

          // Get 1's complement of the binary number 
          char []   result   =   onesComplement ( s ). ToCharArray (); 

          bool   carry   =   true ; 

          // Add 1 to the 1's complement 
          for   ( int   i   =   result . Length   -   1 ;   i   >=   0   &&   carry ;   i -- )   { 

              // If we find '0', change it to '1' 
              // and stop the addition 
              if   ( result [ i ]   ==   '0' )   { 
                  result [ i ]   =   '1' ; 
                  carry   =   false ; 
              } 

              // If we find '1', change it to '0' 
              // and continue the carry 
              else   { 
                  result [ i ]   =   '0' ; 
              } 
          } 

          // If carry still remains, 
          // add '1' at the beginning 
          if   ( carry )   { 
              return   "1"   +   new   string ( result ); 
          } 

          return   new   string ( result ); 
      } 

      // Function to compute both 1's and 2's complements 
      static   string []   findComplement ( string   s )   { 

          // Compute 1's complement 
          string   ones   =   onesComplement ( s ); 

          // Compute 2's complement 
          string   twos   =   twosComplement ( s ); 

          return   new   string []   {   ones ,   twos   }; 
      } 

      // Driver code 
      public   static   void   Main ()   { 

          string   s   =   "1001" ; 

          string []   result   =   findComplement ( s ); 

          Console . WriteLine ( result [ 0 ]   +   " "   +   result [ 1 ]); 
      } 
 }
```

## Tests

- [`Solution0001_Problem1s2sComplementBinaryNumber_Approach1Test.java`](../../../../../../test/java/gfg/arrays/gfg_0001_1s_2s_complement_binary_number/java/Solution0001_Problem1s2sComplementBinaryNumber_Approach1Test.java)
- [`Solution0001_Problem1s2sComplementBinaryNumber_Approach2Test.java`](../../../../../../test/java/gfg/arrays/gfg_0001_1s_2s_complement_binary_number/java/Solution0001_Problem1s2sComplementBinaryNumber_Approach2Test.java)
