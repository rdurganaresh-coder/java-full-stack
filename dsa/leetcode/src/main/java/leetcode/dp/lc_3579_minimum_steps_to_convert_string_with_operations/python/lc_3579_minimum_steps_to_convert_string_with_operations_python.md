[← Back to Dynamic Programming](../../README.md)

# 🧩 #3579 — Minimum Steps to Convert String with Operations (Python)

## 📖 Problem Statement

You are given two strings, `word1` and `word2`, of equal length. You need to transform `word1` into `word2`.

For this, divide `word1` into one or more **contiguous substrings**. For each substring `substr` you can perform the following operations:

  1. **Replace:** Replace the character at any one index of `substr` with another lowercase English letter.

  2. **Swap:** Swap any two characters in `substr`.

  3. **Reverse Substring:** Reverse `substr`.




Each of these counts as **one** operation and each character of each substring can be used in each type of operation at most once (i.e. no single index may be involved in more than one replace, one swap, or one reverse).

Return the **minimum number of operations** required to transform `word1` into `word2`.

**Example 1:**

**Input:** word1 = "abcdf", word2 = "dacbe"

**Output:** 4

**Explanation:**

Divide `word1` into `"ab"`, `"c"`, and `"df"`. The operations are:

  * For the substring `"ab"`, 
    * Perform operation of type 3 on `"ab" -> "ba"`.
    * Perform operation of type 1 on `"ba" -> "da"`.
  * For the substring `"c"` do no operations.
  * For the substring `"df"`, 
    * Perform operation of type 1 on `"df" -> "bf"`.
    * Perform operation of type 1 on `"bf" -> "be"`.



**Example 2:**

**Input:** word1 = "abceded", word2 = "baecfef"

**Output:** 4

**Explanation:**

Divide `word1` into `"ab"`, `"ce"`, and `"ded"`. The operations are:

  * For the substring `"ab"`, 
    * Perform operation of type 2 on `"ab" -> "ba"`.
  * For the substring `"ce"`, 
    * Perform operation of type 2 on `"ce" -> "ec"`.
  * For the substring `"ded"`, 
    * Perform operation of type 1 on `"ded" -> "fed"`.
    * Perform operation of type 1 on `"fed" -> "fef"`.



**Example 3:**

**Input:** word1 = "abcdef", word2 = "fedabc"

**Output:** 2

**Explanation:**

Divide `word1` into `"abcdef"`. The operations are:

  * For the substring `"abcdef"`, 
    * Perform operation of type 3 on `"abcdef" -> "fedcba"`.
    * Perform operation of type 2 on `"fedcba" -> "fedabc"`.



**Constraints:**

  * `1 <= word1.length == word2.length <= 100`
  * `word1` and `word2` consist only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3579_MinimumStepsToConvertStringWithOperations_Approach1_test.py`](../../../../../../test/python/dp/lc_3579_minimum_steps_to_convert_string_with_operations/Solution3579_MinimumStepsToConvertStringWithOperations_Approach1_test.py) · [`Solution3579_MinimumStepsToConvertStringWithOperations_Approach2_test.py`](../../../../../../test/python/dp/lc_3579_minimum_steps_to_convert_string_with_operations/Solution3579_MinimumStepsToConvertStringWithOperations_Approach2_test.py) · [`Solution3579_MinimumStepsToConvertStringWithOperations_Approach3_test.py`](../../../../../../test/python/dp/lc_3579_minimum_steps_to_convert_string_with_operations/Solution3579_MinimumStepsToConvertStringWithOperations_Approach3_test.py)

### 🐍 Python 1: [Python] DP, Edge counting — [`Solution3579_MinimumStepsToConvertStringWithOperations_Approach1.py`](./Solution3579_MinimumStepsToConvertStringWithOperations_Approach1.py)

#### 📝 Explanation

Let `dp[i]` be the answer for `S[i:]`.
Let's focus on making `S[i..j]` equal to `T[i..j]`.  Say column `k` is `(S[k], T[k])`.  A swap is possible when we have opposite columns like `(x,y), (y,x)`.

Therefore, if we have a `count` of columns, the number of swaps possible is a sum of `min(count[x,y], count[y,x])`.

_Explanation source: [original post](https://leetcode.com/problems/minimum-steps-to-convert-string-with-operations/solutions/6821998/)_

```python
class Solution3579_MinimumStepsToConvertStringWithOperations_Approach1:
    def minOperations(self, S, T):
        N = len(S)
        dp = [inf] * N + [0]

        for i in range(N - 1, -1, -1):
            for j in range(i, N):
                S1 = S[i:j+1]
                T1 = T[i:j+1]

                e1 = Counter(zip(S1, T1))
                m1 = sum(v for (a, b), v in e1.items() if a != b)
                s1 = sum(min(e1[a,b], e1[b,a]) for (a,b) in e1 if a < b)
                dp[i] = min(dp[i], m1 - s1 + dp[j + 1])

                e2 = Counter(zip(S1[::-1], T1))
                m2 = sum(v for (a, b), v in e2.items() if a != b)
                s2 = sum(min(e2[a,b], e2[b,a]) for (a,b) in e2 if a < b)
                dp[i] = min(dp[i], 1 + m2 - s2 + dp[j+1])

        return dp[0]
