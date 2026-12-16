[← Back to topic](../../bit_magic_README.md)

# 1 To N Bit Numbers With No Consecutive 1s In Binary Representation (Java)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/1-to-n-bit-numbers-with-no-consecutive-1s-in-binary-representation/](https://www.geeksforgeeks.org/1-to-n-bit-numbers-with-no-consecutive-1s-in-binary-representation/)

---

Given a number ****n**** , find all 1 to n bit numbers with no consecutive 1's in their binary representation. 

****Examples**** :

> ****Input:**** n = 3  
> ****Output:**** [1, 2, 4, 5]  
> ****Explanation:**** The binary representations of the numbers from 1 to 7 are 1, 10, 11, 100, 101, 110, and 111. Among these, 3 (11), 6 (110), and 7 (111) contain consecutive 1's.
> 
> ****Input:**** n = 2  
> ****Output:****[1, 2]  
> ****Explanation:**** The binary representations of the numbers from 1 to 3 are 1, 10, and 11. Among these, 3 (11) contains consecutive 1's in its binary representation.

[Try It Yourself![redirect icon](./images/gfg_1849_1_to_n_bit_numbers_with_no_consecutive_1s_in_binary_representation_diagram_1.svg)](https://www.geeksforgeeks.org/problems/numbers-with-alternative-1s4819/1)

Table of Content

  * [Naive Approach] Brute Force Check - O(2ⁿ × n) Time and O(2ⁿ) Space
  * [Expected Approach] DFS with Constraint - O(2ⁿ) Time and O(2ⁿ) Space

### [Naive Approach] Brute Force Check - O(2ⁿ × n) Time and O(2ⁿ) Space

> Generate all n-bit numbers from 0 to 2n \- 1. Check each number for consecutive 1's by scanning bits. 

  
**Output**

### [Expected Approach] DFS with Constraint - O(2ⁿ) Time and O(2ⁿ) Space

> Build n-bit numbers recursively. At each position, always place 0. Place 1 only if previous bit was 0. This avoids generating invalid numbers.

  * Start DFS with pos=0, prevBit=0, num=0
  * If pos == n, add num to answer
  * Place 0 at current position and recurse
  * If prevBit == 0, place 1 and recurse
  * Remove 0 from answer if positive numbers needed
  * Return answer

  
**Output**

---

## Java Solutions

### Approach 1 — [`Solution1849_Problem1ToNBitNumbersWithNoConsecutive1sInBinaryRepresentation_Approach1.java`](./Solution1849_Problem1ToNBitNumbersWithNoConsecutive1sInBinaryRepresentation_Approach1.java)

```java
import java.util.*;
import java.util.ArrayList;

public class Solution1849_Problem1ToNBitNumbersWithNoConsecutive1sInBinaryRepresentation_Approach1 {
    // Checks whether a number has consecutive 1's
    static boolean isValid(int num) {
        while (num > 0) {
            if ((num & 1) != 0 && (num & 2) != 0)
                return false;
            num >>= 1;
        }
        return true;
    }

    // Returns all n-bit numbers having no consecutive 1's
    static ArrayList<Integer> noConsecutiveOnes(int n) {
        ArrayList<Integer> ans = new ArrayList<Integer>();
        // Check every n-bit number
        for (int num = 0; num < (1 << n); num++) {
            if (isValid(num))
                ans.add(num);
        }
        // Remove 0 if only positive numbers are required
        ans.removeIf(x -> x == 0);
        return ans;
    }

    public static void main(String[] args) {
        int n = 3;
        ArrayList<Integer> ans = noConsecutiveOnes(n);
        for (int x : ans)
            System.out.print(x + " ");
    }
}
```

### Approach 2 — [`Solution1849_Problem1ToNBitNumbersWithNoConsecutive1sInBinaryRepresentation_Approach2.java`](./Solution1849_Problem1ToNBitNumbersWithNoConsecutive1sInBinaryRepresentation_Approach2.java)

```java
import java.util.*;
import java.util.ArrayList;

public class Solution1849_Problem1ToNBitNumbersWithNoConsecutive1sInBinaryRepresentation_Approach2 {
    
    // Build valid numbers one bit at a time
    static void dfs(int pos, int n, int prevBit, int num, ArrayList<Integer> ans) {
        // A complete n-bit number is formed
        if (pos == n) {
            ans.add(num);
            return;
        }
        
        // Place 0
        dfs(pos + 1, n, 0, num << 1, ans);
        
        // Place 1 only if previous bit is 0
        if (prevBit == 0) {
            dfs(pos + 1, n, 1, (num << 1) | 1, ans);
        }
    }
    
    // Returns all n-bit numbers having no consecutive 1's
    static ArrayList<Integer> noConsecutiveOnes(int n) {
        ArrayList<Integer> ans = new ArrayList<>();
        dfs(0, n, 0, 0, ans);
        
        // Remove 0 if only positive numbers are required
        ans.remove(Integer.valueOf(0));
        
        return ans;
    }
    
    public static void main(String[] args) {
        int n = 3;
        
        ArrayList<Integer> ans = noConsecutiveOnes(n);
        
        for (int x : ans) {
            System.out.print(x + " ");
        }
    }
}
```

## Tests

- [`Solution1849_Problem1ToNBitNumbersWithNoConsecutive1sInBinaryRepresentation_Approach1Test.java`](../../../../../../test/java/gfg/bit_magic/gfg_1849_1_to_n_bit_numbers_with_no_consecutive_1s_in_binary_representation/java/Solution1849_Problem1ToNBitNumbersWithNoConsecutive1sInBinaryRepresentation_Approach1Test.java)
- [`Solution1849_Problem1ToNBitNumbersWithNoConsecutive1sInBinaryRepresentation_Approach2Test.java`](../../../../../../test/java/gfg/bit_magic/gfg_1849_1_to_n_bit_numbers_with_no_consecutive_1s_in_binary_representation/java/Solution1849_Problem1ToNBitNumbersWithNoConsecutive1sInBinaryRepresentation_Approach2Test.java)
