[← Back to Dynamic Programming](../../README.md)

# 🧩 #712 — Minimum ASCII Delete Sum for Two Strings (Python)

## 📖 Problem Statement

Given two strings `s1` and `s2`, return _the lowest**ASCII** sum of deleted characters to make two strings equal_.

**Example 1:**
    
    
    **Input:** s1 = "sea", s2 = "eat"
    **Output:** 231
    **Explanation:** Deleting "s" from "sea" adds the ASCII value of "s" (115) to the sum.
    Deleting "t" from "eat" adds 116 to the sum.
    At the end, both strings are equal, and 115 + 116 = 231 is the minimum sum possible to achieve this.
    

**Example 2:**
    
    
    **Input:** s1 = "delete", s2 = "leet"
    **Output:** 403
    **Explanation:** Deleting "dee" from "delete" to turn the string into "let",
    adds 100[d] + 101[e] + 101[e] to the sum.
    Deleting "e" from "leet" adds 101[e] to the sum.
    At the end, both strings are equal to "let", and the answer is 100+101+101+101 = 403.
    If instead we turned both strings into "lee" or "eet", we would get answers of 433 or 417, which are higher.
    

**Constraints:**

  * `1 <= s1.length, s2.length <= 1000`
  * `s1` and `s2` consist of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach1_test.py`](../../../../../../test/python/dp/lc_0712_minimum_ascii_delete_sum_for_two_strings/Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach1_test.py) · [`Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach2_test.py`](../../../../../../test/python/dp/lc_0712_minimum_ascii_delete_sum_for_two_strings/Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach2_test.py) · [`Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach3_test.py`](../../../../../../test/python/dp/lc_0712_minimum_ascii_delete_sum_for_two_strings/Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach3_test.py)

### 🐍 Python 1: Simple LCS Finding  — [`Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach1.py`](./Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach1.py)

#### 📝 Explanation

**Intuition**

This problem asks us to make two strings exactly the same by deleting characters.
Each deletion has a **cost equal to the ASCII value** of the deleted character, and our goal is to **minimize the total cost**.

A crucial shift in thinking makes this problem much easier:

Instead of focusing on which characters to delete, focus on which characters we **keep**.

If we choose a subsequence that appears in **both** strings:
- All characters not in that subsequence must be deleted
- The larger the ASCII sum of the kept subsequence, the smaller the total deletion cost

So the real objective becomes:

Find a common subsequence of s1 and s2 whose total ASCII value is as large as possible.

Once we know this value:
- Let total_ascii be the sum of ASCII values of all characters in s1 and s2
- Let keep be the ASCII sum of the best common subsequence

Then:

answer = total_ascii - 2 * keep

The factor 2 exists because the kept characters appear in both strings, so we avoid deleting them twice.

This turns the problem into a **weighted Longest Common Subsequence (LCS)** problem:
- Normal LCS maximizes length
- This problem maximizes ASCII value

---

**Approach**

We solve the problem using **Dynamic Programming**.

---

**DP State Definition**

Let dp[i][j] represent:

The maximum ASCII sum of a common subsequence between:
- the first i characters of s1
- the first j characters of s2

In simpler terms:
dp[i][j] answers
“What is the maximum ASCII value we can keep using prefixes s1 up to i and s2 up to j?”
This picture shows the populated matrix for "xabccde", "ace" test case.

---

**Transitions**

We iterate through both strings character by character.

**Case 1: Characters Match**

If s1[i - 1] equals s2[j - 1]:

We keep this character and increase the ASCII sum:

dp[i][j] = dp[i - 1][j - 1] + ASCII value of s1[i - 1]

Keeping matching characters is always optimal because they help both strings become equal.

---

**Case 2: Characters Do Not Match**

If s1[i - 1] does not equal s2[j - 1]:

We must skip one character:
- Skip from s1 → dp[i - 1][j]
- Skip from s2 → dp[i][j - 1]

We choose the option that preserves the higher ASCII sum:

dp[i][j] = max(dp[i - 1][j], dp[i][j - 1])

---

**Base Cases**

If either string is empty:

dp[0][j] = 0
dp[i][0] = 0

No common subsequence can exist when one string has length zero.

---

**Final Answer Computation**

After filling the DP table:
- dp[n][m] stores the maximum ASCII sum of a common subsequence
- Compute the total ASCII value of both strings
- Subtract twice the kept value

minimum delete sum = total_ascii - 2 * dp[n][m]

---

**Complexity**

- Time Complexity
O(n * m)
Each DP state is computed once.

- Space Complexity
O(n * m)
The DP table stores results for all prefix combinations.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-ascii-delete-sum-for-two-strings/solutions/7482069/)_

```python
class Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach1:
    def minimumDeleteSum(self, s1: str, s2: str) -> int:
        n, m = len(s1), len(s2)

        # dp[i][j] = maximum ASCII sum of common subsequence
        dp = [[0] * (m + 1) for _ in range(n + 1)]

        for i in range(n):
            for j in range(m):
                if s1[i] == s2[j]:
                    dp[i + 1][j + 1] = dp[i][j] + ord(s1[i])
                else:
                    dp[i + 1][j + 1] = max(dp[i][j + 1], dp[i + 1][j])

        total_ascii = sum(ord(c) for c in s1) + sum(ord(c) for c in s2)
        return total_ascii - 2 * dp[n][m]