```

### 🐍 Python 2: Simple Python Solution - Beats 100% — [`Solution3579_MinimumStepsToConvertStringWithOperations_Approach2.py`](./Solution3579_MinimumStepsToConvertStringWithOperations_Approach2.py)

```python
class Solution3579_MinimumStepsToConvertStringWithOperations_Approach2:
    def minOperations(self, word1: str, word2: str) -> int:
        n = len(word1)
        dp = [float("inf")] * (n + 1)
        dp[0] = 0

        def bestSwap(substr1, substr2):
            mismatches = [i for i in range(len(substr1)) if substr1[i] != substr2[i]]
            used = set()
            swaps = 0
            for i in mismatches:
                if i in used:
                    continue
                for j in mismatches:
                    if j <= i or j in used:
                        continue
                    if substr1[i] == substr2[j] and substr1[j] == substr2[i]:
                        swaps += 1
                        used.add(i)
                        used.add(j)
                        break
            total = len(mismatches)
            repls = total - 2 * swaps
            return swaps + repls

        def cost(substr1, substr2):
            if substr1 == substr2:
                return 0
            c1 = bestSwap(substr1, substr2)
            ar = substr1[::-1]
            c2 = 1 + bestSwap(ar, substr2)
            return min(c1, c2)

        for i in range(1, n + 1):
            for j in range(i):
                c = cost(word1[j:i], word2[j:i])
                dp[i] = min(dp[i], dp[j] + c)

        return dp[n]
```

### 🐍 Python 3: DP || Python3 || O(n^3) — [`Solution3579_MinimumStepsToConvertStringWithOperations_Approach3.py`](./Solution3579_MinimumStepsToConvertStringWithOperations_Approach3.py)

#### 📝 Explanation

**🧠 Intuition**

Let dp[i] represent the minimum cost to transform the substring from index 0 to i.
For every possible substring (i, j) ending at index j, we update:
dp[j] = min(dp[j], dp[i-1] + solve(i, j))
Here, solve(i, j) is the transformation cost of converting the substring s[i..j] to the target string.

We can precompute all such substring values in a 2D array pre_compute[i][j] in O(n³) time. This makes the final DP implementation also O(n³).

The cost of transforming a substring is defined as:
min(solve(s1, s2), solve(reverse(s1), s2) + 1)
— where the extra +1 accounts for the cost of a reversal operation.

Its always better to swap 2 chars instead of replacing them entirely. So greedily try to swap as much as possible.

**💡 Approach**

The solve(s1, s2) function compares two strings and computes a cost based on mismatches.

- For each mismatch between s1[i] and s2[i], we define a pair (a, b) where:

   - a = s1[i] (current character)

   - b = s2[i] (expected character)

   - We track the frequency of each (a, b) pair using a hash map.

- The initial answer is the total number of mismatches.

- For each pair (a, b), if there exists a corresponding (b, a) in the map, we can reduce the cost from 2 to 1 by swapping these characters. We count such "swappable" pairs in a variable sub.

- The final answer becomes:
total_mismatches - sub // 2

**Complexity**

- Time complexity:
O(n^3)

- Space complexity:
O(n^2)

_Explanation source: [original post](https://leetcode.com/problems/minimum-steps-to-convert-string-with-operations/solutions/6923044/)_

```python
class Solution3579_MinimumStepsToConvertStringWithOperations_Approach3:
    def minOperations(self, word1: str, word2: str) -> int:
        n=len(word1)
        pre_compute=[[sys.maxsize]*n for _ in range(n)]
        def solve(s1,s2):
            want,sub,res=defaultdict(int),0,0
            for i in range(len(s1)):
                if s1[i]!=s2[i]: want[(s2[i],s1[i])]+=1
            for u,v in list(want.keys()):
                sub+=min(want[(u,v)],want[(v,u)])
                res+=want[(u,v)]
            return res-sub//2
        for i in range(n):
            for j in range(i,n):
                x=solve(word1[i:j+1],word2[i:j+1])
                y=solve(word1[i:j+1][::-1],word2[i:j+1])
                pre_compute[i][j]=min(x,y+1)
        dp=[sys.maxsize]*(n+1)
        dp[-1]=0
        for j in range(n):
            for i in range(j+1):
                dp[j]=min(dp[j],dp[i-1]+pre_compute[i][j])
        return dp[n-1]
```
