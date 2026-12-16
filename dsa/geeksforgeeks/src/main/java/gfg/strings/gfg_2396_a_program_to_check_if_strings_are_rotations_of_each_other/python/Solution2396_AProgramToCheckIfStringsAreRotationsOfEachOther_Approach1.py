# Problem: A Program To Check If Strings Are Rotations Of Each Other
# Source: https://www.geeksforgeeks.org/a-program-to-check-if-strings-are-rotations-of-each-other/

# Given two strings s1 and s2 of equal length, determine whether s2 is a rotation of s1.A string is
# said to be a rotation of another if it can be obtained by shifting some leading characters of the
# original string to its end without changing the order of characters.
# Examples:
# Input: s1 = "abcd", s2 = "cdab"Output: trueExplanation: After 2 right rotations, s1 will become
# equal to s2.
# Input: s1 = "aab", s2 = "aba"Output: trueExplanation: After 1 left rotation, s1 will become equal to
# s2.
# Input: s1 = "abcd", s2 = "acbd"Output: falseExplanation: Strings are not rotations of each other.
# Table of Content
# [Naive Approach] Generate All Rotations - O(n^2) Time and O(1) Space
# [Expected Approach] KMP Algorithm - O(n) Time and O(n) Space

def areRotations(s1, s2):
    n = len(s1)

    # generate and check all possible rotations of s1
    for _ in range(n):

        # if current rotation is equal to s2 return true
        if s1 == s2:
            return True

        # Right rotate s1
        s1 = s1[-1] + s1[:-1]

    return False

if __name__ == "__main__":
    s1 = "aab"
    s2 = "aba"

    print("true" if areRotations(s1, s2) else "false")
