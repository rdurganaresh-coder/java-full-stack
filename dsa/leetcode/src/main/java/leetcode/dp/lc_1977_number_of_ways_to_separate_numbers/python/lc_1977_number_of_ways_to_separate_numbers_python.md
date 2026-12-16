[← Back to Dynamic Programming](../../README.md)

# 🧩 #1977 — Number of Ways to Separate Numbers (Python)

## 📖 Problem Statement

You wrote down many **positive** integers in a string called `num`. However, you realized that you forgot to add commas to separate the different numbers. You remember that the list of integers was **non-decreasing** and that **no** integer had leading zeros.

Return _the**number of possible lists of integers** that you could have written down to get the string _`num`. Since the answer may be large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** num = "327"
    **Output:** 2
    **Explanation:** You could have written down the numbers:
    3, 27
    327
    

**Example 2:**
    
    
    **Input:** num = "094"
    **Output:** 0
    **Explanation:** No numbers can have leading zeros and all numbers must be positive.
    

**Example 3:**
    
    
    **Input:** num = "0"
    **Output:** 0
    **Explanation:** No numbers can have leading zeros and all numbers must be positive.
    

**Constraints:**

  * `1 <= num.length <= 3500`
  * `num` consists of digits `'0'` through `'9'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1977_NumberOfWaysToSeparateNumbers_Approach1_test.py`](../../../../../../test/python/dp/lc_1977_number_of_ways_to_separate_numbers/Solution1977_NumberOfWaysToSeparateNumbers_Approach1_test.py) · [`Solution1977_NumberOfWaysToSeparateNumbers_Approach2_test.py`](../../../../../../test/python/dp/lc_1977_number_of_ways_to_separate_numbers/Solution1977_NumberOfWaysToSeparateNumbers_Approach2_test.py)

### 🐍 Python 1: 🧠 Bottoms-up Dynamic Programming | ⚡️ Most Optimal Approach | Python3 | Detailed Explanation 🎯 — [`Solution1977_NumberOfWaysToSeparateNumbers_Approach1.py`](./Solution1977_NumberOfWaysToSeparateNumbers_Approach1.py)

#### 📝 Explanation

**Intuition**

The problem requires us to find the number of ways to separate a string of digits into strictly increasing numbers. The key insight is that we can use dynamic programming to build our solution by considering each position as a potential starting point of a new number and leveraging previously computed results.

The main challenge lies in efficiently determining if the current number can be validly placed after the previous sequence of numbers. We need to handle three key cases:
1. Numbers of equal length (direct comparison)
2. Numbers of different lengths (automatically valid if lengths differ)
3. Leading zeros (invalid numbers)

**Detailed Approach**

**1. Dynamic Programming State**

* We use a 2D DP array where:
  * `dp[i][j]` represents the number of valid ways to form a sequence ending at position `j` when considering a number starting at position `i`
  * `i` represents the starting position of the current number
  * `j` represents the ending position (exclusive) of the current number

**2. Core Logic Breakdown**

The solution handles three critical cases:

**Case 1: Previous Length Numbers**

* This case carries forward all valid combinations from the previous length
* Essential for maintaining cumulative count of valid sequences

**Case 2: Equal Length Comparison**

* Compares numbers of equal length
* Ensures strictly increasing sequence
* Adds valid combinations from previous numbers

**Case 3: Different Length Numbers**

* Handles cases where current number has more digits
* Essential for catching valid sequences missed in previous cases
* Only needs to check one digit length difference due to Case 1

**3. Implementation Details**

* Initialize DP array with zeros: `dp = [[0]*(n+1) for _ in range(n)]`
* Skip numbers starting with '0': `if num[i] != "0"`
* Base case for first position: `if i == 0: dp[i][j] = 1`
* Final result is sum of all valid sequences mod 10^9 + 7

**Complexity Analysis**

**Time Complexity: O(n²)**

* We use a nested loop structure to fill the DP table
* For each position i, we consider all possible ending positions j
* String comparisons are O(1) amortized due to modern Python implementation

**Space Complexity: O(n²)**

* We use a 2D DP array of size n×(n+1)
* No additional significant space is used

**Code Walkthrough**

Let's analyze the solution with a simple example:

1. First digit (3):
   * Valid starting point
   * dp[0][1] = 1