```

### 🐍 Python 2: 【Video】Dynamic Programming — [`Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach2.py`](./Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach2.py)

#### 📝 Explanation

**Intuition**

Using dynamic programming to keep minimum ascll numbers.
This Python solution beats 89% and JavaScript beats 100%

---

**Solution Video**

**Please upvote for this article.**

**Subscribe to my channel from here. I have 236 videos as of July 31st**

---

**Approach**

This is based on Python solution. Other might be different a bit.

1. Initialize two variables `m` and `n` to store the lengths of `s1` and `s2`, respectively.
2. Create a list `dp` of size `(n + 1)` and initialize all elements to 0. This list will be used to store the minimum ASCII delete sums for various substrings of `s1` and `s2`.
3. Calculate the cumulative sum of ASCII values for the prefix of `s2` and store it in the `dp` list. Starting from `j = 1` to `n`, update `dp[j]` as `dp[j] = dp[j - 1] + ord(s2[j - 1])`. This step ensures that `dp[j]` will contain the cumulative sum of the ASCII values of characters in `s2` up to index `j`.
4. Iterate through each character in `s1` using a loop with index `i` from `1` to `m`.
5. Inside the loop for each `i`, store the previous value of `dp[0]` in a variable `prev`.
6. Update `dp[0]` with the cumulative sum of ASCII values of characters in `s1` up to index `i`. This step accounts for the case where `s1` is shorter than `s2`.
7. Now, iterate through each character in `s2` using a loop with index `j` from `1` to `n`.
8. Inside the inner loop for each `j`, store the current value of `dp[j]` in a variable `temp`.
9. Compare the `i`-th character of `s1` with the `j`-th character of `s2`.
10. If the characters match (`s1[i - 1] == s2[j - 1]`), update `dp[j]` with the value of `prev`. This means no deletion is required, and we copy the value from the diagonal cell `dp[i-1][j-1]`.
11. If the characters don't match, update `dp[j]` with the minimum of the following two options:
    a. Delete `s1[i-1]` and find the minimum delete sum for the remaining substrings `s1[0:i-2]` and `s2[0:j-1]`.
    b. Delete `s2[j-1]` and find the minimum delete sum for the remaining substrings `s1[0:i-1]` and `s2[0:j-2]`.
12. After updating `dp[j]`, set `prev` back to `temp` to prepare for the next iteration of the inner loop.
13. Once both the loops are finished, the final result is stored in `dp[n]`, which represents the minimum ASCII delete sum for the entire strings `s1` and `s2`.
14. Return the value of `dp[n]` as the result of the function.

**Complexity**

- Time complexity: O(m * n)
m is the length of string s1 and n is the length of string s2. The two nested loops (for i in range(1, m + 1): and for j in range(1, n + 1):) iterate through the dp array, updating each element. Since each loop runs m and n times, respectively, the overall time complexity is O(m * n).

- Space complexity: O(n)
The dp array is a one-dimensional array with a length of n + 1. Apart from the dp array, there are no additional data structures being used, so the space complexity is O(n).

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/minimum-ascii-delete-sum-for-two-strings/solutions/6280421/)_

```python
class Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach2:
    def minimumDeleteSum(self, s1: str, s2: str) -> int:
        m, n = len(s1), len(s2)
        dp = [0] * (n + 1)

        for j in range(1, n + 1):
            dp[j] = dp[j - 1] + ord(s2[j - 1])

        for i in range(1, m + 1):
            prev = dp[0]
            dp[0] += ord(s1[i - 1])

            for j in range(1, n + 1):
                temp = dp[j]

                if s1[i - 1] == s2[j - 1]:
                    dp[j] = prev
                else:
                    dp[j] = min(dp[j] + ord(s1[i - 1]), dp[j - 1] + ord(s2[j - 1]))

                prev = temp

        return dp[n]
