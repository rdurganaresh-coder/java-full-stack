# Problem: 1 To N Bit Numbers With No Consecutive 1s In Binary Representation
# Source: https://www.geeksforgeeks.org/1-to-n-bit-numbers-with-no-consecutive-1s-in-binary-representation/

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
