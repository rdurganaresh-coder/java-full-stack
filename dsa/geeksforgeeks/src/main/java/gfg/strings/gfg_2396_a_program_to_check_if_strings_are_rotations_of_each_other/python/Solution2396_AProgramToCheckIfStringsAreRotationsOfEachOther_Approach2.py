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

def computeLPSArray(pat):
    n = len(pat)
    lps = [0] * n

    # length of the previous longest prefix suffix
    patLen = 0

    # lps[0] is always 0
    lps[0] = 0

    # loop calculates lps[i] for i = 1 to n-1
    i = 1
    while i < n:

        # if the characters match, increment len 
        # and extend the matching prefix
        if pat[i] == pat[patLen]:
            patLen += 1
            lps[i] = patLen
            i += 1

        # If there is a mismatch
        else:

            # If len is not zero, update len to
            # last known prefix length
            if patLen != 0:
                patLen = lps[patLen - 1]
            # No prefix matches, set lps[i] = 0
            # and move to the next character
            else:
                lps[i] = 0
                i += 1
    return lps


# function to check if s1 and s2 are rotations of each other
def areRotations(s1, s2):
    txt = s1 + s1
    pat = s2

    # search the pattern string s2 in the concatenation string 
    n = len(txt)
    m = len(pat)

    # create lps[] that will hold the longest prefix suffix
    # values for pattern
    lps = computeLPSArray(pat)

    i = 0 
    j = 0
    while i < n:
        if pat[j] == txt[i]:
            j += 1
            i += 1

        if j == m:
            return True

        # mismatch after j matches
        elif i < n and pat[j] != txt[i]:

            # do not match lps[0..lps[j-1]] characters,
            # they will match anyway
            if j != 0:
                j = lps[j - 1]
            else:
                i += 1
    return False

if __name__ == "__main__":
    s1 = "aab" 
    s2 = "aba"
    print("true" if areRotations(s1, s2) else "false")