2. Second digit (2):
   * Can form "3,2" → Invalid (not increasing)
   * dp[1][2] = 0

3. Third digit (7):
   * Can form "3,27" → Valid
   * Can form "32,7" → Valid
   * dp[2][3] gets contributions from both cases

The DP table gradually builds up all valid combinations while maintaining the strictly increasing constraint.

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-separate-numbers/solutions/6450704/)_

```python
class Solution1977_NumberOfWaysToSeparateNumbers_Approach1:
    def numberOfCombinations(self, num: str) -> int:
        n = len(num)
        MOD = 10**9 + 7
        dp = [[0]*(n+1) for _ in range(n)]
        for i in range(n): 
            if num[i] != "0": 
                for j in range(i+1, n+1): 
                    if i == 0: dp[i][j] = 1
                    else:
                        length = j-i
                        # Case 1: j-1 len number would be simply carry forward as that is a solved sub problem
                        dp[i][j] = dp[i][j-1]
                        # Case 2: if equal len num on left of i is <= right of i
                        if i-length >= 0 and num[i-length: i] <= num[i: j]: dp[i][j] += dp[i-length][i]
                        # Case 3: if 1 len smaller num of left of i > 1 len smaller num of right of i that means it wasn't considered in the previous sub problem but can be considered not as the cur number on the right side of i for which we are evaluating has more digits than on the left.
                        # You only have to check 1 digit because of Case 1
                        if i-length+1 >= 0 and num[i-length+1: i] > num[i: j-1]: dp[i][j] += dp[i-length+1][i]
        return sum(dp[i][n] for i in range(n)) % MOD
```

### 🐍 Python 2: 1977. Number of Ways to Separate Numbers (Python Solution) — [`Solution1977_NumberOfWaysToSeparateNumbers_Approach2.py`](./Solution1977_NumberOfWaysToSeparateNumbers_Approach2.py)

#### 📝 Explanation

**Intuition**

We need to split the string into positive integers such that:

No number has leading zeros.

The sequence is non-decreasing.

If we try all partitions directly, the complexity becomes too large.
Instead, we use dynamic programming.

Key observations:

A number with fewer digits is always smaller than a number with more digits.

If two numbers have the same length, we must compare them lexicographically.

We can precompute Longest Common Prefix (LCP) to compare two substrings in 𝑂(1).

We use prefix sums over DP states to optimize transitions.
**Approach**

1️⃣ LCP Precomputation
Let:

be the length of the longest common prefix of suffixes starting at i and j.

This allows comparing two equal-length substrings in constant time.

2️⃣ DP Definition

Conceptually:

= number of valid ways to split num[0..j]
where the last number starts at index i.

To optimize summation over previous starts, we maintain:

This lets us compute range sums in 𝑂(1).

3️⃣ Transition

For a current number starting at i and ending at j:

We consider:

- Shorter previous numbers → always valid.
- Equal-length previous number → compare using LCP.
- Add valid counts using prefix sums.

If `num[i] == '0'`, we cannot start a number there.

4️⃣ Final Answer

The result is:

which equals the sum of all valid partitions of the full string.

**Complexity**

1. Time Complexity: 𝑂(𝑛^2)

2. Space Complexity: 𝑂(𝑛^2)

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-separate-numbers/solutions/7584443/)_

