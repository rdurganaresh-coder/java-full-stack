[← Back to topic](../../strings_README.md)

# Alternate Lower Upper String Sort (Python)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/alternate-lower-upper-string-sort/](https://www.geeksforgeeks.org/alternate-lower-upper-string-sort/)

---

Given a string ****s**** consisting of uppercase and lowercase English letters, ****rearrange**** its characters according to the following rules:

  * All uppercase letters must appear in sorted (ascending lexicographical) order among themselves.
  * All lowercase letters must appear in sorted (ascending lexicographical) order among themselves.
  * The output string should alternate between uppercase and lowercase letters whenever both are available.
  * If one category (uppercase or lowercase) is exhausted before the other, append all remaining characters of the other category to the end of the string in sorted order.

Return the resulting string.

****Examples:****

> ****Input:**** s = "bAwutndekWEdkd"  
> ****Output:**** "AbEdWddekkntuw"  
> ****Explanation:**** The uppercase letters are A, E, W, which remain A, E, W after sorting. The lowercase letters become b, d, d, d, e, k, k, n, t, u, w after sorting. Alternate uppercase and lowercase while both are available to get AbEdWd. Once all uppercase letters are used, append the remaining lowercase letters in sorted order, resulting in AbEdWddekkntuw.
> 
> ****Input:**** s = "AiBFR"  
> ****Output:**** "AiBFR"  
> ****Explanation:**** The uppercase letters are A, B, F, R, which are already sorted, and the lowercase letter is i. Alternating while both are available gives Ai. Since no lowercase letters remain, append the remaining uppercase letters in sorted order to obtain AiBFR.

[Try It Yourself![redirect icon](../java/images/gfg_2400_alternate_lower_upper_string_sort_diagram_1.svg)](https://www.geeksforgeeks.org/problems/unusual-string-sort0405/1)

Table of Content

  * [Naive Approach] Brute Force Approach - O(n * log n) Time and O(n) Space
  * [Expected Approach] Frequency Counting - O(n) Time and O(1) Space

### [Naive Approach] Brute Force Approach - O(n * log n) Time and O(n) Space

> Since the uppercase and lowercase letters need to be sorted independently, the idea is to first separate them into two different strings. After sorting both strings individually, we simply merge them by alternately picking one uppercase letter and one lowercase letter. If either group gets exhausted, append all remaining characters from the other group.

  * Traverse the given string and store uppercase letters in one string and lowercase letters in another.
  * Sort both strings in ascending lexicographical order. 
  * Initialize two pointers to traverse the sorted uppercase and lowercase strings. 
  * Alternately append one uppercase letter and one lowercase letter while both are available. 
  * Append the remaining characters from the non-empty string. 
  * Return the resulting string.

  
**Output**

### [Expected Approach] Frequency Counting - O(n) Time and O(1) Space

> The idea is to first count frequencies of lower case and upper case letters using two arrays of size 26. Then reconstruct the answer by alternately picking the smallest available uppercase and lowercase letters. If one category is exhausted, append the remaining characters of the other category in sorted order.

  * Create two frequency arrays of size 26 to count uppercase and lowercase letters separately.
  * Traverse the string and update the corresponding frequency array for each character. 
  * Maintain two pointers to track the current uppercase and lowercase characters. 
  * Alternately append the smallest available uppercase and lowercase characters, decreasing their frequencies after each use. 
  * Skip characters whose frequency becomes zero and continue until both frequency arrays are fully processed. 
  * Return the constructed string.

  
**Output**

---

## Python Solutions

### Approach 1 — [`Solution2400_AlternateLowerUpperStringSort_Approach1.py`](./Solution2400_AlternateLowerUpperStringSort_Approach1.py)

```python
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
```

### Approach 2 — [`Solution2400_AlternateLowerUpperStringSort_Approach2.py`](./Solution2400_AlternateLowerUpperStringSort_Approach2.py)

```python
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

    # Stores the frequency of uppercase characters
    upper = [0] * 26

    # Stores the frequency of lowercase characters
    lower = [0] * 26

    # Count the frequency of each uppercase and lowercase character
    for ch in s:
        if ch.isupper():
            upper[ord(ch) - ord('A')] += 1
        else:
            lower[ord(ch) - ord('a')] += 1

    ans = []

    # Pointers to the current uppercase and lowercase characters
    i = j = 0

    # Alternate between uppercase and lowercase letters
    while i < 26 or j < 26:

        # Find the next available uppercase character
        while i < 26 and upper[i] == 0:
            i += 1

        # Append the uppercase character if available
        if i < 26:
            ans.append(chr(ord('A') + i))
            upper[i] -= 1

        # Find the next available lowercase character
        while j < 26 and lower[j] == 0:
            j += 1

        # Append the lowercase character if available
        if j < 26:
            ans.append(chr(ord('a') + j))
            lower[j] -= 1

    return "".join(ans)


# Driver code
if __name__ == "__main__":
    s = "bAwutndekWEdkd"

    print(stringSort(s))
```

## Tests

- [`Solution2400_AlternateLowerUpperStringSort_Approach1_test.py`](../../../../../../test/python/strings/gfg_2400_alternate_lower_upper_string_sort/Solution2400_AlternateLowerUpperStringSort_Approach1_test.py)
- [`Solution2400_AlternateLowerUpperStringSort_Approach2_test.py`](../../../../../../test/python/strings/gfg_2400_alternate_lower_upper_string_sort/Solution2400_AlternateLowerUpperStringSort_Approach2_test.py)
