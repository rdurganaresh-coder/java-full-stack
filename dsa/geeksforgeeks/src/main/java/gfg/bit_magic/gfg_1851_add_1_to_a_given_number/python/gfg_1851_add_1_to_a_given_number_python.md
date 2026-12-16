[← Back to topic](../../bit_magic_README.md)

# Add 1 To A Given Number (Python)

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

## Python Solutions

### Approach 1 — [`Solution1851_Add1ToAGivenNumber_Approach1.py`](./Solution1851_Add1ToAGivenNumber_Approach1.py)

```python
# Write a program to add one to a given number. The use of operators like '+', '-', '*', '/', '++',
# '--' ...etc are not allowed. Examples:
# Input:  12
# Output: 13
#
# Input:  6
# Output: 7
# Method: Adding 1 to a given number by importing add function and without using +,- etc.
# Time Complexity: O(1)Auxiliary Space: O(1)
# Method 1 To add 1 to a number x (say 0011000111), flip all the bits after the rightmost 0 bit (we
# get 0011000000). Finally, flip the rightmost 0 bit also (we get 0011001000) to get the answer.
# Time Complexity: O(log2n)Auxiliary Space: O(1)
# Method 2 We know that the negative number is represented in 2's complement form on most of the
# architectures. We have the following lemma hold for 2's complement representation of signed
# numbers.Say, x is numerical value of a number, then~x = -(x+1) [ ~ is for bitwise complement ](x +
# 1) is due to the addition of 1 in 2's complement conversionTo get (x + 1) apply negation once again.
# So, the final expression becomes (-(~x)).
# Time Complexity: O(1)Auxiliary Space: O(1)
# Example :
# Interpreting bits 1101 in 2's complement form yields numerical value as -(2^4 - 13) = -3. Applying
# '-' on the result leaves 3. The same analogy holds for decrement. Note that this method works only
# if the numbers are stored in 2's complement form.

# Python3 code to add 
# one to a given number 
def addOne(x) :

    m = 1;
    # Flip all the set bits
    # until we find a 0 
    while(x & m):
        x = x ^ m
        m <<= 1

    # flip the rightmost 
    # 0 bit 
    x = x ^ m
    return x

# Driver program
n = 13
print (addOne(n))

# This code is contributed by Prerna Saini.
```

### Approach 2 — [`Solution1851_Add1ToAGivenNumber_Approach2.py`](./Solution1851_Add1ToAGivenNumber_Approach2.py)

```python
# Write a program to add one to a given number. The use of operators like '+', '-', '*', '/', '++',
# '--' ...etc are not allowed. Examples:
# Input:  12
# Output: 13
#
# Input:  6
# Output: 7
# Method: Adding 1 to a given number by importing add function and without using +,- etc.
# Time Complexity: O(1)Auxiliary Space: O(1)
# Method 1 To add 1 to a number x (say 0011000111), flip all the bits after the rightmost 0 bit (we
# get 0011000000). Finally, flip the rightmost 0 bit also (we get 0011001000) to get the answer.
# Time Complexity: O(log2n)Auxiliary Space: O(1)
# Method 2 We know that the negative number is represented in 2's complement form on most of the
# architectures. We have the following lemma hold for 2's complement representation of signed
# numbers.Say, x is numerical value of a number, then~x = -(x+1) [ ~ is for bitwise complement ](x +
# 1) is due to the addition of 1 in 2's complement conversionTo get (x + 1) apply negation once again.
# So, the final expression becomes (-(~x)).
# Time Complexity: O(1)Auxiliary Space: O(1)
# Example :
# Interpreting bits 1101 in 2's complement form yields numerical value as -(2^4 - 13) = -3. Applying
# '-' on the result leaves 3. The same analogy holds for decrement. Note that this method works only
# if the numbers are stored in 2's complement form.

# Python3 code to add 1 to a given number

def addOne(x):
    return (-(~x));


# Driver program 
print(addOne(13))

# This code is contributed by Smitha Dinesh Semwal
```

## Tests

- [`Solution1851_Add1ToAGivenNumber_Approach1_test.py`](../../../../../../test/python/bit_magic/gfg_1851_add_1_to_a_given_number/Solution1851_Add1ToAGivenNumber_Approach1_test.py)
- [`Solution1851_Add1ToAGivenNumber_Approach2_test.py`](../../../../../../test/python/bit_magic/gfg_1851_add_1_to_a_given_number/Solution1851_Add1ToAGivenNumber_Approach2_test.py)