```

### 🐍 Python 3: recursive/iterative DP/LCS|Beats 100% — [`Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach3.py`](./Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Done before, make the old codes more efficiently.

This is a question closed to find the longest common subsequence (LCS)!
[1143. Longest Common Subsequence
](https://leetcode.com/problems/longest-common-subsequence/solutions/3841276/c-recursive-iterative-dp-solutions/)
**Approach**

<!-- Describe your approach to solving the problem. -->
[Please Turn on English subtitles if neccessary]
In the approach, we used the usual process for LCS to compute the ascii sum for LCS. Use the following formula
$$
minimumDeleteSum=asciiSum(s1)+asciiSum(s2)-2\times asciiSum(LCS)
$$
which is very similar to the bascic property for finite sets
$$
|difference \ set|=|union|-|interesection|\\
=|s1|+|s2|-2|LCS|
$$
- Recursion with memo is presented
- iterative DP has 2 different versions which are all to reduce the space need; the one uses global variable dp with `&1` trick (same as `%2`) is slightly faster, probably for the reason that it doesn't  copy the current dp states to the previous dp states
- Python code is added in an iterative version
- C code is made in which the recurrence is using other direction; the forward loop is in use with 1-indexed dp array which runs in 3ms & beats 100%.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n1\cdot n2)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n1\cdot n2)\to O(\min(n1,n2))$$
**Code| recursion with memo|29ms**

**Code for iterative DP|C++ 7ms -> 2ms**

**Python|135ms Beats 99.85%**

**C code|3ms beats 100%**

_Explanation source: [original post](https://leetcode.com/problems/minimum-ascii-delete-sum-for-two-strings/solutions/7482009/)_

```python
class Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach3:
    def minimumDeleteSum(self, s1: str, s2: str) -> int:
        n1, n2=len(s1), len(s2)
        if n1<n2:
            return self.minimumDeleteSum(s2, s1)
        dp = [[0]*(n2+1) for _ in range(2)]
        for x in range(n1-1, -1, -1):
            par=x&1
            prev=1-par
            for y in range(n2-1, -1, -1):
                if s1[x]==s2[y]:
                    dp[par][y]=ord(s1[x]) + dp[prev][y+1]
                else:
                    dp[par][y]=max(dp[prev][y], dp[par][y+1])
        AsciiSum = 0
        for c in s1: AsciiSum += ord(c)
        for c in s2: AsciiSum += ord(c)

        return AsciiSum - 2*dp[0][0]
```
