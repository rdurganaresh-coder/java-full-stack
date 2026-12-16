[← Back to topic](../../strings_README.md)

# Add N Binary Strings (Java)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/add-n-binary-strings/](https://www.geeksforgeeks.org/add-n-binary-strings/)

---

Given ****n binary strings**** , the task is to find their ****sum**** which is also a binary string.

****Examples:****

> ****Input:**** arr[] = ["1101", "111"]  
> ****Output:**** "10100"  
> ****Explanation:****  
> ![Add-two-binary-strings-using-Bit-by-Bit-addition](./images/gfg_2397_add_n_binary_strings_diagram_1.webp)  
> ****Input :**** arr[] = ["1", "10", "11"]  
> ****Output :**** "110" 

### [Approach] Bit-by-bit addition with carry

> A simple idea is to initialise ****res**** = "0" and preform addition of each string with ****res**** one by one. The value of ****res**** after adding all binary strings is the final answer.
> 
> For adding ****res**** and ****arr[i]**** , we use the approach used in [Add two binary strings](https://www.geeksforgeeks.org/dsa/program-to-add-two-binary-strings/).

  
**Output**

****Time Complexity**** : O(n * maxLen), where n is the size of the array and maxLen is maximum length of any binary string.  
****Auxiliary Space**** : O(maxLen), for result string.

---

## Java Solutions

### Approach 1 — [`Solution2397_AddNBinaryStrings.java`](./Solution2397_AddNBinaryStrings.java)

```java
import java.util.*;
// Java program to add n binary strings

public class Solution2397_AddNBinaryStrings {
  	
    // Function to trim leading zeros from a binary string
    static String trimLeadingZeros(String s) {

        // Find the position of the first '1'
        int firstOne = s.indexOf('1');
        return (firstOne == -1) ? "0"
                                : s.substring(firstOne);
    }

    // Function to add two binary strings 
    static String addTwoBinary(String s1, String s2) {
      
        // Trim Leading Zeros
        s1 = trimLeadingZeros(s1);
        s2 = trimLeadingZeros(s2);
        
        int n = s1.length();
        int m = s2.length();

        // Swap the strings if s1 is of smaller length
        if (n < m) {
            return addTwoBinary(s2, s1);
        }

        int j = m - 1;
        int carry = 0;
        StringBuilder result = new StringBuilder();

        // Traverse both strings from the end
        for (int i = n - 1; i >= 0; i--) {

            // Current bit of s1
            int bit1 = s1.charAt(i) - '0';
            int sum = bit1 + carry;

            // If there are remaining bits in s2, add them
            // to the sum
            if (j >= 0) {

                // Current bit of s2
                int bit2 = s2.charAt(j) - '0';
                sum += bit2;
                j--;
            }

            // Calculate the result bit and update carry
            int bit = sum % 2;
            carry = sum / 2;

            // Update the current bit in result
            result.append((char)(bit + '0'));
        }

        // If there's any carry left, update the result
        if (carry > 0)
            result.append('1');

        return result.reverse().toString();
    }
  
    // function to add n binary strings
    static String addBinary(String arr[]) {
        String res = "0";
        for (int i = 0; i < arr.length; i++) {
            res = addTwoBinary(res, arr[i]);
        }
        return res;
    }

    public static void main(String[] args) {
        String arr[] = {"1", "10", "11"};
        System.out.println(addBinary(arr));
    }
}
```

## Tests

- [`Solution2397_AddNBinaryStringsTest.java`](../../../../../../test/java/gfg/strings/gfg_2397_add_n_binary_strings/java/Solution2397_AddNBinaryStringsTest.java)
