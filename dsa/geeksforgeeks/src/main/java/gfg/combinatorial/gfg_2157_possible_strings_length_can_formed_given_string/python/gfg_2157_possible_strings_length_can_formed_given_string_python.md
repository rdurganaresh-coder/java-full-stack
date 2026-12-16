[← Back to topic](../../combinatorial_README.md)

# Possible Strings Length Can Formed Given String (Python)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/possible-strings-length-can-formed-given-string/](https://www.geeksforgeeks.org/possible-strings-length-can-formed-given-string/)

---

Given a string of distinct characters, print all possible strings of any length that can be formed from given string characters. Examples:
    
    
    Input: abc  
    Output: a b c abc ab ac bc bac bca   
             cb ca ba cab cba acb  
    Input: abcd  
    Output: a b ab ba c ac ca bc cb abc acb bac  
             bca cab cba d ad da bd db abd adb bad   
             bda dab dba cd dc acd adc cad cda dac   
             dca bcd bdc cbd cdb dbc dcb abcd abdc   
             acbd acdb adbc adcb bacd badc bcad bcda   
             bdac bdca cabd cadb cbad cbda cdab cdba   
             dabc dacb dbac dbca dcab dcba   
    

****Approach 1:****

The generation of all strings include the following steps. 

1) [Generate all subsequences of given string](https://www.geeksforgeeks.org/dsa/subarraysubstring-vs-subsequence-and-programs-to-generate-them/). 

2) For every subsequence 'subs', print all permutations of 'subs'   
Below is C++ implementation. It uses [next_permutation function in C++](https://www.geeksforgeeks.org/cpp/lexicographically-next-permutation-in-cpp/). 

  
**Output**

****Time complexity: O(n * 2^n * n!)****  
****Auxiliary Space : O(2^n * n)****

****Approach 2 :****

>   * Generate all possible combinations of the given string using a bitmask.
>   * For each combination, generate all possible permutations of the characters in that combination.
>   * Print each permutation.
> 

Below is the code for the above approach:

  
**Output**

****Time complexity :**** O(n * 2^n * n!)

****Auxiliary Space :**** O(n)

---

## Python Solutions

### Approach 1 — [`Solution2157_PossibleStringsLengthCanFormedGivenString_Approach1.py`](./Solution2157_PossibleStringsLengthCanFormedGivenString_Approach1.py)

```python
# Given a string of distinct characters, print all possible strings of any length that can be formed
# from given string characters. Examples:
# Input: abcOutput: a b c abc ab ac bc bac bca          cb ca ba cab cba acbInput: abcdOutput: a b ab
# ba c ac ca bc cb abc acb bac         bca cab cba d ad da bd db abd adb bad          bda dab dba cd
# dc acd adc cad cda dac          dca bcd bdc cbd cdb dbc dcb abcd abdc          acbd acdb adbc adcb
# bacd badc bcad bcda          bdac bdca cabd cadb cbad cbda cdab cdba          dabc dacb dbac dbca
# dcab dcba
# Approach 1:
# The generation of all strings include the following steps.
# 1) Generate all subsequences of given string.
# 2) For every subsequence 'subs', print all permutations of 'subs' Below is C++ implementation. It
# uses next_permutation function in C++.
# Time complexity: O(n * 2^n * n!)Auxiliary Space : O(2^n * n)
# Approach 2 :
# Generate all possible combinations of the given string using a bitmask.
# For each combination, generate all possible permutations of the characters in that combination.
# Print each permutation.
# Below is the code for the above approach:
# Time complexity : O(n * 2^n * n!)
# Auxiliary Space : O(n)

# Python3 code to generate all possible strings
# that can be formed from given string 
from itertools import permutations 

def printAll( st):

    # Number of subsequences is (2**n -1)
    n = len(st)
    opsize = pow(2, n)

    # Generate all subsequences of a given string.
    #  using counter 000..1 to 111..1
    for counter in range(1, opsize):

        subs = ""
        for j in range(n):

            # Check if jth bit in the counter is set
            #   If set then print jth element from arr[] 
            if (counter & (1<<j)):
                subs += (st[j])

        # Print all permutations of current subsequence 
        perm = permutations(subs)

        for i in perm:
            print(''.join(i),end=" ")

# Driver program
if __name__ == "__main__":

    st = "abc"
    printAll((st))

# This code is contributed by chitranayal
```

### Approach 2 — [`Solution2157_PossibleStringsLengthCanFormedGivenString_Approach2.py`](./Solution2157_PossibleStringsLengthCanFormedGivenString_Approach2.py)

```python
# Given a string of distinct characters, print all possible strings of any length that can be formed
# from given string characters. Examples:
# Input: abcOutput: a b c abc ab ac bc bac bca          cb ca ba cab cba acbInput: abcdOutput: a b ab
# ba c ac ca bc cb abc acb bac         bca cab cba d ad da bd db abd adb bad          bda dab dba cd
# dc acd adc cad cda dac          dca bcd bdc cbd cdb dbc dcb abcd abdc          acbd acdb adbc adcb
# bacd badc bcad bcda          bdac bdca cabd cadb cbad cbda cdab cdba          dabc dacb dbac dbca
# dcab dcba
# Approach 1:
# The generation of all strings include the following steps.
# 1) Generate all subsequences of given string.
# 2) For every subsequence 'subs', print all permutations of 'subs' Below is C++ implementation. It
# uses next_permutation function in C++.
# Time complexity: O(n * 2^n * n!)Auxiliary Space : O(2^n * n)
# Approach 2 :
# Generate all possible combinations of the given string using a bitmask.
# For each combination, generate all possible permutations of the characters in that combination.
# Print each permutation.
# Below is the code for the above approach:
# Time complexity : O(n * 2^n * n!)
# Auxiliary Space : O(n)

def print_all(str):
    n = len(str)

    # Total number of possible combinations
    combos = (1 << n)

    # Generate all possible combinations
    for i in range(1, combos):
        curr_combination = ""

        # Generate current combination
        # using bitmask
        for j in range(n):
            if i & (1 << j):
                curr_combination += str[j]

        # Generate all possible permutations
        # of the current combination
        curr_combination = sorted(curr_combination)
        from itertools import permutations
        for perm in permutations(curr_combination):
            print("".join(perm), end=" ")


def main():
    str = "abc"
    print_all(str)


if __name__ == "__main__":
    main()
```

## Tests

- [`Solution2157_PossibleStringsLengthCanFormedGivenString_Approach1_test.py`](../../../../../../test/python/combinatorial/gfg_2157_possible_strings_length_can_formed_given_string/Solution2157_PossibleStringsLengthCanFormedGivenString_Approach1_test.py)
- [`Solution2157_PossibleStringsLengthCanFormedGivenString_Approach2_test.py`](../../../../../../test/python/combinatorial/gfg_2157_possible_strings_length_can_formed_given_string/Solution2157_PossibleStringsLengthCanFormedGivenString_Approach2_test.py)