```python
class Solution1977_NumberOfWaysToSeparateNumbers_Approach2:
    MOD = 1000000007

    def numberOfCombinations(self, num: str) -> int:
        n = len(num)  # length of the input string

        # If the entire string starts with '0',
        # then the first number would have a leading zero → invalid.
        if num[0] == '0':
            return 0

        # -------------------------------------------------------------------------- #
        # same[i][j] = LCP length of suffix starting at i and suffix starting at j   #
        # i.e., longest common prefix between:                                       #
        #   num[i:], num[j:]                                                         #
        #                                                                            #
        # This allows O(1) lexicographic comparison between two substrings.          #
        # -------------------------------------------------------------------------- #
        same = [[0 for _ in range(n + 1)] for _ in range(n + 1)]

        # Precompute LCP using bottom-up DP
        for i in range(n - 1, -1, -1):
            for j in range(n - 1, -1, -1):
                # Only need upper triangle (i <= j)
                # because we only compare previous segment with current segment
                # and previous always starts before current.
                if i <= j and num[i] == num[j]:
                    same[i][j] = same[i + 1][j + 1] + 1

        # ------------------------------------------------------------ #
        # True DP definition (conceptual):                             #
        #                                                              #
        # dp[i][j] = number of valid ways to split prefix num[0..j]    #
        #             such that the last number starts at index i      #
        #                                                              #
        # Instead of storing dp explicitly,                            #
        # we maintain prefix sums over i:                              #
        #                                                              #
        # pref[i][j] = dp[0][j] + dp[1][j] + ... + dp[i][j]            #
        #                                                              #
        # This lets us compute range sums in O(1).                     #
        # ------------------------------------------------------------ #
        pref = [[0 for _ in range(n)] for _ in range(n)]

        # Base case:
        # For j >= 0:
        # If last number starts at index 0,
        # there is exactly 1 way to form the prefix num[0..j]
        # (the whole substring itself).
        for j in range(n):
            pref[0][j] = 1

        # Iterate over possible start index of last number
        for i in range(1, n):

            # If num[i] == '0', we cannot start a number here
            # (leading zero not allowed).
            #
            # So dp[i][j] = 0 for all j.
            # Therefore pref[i][j] = pref[i-1][j].
            if num[i] == '0':
                for j in range(n):
                    pref[i][j] = pref[i - 1][j]
                continue

            # Now consider all possible end positions j >= i
            for j in range(i, n):

                length = j - i + 1   # length of current number
                prevStart = i - length  # start index of previous number (equal length case)

                count = 0  # this will compute dp[i][j]

                # --------------------------------------------------------- #
                # Case 1: previous number would start before index 0        #
                #                                                           #
                # That means current number is longer than entire prefix.   #
                # So all previous numbers are strictly shorter.             #
                #                                                           #
                # All shorter numbers are automatically smaller.            #
                # So sum over all dp[*][i-1].                               # 
                # --------------------------------------------------------- #
                if prevStart < 0:
                    count = pref[i - 1][i - 1]

                else:
                    # ----------------------------------------------------- #
                    # Case 2: previous number has strictly smaller length   #
                    #                                                       #
                    # Those are all numbers starting at indices:            #
                    # prevStart+1 ... i-1                                   #
                    #                                                       #
                    # Using prefix sums:                                    #
                    # pref[i-1][i-1] - pref[prevStart][i-1]                 #
                    # ----------------------------------------------------- #
                    count = (
                        (pref[i - 1][i - 1] - pref[prevStart][i - 1]) % self.MOD
                    )

                    # ------------------------------------------------ #
                    # Case 3: previous number has SAME length          #
                    #                                                  #
                    # Previous number = num[prevStart .. i-1]          #
                    # Current number  = num[i .. j]                    #
                    #                                                  # 
                    # Need to check:                                   #
                    # previous <= current                              #
                    #                                                  #
                    # Use LCP to compare in O(1)                       #
                    # ------------------------------------------------ #
                    commonLen = same[prevStart][i]

                    # If:
                    # 1) Entire length matches → numbers equal
                    # OR
                    # 2) First differing character makes previous smaller
                    if commonLen >= length or \
                       num[prevStart + commonLen] < num[i + commonLen]:

                        # Extract exactly dp[prevStart][i-1]
                        # from prefix sums.
                        #
                        # dp[prevStart][i-1] =
                        # pref[prevStart][i-1] -
                        # pref[prevStart-1][i-1]
                        #
                        if prevStart == 0:
                            cnt = pref[0][i - 1]
                        else:
                            cnt = (
                                (pref[prevStart][i - 1]
                                 - pref[prevStart - 1][i - 1]) % self.MOD
                            )

                        count = (count + cnt) % self.MOD

                # ---------------------------------------------------- #
                # Now update prefix sum:                               #
                #                                                      #
                # pref[i][j] = pref[i-1][j] + dp[i][j]                 #
                #                                                      #
                # where dp[i][j] = count                               #
                # ---------------------------------------------------- #
                pref[i][j] = (pref[i - 1][j] + count) % self.MOD

        # Final answer:
        # total ways to split entire string
        # = sum of dp[i][n-1] for all i
        # = pref[n-1][n-1]
        return pref[n - 1][n - 1]
```
