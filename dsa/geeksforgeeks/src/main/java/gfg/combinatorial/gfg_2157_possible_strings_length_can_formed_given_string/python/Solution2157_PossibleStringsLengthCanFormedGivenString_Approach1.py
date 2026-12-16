# Problem: Possible Strings Length Can Formed Given String
# Source: https://www.geeksforgeeks.org/possible-strings-length-can-formed-given-string/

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
