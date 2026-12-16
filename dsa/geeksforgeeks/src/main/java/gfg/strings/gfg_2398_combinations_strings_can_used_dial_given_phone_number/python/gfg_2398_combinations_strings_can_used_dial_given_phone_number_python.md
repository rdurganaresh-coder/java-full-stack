[← Back to topic](../../strings_README.md)

# Combinations Strings Can Used Dial Given Phone Number (Python)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/combinations-strings-can-used-dial-given-phone-number/](https://www.geeksforgeeks.org/combinations-strings-can-used-dial-given-phone-number/)

---

Given a number, print all possible [combinations ](https://www.geeksforgeeks.org/maths/combinations-formula-with-examples/#:~:text=Different%20groups%20that%20can%20be,C\(n%2C%20r\).)of strings that can be used to dial the given number in a phone with following specifications. In the given phone, we can dial, 2 using A or B or C, 3 using D or E or F, ................... 8 using T or U or V, 9 using W or X or Y or Z, 1 using only 1 0 using 0. For example if 23, is the given phone number, the program should print AD, AE, AF, BD, BE, BF, CD, CE, CF

The idea is to store digit to characters mapping in hash map. The map stores all characters that can be used dial a digit. We place every possible character for current digit and recur for remaining digits. 

****Algorithm:****

  * Create a hash map with keys as digits from 0 to 9 and values as the set of characters associated with each digit.
  * Define a recursive function printStrings that takes four arguments:  
a. phNo - the input phone number  
b. i - the index of the current digit being processed  
c. hm - the hash map of digit to character sets  
d. str - the string of characters generated so far
  * Inside the printStrings function:  
a. Check if i has reached the end of the phone number. If yes, print the generated string and return.  
b. Get the set of characters associated with the current digit from the hash map.  
c. Iterate over each character in the set and:  
i. Append the character to the string str.  
ii. Recursively call the printStrings function for the next digit.  
iii. Remove the last character from the string str.
  * Define a function printStringForNumber that takes one argument:  
a. phNo - the input phone number
  * Inside the printStringForNumber function, call the printStrings function with the arguments phNo, 0, hm, and an empty string.

Below is Java implementation of this idea. 

****Implementation:****

  
**Output**

****Time Complexity : O(2^n),**** here n is length of string 

****Auxiliary Space : O(n)****

---

## Python Solutions

### Approach 1 — [`Solution2398_CombinationsStringsCanUsedDialGivenPhoneNumber.py`](./Solution2398_CombinationsStringsCanUsedDialGivenPhoneNumber.py)

```python
# Given a number, print all possible combinations of strings that can be used to dial the given number
# in a phone with following specifications. In the given phone, we can dial, 2 using A or B or C, 3
# using D or E or F, ................... 8 using T or U or V, 9 using W or X or Y or Z, 1 using only 1
# 0 using 0. For example if 23, is the given phone number, the program should print AD, AE, AF, BD,
# BE, BF, CD, CE, CF
# The idea is to store digit to characters mapping in hash map. The map stores all characters that can
# be used dial a digit. We place every possible character for current digit and recur for remaining
# digits.
# Algorithm:
# Create a hash map with keys as digits from 0 to 9 and values as the set of characters associated
# with each digit.
# Define a recursive function printStrings that takes four arguments:a. phNo - the input phone
# numberb. i - the index of the current digit being processedc. hm - the hash map of digit to
# character setsd. str - the string of characters generated so far
# Inside the printStrings function:a. Check if i has reached the end of the phone number. If yes,
# print the generated string and return.b. Get the set of characters associated with the current digit
# from the hash map.c. Iterate over each character in the set and:       i. Append the character to
# the string str.       ii. Recursively call the printStrings function for the next digit.      iii.
# Remove the last character from the string str.
# Define a function printStringForNumber that takes one argument:a. phNo - the input phone number
# Inside the printStringForNumber function, call the printStrings function with the arguments phNo, 0,
# hm, and an empty string.
# Below is Java implementation of this idea.
# Implementation:
# Time Complexity : O(2^n),  here n is length of string
# Auxiliary Space : O(n)

def print_strings(ph_no, i, hm, s):
    if i == len(ph_no):
        print(s, end=" ")
        return
    for c in hm[ph_no[i]]:
        print_strings(ph_no, i+1, hm, s+c)

def print_string_for_number(ph_no):
    hm = {
        '2': "ABC",
        '3': "DEF",
        '4': "GHI",
        '5': "JKL",
        '6': "MNO",
        '7': "PQRS",
        '8': "TUV",
        '9': "WXYZ",
        '1': "1",
        '0': "0"
    }
    s = ""
    print_strings(ph_no, 0, hm, s)

print_string_for_number("23")
```

## Tests

- [`Solution2398_CombinationsStringsCanUsedDialGivenPhoneNumber_test.py`](../../../../../../test/python/strings/gfg_2398_combinations_strings_can_used_dial_given_phone_number/Solution2398_CombinationsStringsCanUsedDialGivenPhoneNumber_test.py)
