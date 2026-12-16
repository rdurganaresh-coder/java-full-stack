[← Back to topic](../../strings_README.md)

# Alphanumeric Abbreviations Of A String (Python)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/alphanumeric-abbreviations-of-a-string/](https://www.geeksforgeeks.org/alphanumeric-abbreviations-of-a-string/)

---

Given a string of characters of length less than 10. We need to print all the alpha-numeric abbreviation of the string. The alpha-numeric abbreviation is in the form of characters mixed with the digits which is equal to the number of skipped characters of a selected substring. 

So, whenever a __substring of characters is skipped, you have to replace it with the digit denoting the number of characters in the substring.__ There may be any number of skipped substrings of a string. No two substrings should be adjacent to each other. Hence, ****no two digits are adjacent in the result.**** For a clearer idea, see the example. 

****Examples:****

> ****Input:**** ANKS   
> ****Output:****  
>  ANKS (nothing is replaced)  
> ANK1 (S is replaced)   
> AN1S (K is replaced)  
> AN2 (KS is replaced)  
> A1KS (N is replaced)  
> A1K1 (N and S are replaced)  
> A2S (NK is replaced)  
> A3 (NKS is replaced)  
> 1NKS (A is replaced)  
> 1NK1 (A and S are replaced)  
> 1N1S (A and N is replaced)  
> 1N2 (A and KS are replaced)  
> 2KS (AN is replaced)  
> 2K1 (AN and S is replaced)  
> 3S (ANK is replaced)  
> 4 (ANKS is replaced)
> 
> ****Input:**** ABC  
> ****Output:****   
> ABC  
> AB1   
> A1C   
> A2   
> 1BC   
> 1B1   
> 2C   
> 3  
> Note: 11C is not valid because no two digits should be adjacent,   
> 2C is the correct one because AB is a substring, not A and B individually

The idea is to start with an empty string. At every step, we have two choices.

  1. Consider character as it is.
  2. Add character to count. If there is no count, then use 1.

  

  
![COULD NOT LOAD IMAGE](../java/images/gfg_2399_alphanumeric_abbreviations_of_a_string_diagram_1.png)

You can see how each character can either add up to the result as a character or as a digit. This further gives rise to 2^n abbreviations at the end where n is the length of string. 

****Implementation:****

  
**Output**

Time Complexity: O(2^N), Where N is the length of the input string.   
Auxiliary Space: O(2^N)

### ****We can generate all these Abbreviations Iteratively too****

> ****Algorithm :**** 1\. Let string of length n = 3 , str = "ABC" binary value between 0 to 7 will helps in deciding which character to be used or which character will be replaced If for let say n = 6 , binary = 110 consider each binary bit position as index bit = 1 means it will be replaced and 0 means we are not changing that index character and 0 means it remain as it is

****Implementation:****

  
**Output**

****Time Complexity:**** O(2^N), Where N is the length of the input string.   
****Auxiliary Space:**** O(N), for storing strings in a temporary string.

---

## Python Solutions

### Approach 1 — [`Solution2399_AlphanumericAbbreviationsOfAString_Approach1.py`](./Solution2399_AlphanumericAbbreviationsOfAString_Approach1.py)

```python
# Given a string of characters of length less than 10. We need to print all the alpha-numeric
# abbreviation of the string. The alpha-numeric abbreviation is in the form of characters mixed with
# the digits which is equal to the number of skipped characters of a selected substring.
# So, whenever a substring of characters is skipped, you have to replace it with the digit denoting
# the number of characters in the substring. There may be any number of skipped substrings of a
# string. No two substrings should be adjacent to each other. Hence, no two digits are adjacent in the
# result. For a clearer idea, see the example.
# Examples:
# Input: ANKS Output:ANKS (nothing is replaced)ANK1 (S is replaced) AN1S (K is replaced)AN2  (KS is
# replaced)A1KS (N is replaced)A1K1 (N and S are replaced)A2S (NK is replaced)A3 (NKS is replaced)1NKS
# (A is replaced)1NK1 (A and S are replaced)1N1S (A and N is replaced)1N2 (A and KS are replaced)2KS
# (AN is replaced)2K1 (AN and S is replaced)3S (ANK is replaced)4 (ANKS is replaced)
# Input: ABCOutput: ABCAB1 A1C A2 1BC 1B1 2C 3Note: 11C is not valid because no two digits should be
# adjacent, 2C is the correct one because AB is a substring, not A and B individually
# The idea is to start with an empty string. At every step, we have two choices.
# Consider character as it is.
# Add character to count. If there is no count, then use 1.
# You can see how each character can either add up to the result as a character or as a digit. This
# further gives rise to 2^n abbreviations at the end where n is the length of string.
# Implementation:
# Time Complexity: O(2^N), Where N is the length of the input string. Auxiliary Space: O(2^N)
# Algorithm : 1. Let string of length n = 3 , str = "ABC" binary value between 0 to 7 will helps in
# deciding which character to be used or which character will be replaced If for let say n = 6 ,
# binary = 110 consider each binary bit position as index bit = 1 means it will be replaced and 0
# means we are not changing that index character and 0 means it remain as it is
# Implementation:
# Time Complexity: O(2^N), Where N is the length of the input string. Auxiliary Space: O(N), for
# storing strings in a temporary string.

# Python program to print all Alpha-Numeric Abbreviations
# of a String

# Recursive function to print the valid combinations
# s is string, st is resultant string
def printCompRec(s, index, max_index, st):

    # if the end of the string is reached
    if (index == max_index):
        print(st)
        return

    # push the current character to result
    st += s[index]

    # recur for the next [Using Char]
    printCompRec(s, index + 1, max_index, st)

    # remove the character from result
    st = st[0:len(st)-1]

    # set count of digits to 1
    count = 1

    # addition the adjacent digits
    if (len(st) > 0):

        if (ord(st[-1])>=ord('0') and ord(st[-1])<=ord('9')):

            # get the digit and increase the count
            count += (ord(st[-1]) - ord('0'))

            # remove the adjacent digit
            st = st[0:len(st)-1]

    # change count to a character
    to_print = chr(count + ord('0'))

    # add the character to result
    st += to_print

    # recur for this again [Using Count]
    printCompRec(s, index + 1, max_index, st)


# Wrapper function
def printComb(s):

    # if the string is empty
    if (len(s) == 0):
        return

    # Stores result strings one by one
    st = ""

    printCompRec(s, 0, len(s), st)

# driver function
Str = "GFG"
printComb(Str)

# This code is contributed by shinjanpatra
```

