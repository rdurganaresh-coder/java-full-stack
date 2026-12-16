[← Back to topic](../../bit_magic_README.md)

# 1 N Bit Numbers No Consecutive 1s Binary Representation (Python)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/1-n-bit-numbers-no-consecutive-1s-binary-representation/](https://www.geeksforgeeks.org/1-n-bit-numbers-no-consecutive-1s-binary-representation/)

---

Given a number n, our task is to find all 1 to n bit numbers with no consecutive 1s in their binary representation.  
**Examples:**
    
    
    **Input:** N = 4
    **Output:** 1 2 4 5 8 9 10
    These are numbers with 1 to 4
    bits and no consecutive ones in
    binary representation.
    
    **Input:** n = 3
    **Output:** 1 2 4 5

**Approach:**

  1. There will be 2n numbers with number of bits from 1 to n.
  2. Iterate through all 2n numbers. For every number check if it contains consecutive set bits or not. To check, we do bitwise and of current number i and left-shifted i. If the bitwise and contains a non-zero bit (or its value is non-zero), then the given number contains consecutive set bits.

Below is the implementation of the above approach:

  
**Output**

_**Time Complexity:** O(2N)_  
_**Auxiliary Space:** O(1)_

---

## Python Solutions

### Approach 1 — [`Solution1848_Problem1NBitNumbersNoConsecutive1sBinaryRepresentation.py`](./Solution1848_Problem1NBitNumbersNoConsecutive1sBinaryRepresentation.py)

```python
# Given a number n, our task is to find all 1 to n bit numbers with no consecutive 1s in their binary
# representation.Examples:
# Input: N = 4
# Output: 1 2 4 5 8 9 10
# These are numbers with 1 to 4
# bits and no consecutive ones in
# binary representation.
#
# Input: n = 3
# Output: 1 2 4 5
# Approach:
# There will be 2n numbers with number of bits from 1 to n.
# Iterate through all 2n numbers. For every number check if it contains consecutive set bits or not.
# To check, we do bitwise and of current number i and left-shifted i. If the bitwise and contains a
# non-zero bit (or its value is non-zero), then the given number contains consecutive set bits.
# Below is the implementation of the above approach:
# Time Complexity: O(2N)Auxiliary Space: O(1)

# Python3 program to print all numbers upto 
# n bits with no consecutive set bits.

def printNonConsecutive(n):

    # Let us first compute  
    # 2 raised to power n.
    p = (1 << n)

    # loop 1 to n to check 
    # all the numbers
    for i in range(1, p):

        # A number i doesn't contain
        # consecutive set bits if
        # bitwise and of i and left
        # shifted i don't contain a
        # common set bit.
        if ((i & (i << 1)) == 0):
            print(i, end = " ")

# Driver code
n = 3
printNonConsecutive(n)

# This code is contributed by Anant Agarwal.
```

## Tests

- [`Solution1848_Problem1NBitNumbersNoConsecutive1sBinaryRepresentation_test.py`](../../../../../../test/python/bit_magic/gfg_1848_1_n_bit_numbers_no_consecutive_1s_binary_representation/Solution1848_Problem1NBitNumbersNoConsecutive1sBinaryRepresentation_test.py)
