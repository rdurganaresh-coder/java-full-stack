[← Back to topic](../../bit_magic_README.md)

# 1 To N Bit Numbers With No Consecutive 1s In Binary Representation (Python)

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

[Try It Yourself![redirect icon](../java/images/gfg_1849_1_to_n_bit_numbers_with_no_consecutive_1s_in_binary_representation_diagram_1.svg)](https://www.geeksforgeeks.org/problems/numbers-with-alternative-1s4819/1)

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

## Python Solutions

### Approach 1 — [`Solution1849_Problem1ToNBitNumbersWithNoConsecutive1sInBinaryRepresentation_Approach1.py`](./Solution1849_Problem1ToNBitNumbersWithNoConsecutive1sInBinaryRepresentation_Approach1.py)

```python
# Given a number n, find all 1 to n bit numbers with no consecutive 1's in their binary
# representation.
# Examples:
# Input: n = 3Output: [1, 2, 4, 5]Explanation: The binary representations of the numbers from 1 to 7
# are 1, 10, 11, 100, 101, 110, and 111. Among these, 3 (11), 6 (110), and 7 (111) contain consecutive
# 1's.
# Input: n = 2Output: [1, 2]Explanation: The binary representations of the numbers from 1 to 3 are 1,
# 10, and 11. Among these, 3 (11) contains consecutive 1's in its binary representation.
# Table of Content
# [Naive Approach] Brute Force Check - O(2n x n) Time and O(2n) Space
# [Expected Approach] DFS with Constraint - O(2n) Time and O(2n) Space

# Checks whether a number has consecutive 1's
def isValid(num):
    while (num > 0):
        if ((num & 1) and (num & 2)):
            return False
        num >>= 1
    return True

# Returns all n-bit numbers having no consecutive 1's
def noConsecutiveOnes(n):
    ans = []

    # Check every n-bit number
    for num in range(1 << n):
        if isValid(num):
            ans.append(num)

    # Remove 0 if only positive numbers are required
    if 0 in ans:
        ans.remove(0)

    return ans

if __name__ == "__main__":
    n = 3

    ans = noConsecutiveOnes(n)

    for x in ans:
        print(x, end=" ")
```

### Approach 2 — [`Solution1849_Problem1ToNBitNumbersWithNoConsecutive1sInBinaryRepresentation_Approach2.py`](./Solution1849_Problem1ToNBitNumbersWithNoConsecutive1sInBinaryRepresentation_Approach2.py)

```python
# Given a number n, find all 1 to n bit numbers with no consecutive 1's in their binary
# representation.
# Examples:
# Input: n = 3Output: [1, 2, 4, 5]Explanation: The binary representations of the numbers from 1 to 7
# are 1, 10, 11, 100, 101, 110, and 111. Among these, 3 (11), 6 (110), and 7 (111) contain consecutive
# 1's.
# Input: n = 2Output: [1, 2]Explanation: The binary representations of the numbers from 1 to 3 are 1,
# 10, and 11. Among these, 3 (11) contains consecutive 1's in its binary representation.
# Table of Content
# [Naive Approach] Brute Force Check - O(2n x n) Time and O(2n) Space
# [Expected Approach] DFS with Constraint - O(2n) Time and O(2n) Space

# Build valid numbers one bit at a time
def dfs(pos, n, prevBit, num, ans):
    # A complete n-bit number is formed
    if pos == n:
        ans.append(num)
        return

    # Place 0
    dfs(pos + 1, n, 0, num << 1, ans)

    # Place 1 only if previous bit is 0
    if prevBit == 0:
        dfs(pos + 1, n, 1, (num << 1) | 1, ans)

# Returns all n-bit numbers having no consecutive 1's
def noConsecutiveOnes(n):
    ans = []
    dfs(0, n, 0, 0, ans)

    # Remove 0 if only positive numbers are required
    if 0 in ans:
        ans.remove(0)

    return ans

if __name__ == "__main__":
    n = 3

    ans = noConsecutiveOnes(n)

    print(' '.join(map(str, ans)))
```

## Tests

- [`Solution1849_Problem1ToNBitNumbersWithNoConsecutive1sInBinaryRepresentation_Approach1_test.py`](../../../../../../test/python/bit_magic/gfg_1849_1_to_n_bit_numbers_with_no_consecutive_1s_in_binary_representation/Solution1849_Problem1ToNBitNumbersWithNoConsecutive1sInBinaryRepresentation_Approach1_test.py)
- [`Solution1849_Problem1ToNBitNumbersWithNoConsecutive1sInBinaryRepresentation_Approach2_test.py`](../../../../../../test/python/bit_magic/gfg_1849_1_to_n_bit_numbers_with_no_consecutive_1s_in_binary_representation/Solution1849_Problem1ToNBitNumbersWithNoConsecutive1sInBinaryRepresentation_Approach2_test.py)