### Approach 2 — [`Solution2399_AlphanumericAbbreviationsOfAString_Approach2.py`](./Solution2399_AlphanumericAbbreviationsOfAString_Approach2.py)

```python
# Given a string of characters of length less than 10. We need to print all the alpha-numeric
# abbreviation of the string. The alpha-numeric abbreviation is in the form of characters mixed with
# the digits which is equal to the number of skipped characters of a selected substring.
# So, whenever a substring of characters is skipped, you have to replace it with the digit denoting
# the number of characters in the substring. There may be any number of skipped substrings of a
# string. No two substrings should be adjacent to each other. Hence, no two digits are adjacent in the
# result. For a clearer idea, see the example.
# Examples:
# Input: ANKS Output:ANKS (nothing is replaced)ANK1 (S is replaced) AN1S (K is replaced)AN2  (KS is
# replaced)A1KS (N is replaced)A1K1 (N and S are replaced)A2S (NK is replaced)A3 (NKS is replaced)1NKS
# (A is replaced)1NK1 (A and S are replaced)1N1S (A and N is replaced)1N2 (A and KS are replaced)2KS
# (AN is replaced)2K1 (AN and S is replaced)3S (ANK is replaced)4 (ANKS is replaced)
# Input: ABCOutput: ABCAB1 A1C A2 1BC 1B1 2C 3Note: 11C is not valid because no two digits should be
# adjacent, 2C is the correct one because AB is a substring, not A and B individually
# The idea is to start with an empty string. At every step, we have two choices.
# Consider character as it is.
# Add character to count. If there is no count, then use 1.
# You can see how each character can either add up to the result as a character or as a digit. This
# further gives rise to 2^n abbreviations at the end where n is the length of string.
# Implementation:
# Time Complexity: O(2^N), Where N is the length of the input string. Auxiliary Space: O(2^N)
# Algorithm : 1. Let string of length n = 3 , str = "ABC" binary value between 0 to 7 will helps in
# deciding which character to be used or which character will be replaced If for let say n = 6 ,
# binary = 110 consider each binary bit position as index bit = 1 means it will be replaced and 0
# means we are not changing that index character and 0 means it remain as it is
# Implementation:
# Time Complexity: O(2^N), Where N is the length of the input string. Auxiliary Space: O(N), for
# storing strings in a temporary string.

# Python code for above approach
def printans(Str):
    ans=""
    counter=0
    for ch in Str:
        if(ch=='-'):
            counter+=1
        else:
            if(counter>0):
                ans+=str(counter)
            counter=0
            ans+=ch

    if(counter>0):
        ans+=str(counter)

    print(ans)

#
Str = "ANKS"

n=len(Str)
limit=1<<n
for i in range(limit):
    counter,idx=i,0
    abb=""
    for b in range(n):
        bit=counter%2
        counter=counter//2
        if(bit==1):
            abb+="-"
        else:
            abb+=Str[idx]
        idx+=1
    printans(abb)


# This code is contributed by Pushpesh Raj.
```

## Tests

- [`Solution2399_AlphanumericAbbreviationsOfAString_Approach1_test.py`](../../../../../../test/python/strings/gfg_2399_alphanumeric_abbreviations_of_a_string/Solution2399_AlphanumericAbbreviationsOfAString_Approach1_test.py)
- [`Solution2399_AlphanumericAbbreviationsOfAString_Approach2_test.py`](../../../../../../test/python/strings/gfg_2399_alphanumeric_abbreviations_of_a_string/Solution2399_AlphanumericAbbreviationsOfAString_Approach2_test.py)
