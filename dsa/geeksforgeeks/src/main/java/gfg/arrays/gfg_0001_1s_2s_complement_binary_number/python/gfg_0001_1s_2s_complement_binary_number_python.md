[← Back to topic](../../arrays_README.md)

# 1s 2s Complement Binary Number (Python)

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

## Python Solutions

### Approach 1 — [`Solution0001_Problem1s2sComplementBinaryNumber.py`](./Solution0001_Problem1s2sComplementBinaryNumber.py)

```python
# Given a binary number represented as a string, the task is to find its 1's complement and 2's
# complement.
# 1's complement is obtained by flipping every bit (0 -> 1 and 1 -> 0).
# 2's complement is obtained by adding 1 to the 1's complement.
# Examples:
# Input:s = "0111"Output:["1000", "1001"]
# Explanation:
# 1's Complement = 1000
# 2's Complement = 1001
# Input:s = "1100"Output:["0011", "0100"]
# Explanation:
# 1's Complement = 0011
# 2's Complement = 0100
# Traverse the binary string and flip every bit:
# Replace 0 with 1.
# Replace 1 with 0.
# Compute the 1's complement.
# Starting from the least significant bit (LSB), add 1.
# Propagate the carry until it becomes 0.
# If no 0 is found while adding 1, insert 1 at the beginning of the result.
# Algorithm
# Traverse the binary string and flip every bit to obtain the 1's complement.
# Copy the 1's complement.
# Traverse from right to left to add 1.
# If no 0 is found while adding, prepend 1.
# Return both complements.
# Output
# Time Complexity: O(n), as each bit is traversed at most twice-once to compute the 1's complement and
# once to add 1 for the 2's complement.
# Auxiliary Space: O(n), as an additional string or character array is used to store the complements.

# Python program to find 1's and 2's
# complement of a binary number

# Function to find 1's complement
def onesComplement(s):

    # Traverse each bit and flip it
    result = ""
    for c in s:
        if c == '0':
            result += '1'
        else:
            result += '0'

    return result


# Function to find 2's complement
def twosComplement(s):

    # Get 1's complement of the binary number
    result = list(onesComplement(s))

    carry = True

    # Add 1 to the 1's complement
    for i in range(len(result) - 1, -1, -1):

        if not carry:
            break

        # If we find '0', change it
        # to '1' and stop
        if result[i] == '0':
            result[i] = '1'
            carry = False

        # If we find '1', change it
        # to '0' and continue
        else:
            result[i] = '0'

    # If carry still remains,
    # add '1' at the beginning
    if carry:
        result.insert(0, '1')

    return "".join(result)


# Function to compute both 1's and 2's complements
def findComplement(s):

    # Compute 1's complement
    ones = onesComplement(s)

    # Compute 2's complement
    twos = twosComplement(s)

    return [ones, twos]


# Driver code
if __name__ == "__main__":

    s = "1001"

    result = findComplement(s)

    print(result[0], result[1])
```

## Tests

- [`Solution0001_Problem1s2sComplementBinaryNumber_test.py`](../../../../../../test/python/arrays/gfg_0001_1s_2s_complement_binary_number/Solution0001_Problem1s2sComplementBinaryNumber_test.py)
