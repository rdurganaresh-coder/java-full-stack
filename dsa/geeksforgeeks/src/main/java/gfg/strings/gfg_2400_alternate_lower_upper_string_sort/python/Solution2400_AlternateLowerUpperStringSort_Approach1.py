# Problem: Alternate Lower Upper String Sort
# Source: https://www.geeksforgeeks.org/alternate-lower-upper-string-sort/

# Given a string s consisting of uppercase and lowercase English letters, rearrange its characters
# according to the following rules:
# All uppercase letters must appear in sorted (ascending lexicographical) order among themselves.
# All lowercase letters must appear in sorted (ascending lexicographical) order among themselves.
# The output string should alternate between uppercase and lowercase letters whenever both are
# available.
# If one category (uppercase or lowercase) is exhausted before the other, append all remaining
# characters of the other category to the end of the string in sorted order.
# Return the resulting string.
# Examples:
# Input: s = "bAwutndekWEdkd"Output: "AbEdWddekkntuw"Explanation: The uppercase letters are A, E, W,
# which remain A, E, W after sorting. The lowercase letters become b, d, d, d, e, k, k, n, t, u, w
# after sorting. Alternate uppercase and lowercase while both are available to get AbEdWd. Once all
# uppercase letters are used, append the remaining lowercase letters in sorted order, resulting in
# AbEdWddekkntuw.
# Input: s = "AiBFR"Output: "AiBFR"Explanation: The uppercase letters are A, B, F, R, which are
# already sorted, and the lowercase letter is i. Alternating while both are available gives Ai. Since
# no lowercase letters remain, append the remaining uppercase letters in sorted order to obtain AiBFR.
# Table of Content
# [Naive Approach] Brute Force Approach - O(n * log n) Time and O(n) Space
# [Expected Approach] Frequency Counting - O(n) Time and O(1) Space

# Function to rearrange the string
def stringSort(s):

    # Stores uppercase and lowercase letters separately
    upper = []
    lower = []

    # Separate uppercase and lowercase characters
    for ch in s:
        if ch.isupper():
            upper.append(ch)
        else:
            lower.append(ch)

    # Sort both groups independently
    upper.sort()
    lower.sort()

    ans = []

    # Pointers for uppercase and lowercase lists
    i = j = 0

    # Alternate between uppercase and lowercase letters
    while i < len(upper) and j < len(lower):
        ans.append(upper[i])
        i += 1
        ans.append(lower[j])
        j += 1

    # Append remaining uppercase letters
    while i < len(upper):
        ans.append(upper[i])
        i += 1

    # Append remaining lowercase letters
    while j < len(lower):
        ans.append(lower[j])
        j += 1

    return "".join(ans)


# Driver code
if __name__ == "__main__":
    s = "bAwutndekWEdkd"
    print(stringSort(s))
