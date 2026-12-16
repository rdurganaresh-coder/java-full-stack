[← Back to topic](../../strings_README.md)

# Add N Binary Strings (Python)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/add-n-binary-strings/](https://www.geeksforgeeks.org/add-n-binary-strings/)

---

Given ****n binary strings**** , the task is to find their ****sum**** which is also a binary string.

****Examples:****

> ****Input:**** arr[] = ["1101", "111"]  
> ****Output:**** "10100"  
> ****Explanation:****  
> ![Add-two-binary-strings-using-Bit-by-Bit-addition](../java/images/gfg_2397_add_n_binary_strings_diagram_1.webp)  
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

## Python Solutions

### Approach 1 — [`Solution2397_AddNBinaryStrings.py`](./Solution2397_AddNBinaryStrings.py)

```python
# Given n binary strings, the task is to find their sum which is also a binary string.
# Examples:
# Input:  arr = ["1101", "111"]Output: "10100"Explanation:Input : arr = ["1", "10", "11"]Output :
# "110"

# Python3 program to add n binary strings

def trimLeadingZeros(s):

    # Find the position of the first '1'
    firstOne = s.find('1')
    return s[firstOne:] if firstOne != -1 else "0"


# function to two binary strings 
def addTwoBinary(s1, s2):

    # Trim Leading Zeros
    s1 = trimLeadingZeros(s1)
    s2 = trimLeadingZeros(s2)

    n = len(s1)
    m = len(s2)

    # Swap the strings if s1 is of smaller length
    if n < m:
        s1, s2 = s2, s1
        n, m = m, n

    j = m - 1
    carry = 0
    result = []

    # Traverse both strings from the end
    for i in range(n - 1, -1, -1):

        # Current bit of s1
        bit1 = int(s1[i])
        bitSum = bit1 + carry

        # If there are remaining bits in s2
        # add them to the bitSum
        if j >= 0:
            # Current bit of s2
            bit2 = int(s2[j])
            bitSum += bit2
            j -= 1

        # Calculate the result bit and update carry
        bit = bitSum % 2
        carry = bitSum // 2

        # Update the current bit in result
        result.append(str(bit))

    # If there's any carry left, prepend it to the result
    if carry > 0:
        result.append('1')

    return ''.join(result[::-1])

# function to add n binary strings
def addBinary(arr):
    res = "0";
    for i in range(len(arr)):
        res = addTwoBinary(res, arr[i]);
    return res;

if __name__ == '__main__':  
    arr = ["1", "10", "11"];
    n = len(arr);
    print(addBinary(arr));
```

## Tests

- [`Solution2397_AddNBinaryStrings_test.py`](../../../../../../test/python/strings/gfg_2397_add_n_binary_strings/Solution2397_AddNBinaryStrings_test.py)
