[← Back to Dynamic Programming](../../README.md)

# 🧩 #1888 — Minimum Number of Flips to Make the Binary String Alternating (Python)

## 📖 Problem Statement

You are given a binary string `s`. You are allowed to perform two types of operations on the string in any sequence:

  * **Type-1: Remove** the character at the start of the string `s` and **append** it to the end of the string.
  * **Type-2: Pick** any character in `s` and **flip** its value, i.e., if its value is `'0'` it becomes `'1'` and vice-versa.



Return _the**minimum** number of **type-2** operations you need to perform_ _such that_`s` _becomes**alternating**._

The string is called **alternating** if no two adjacent characters are equal.

  * For example, the strings `"010"` and `"1010"` are alternating, while the string `"0100"` is not.



**Example 1:**
    
    
    **Input:** s = "111000"
    **Output:** 2
    **Explanation** : Use the first operation two times to make s = "100011".
    Then, use the second operation on the third and sixth elements to make s = "10 _1_ 01 _0_ ".
    

**Example 2:**
    
    
    **Input:** s = "010"
    **Output:** 0
    **Explanation** : The string is already alternating.
    

**Example 3:**
    
    
    **Input:** s = "1110"
    **Output:** 1
    **Explanation** : Use the second operation on the second element to make s = "1 _0_ 10".
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s[i]` is either `'0'` or `'1'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach1_test.py`](../../../../../../test/python/dp/lc_1888_minimum_number_of_flips_to_make_the_binary_string_alternating/Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach1_test.py) · [`Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach2_test.py`](../../../../../../test/python/dp/lc_1888_minimum_number_of_flips_to_make_the_binary_string_alternating/Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach2_test.py) · [`Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach3_test.py`](../../../../../../test/python/dp/lc_1888_minimum_number_of_flips_to_make_the_binary_string_alternating/Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach1.py`](./Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach1.py)

```python
class Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach1:
    def minFlips(self, s: str) -> int:
        # Characteristic function
        I = lambda ch, x: int(ord(ch) - ord("0") == x)

        n = len(s)
        pre = [[0, 0] for _ in range(n)]
        # Note the boundary case when i=0
        for i in range(n):
            pre[i][0] = (0 if i == 0 else pre[i - 1][1]) + I(s[i], 1)
            pre[i][1] = (0 if i == 0 else pre[i - 1][0]) + I(s[i], 0)

        ans = min(pre[n - 1][0], pre[n - 1][1])
        if n % 2 == 1:
            # If n is an odd number, it is also necessary to calculate suf
            suf = [[0, 0] for _ in range(n)]
            # Note the boundary case when i = n - 1
            for i in range(n - 1, -1, -1):
                suf[i][0] = (0 if i == n - 1 else suf[i + 1][1]) + I(s[i], 1)
                suf[i][1] = (0 if i == n - 1 else suf[i + 1][0]) + I(s[i], 0)

            for i in range(n - 1):
                ans = min(ans, pre[i][0] + suf[i + 1][0])
                ans = min(ans, pre[i][1] + suf[i + 1][1])

        return ans
```

### 🐍 Python 2: No Prefix Sums, No Arrays, Just Sliding Window with Const Space, 0 ms and Double 100% — [`Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach2.py`](./Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach2.py)

#### 📝 Explanation

**Intuition**

We are given a binary string and a possibility to apply unlimited number of operations of two types: move a front character to the end (i.e. rotate string left by 1) and flip a character at any position. We need to calculate the minimal possible number of flippings to achieve an alternating pattern. Rotations are not included in the count. The string could be up to $10^5$ characters long.

Given the constraints, $O(n^2)$ solutions scanning all possible rotations are obviously not applicable. We need a fixed number of passes, not depending on the string length, and using as little additional storage as possible.

**Approach**

**Original String Only**

There could be only two alternating patterns: `101010...` and `010101...`. Consider $K(s, p)$ the number characters out of line with the pattern $p$. Then $K(s, "010101...") + K(s, "101010...") = n$.

Since two patterns differ in every single character, every character of the original string would be in line with one of the patterns and out of line with the other, therefore the sum of the two out-of-line numbers would always be $n$.

So if we count $k = K(s, "010101...")$, then `min(k, n-k)` is potentially the answer. In some cases it might become smaller after applying rotations.

**Rotations**

Let $s_i$ be the original string rotated by $i$ characters left.

If the string $s$ is of an even length, then its rotation by any number of characters won't change the balance of $k$ and $n-k$.
For even $i$
$K(s_i, "010101...") = K(s, "010101...")$
$K(s_i, "101010...") = K(s, "101010...")$
For odd $i$
$K(s_i, "010101...") = K(s, "101010...")$
$K(s_i, "101010...") = K(s, "010101...")$
(because an odd rotation changes oddity of all character positions, leaving their relative oddity to each other intact)

Therefore if $n$ is even, we don't need to consider rotations. We already have the final answer $min(k, n - k)$.

What if $n$ is odd?

In this case its rotation by 1 changes the position oddity of all elements except the moved element. E.g.:
`0 1101` -> `1101 0`
The moved element was at position 0, and now its at position 4, while all the other elements' positions have been decreased by 1, changing their position oddity. This would almost definitely change $K(s_i, p)$. Therefore we need to recalculate the count. Since our patterns are fully symmetric, for simplicity we consider the moved character to change its position oddity, and positions of the remaining characters intact.

We run a sliding window of length `n` on a virtually doubled string. In the example above that would be `01101 01101`.
|`i`|Window|Out-of-Line Delta|
|-|-|-|
|0|`[01101] 01101`|0 (the original string)|
|1|`0[1101 0]1101`|+1 (0 at pos 0 -> pos 5)|
|2|`01[101 01]101`|+1 (1 at pos 1 -> pos 6)|
|3|`011[01 011]01`|-1 (1 at pos 2 -> pos 7)|
|4|`0110[1 0110]1`|-1 (0 at pos 3 -> pos 8)|

At each iteration we have the sliding window's running count updated depending the character moved and its position. Likewise the first iteration, we only calculate the result $k_i$ for one of the patterns, and $n-k_i$ would be the result for the other.
If the character was in line with the pattern, then it becomes out of line, so the number of flips increases: $k_i = k_{i-1} + 1$.
If the character was out of line, then in becomes in line, so the number of flips decreases: $k_i = k_{i-1} - 1$.
At each iteration we update the minimum: $r \larr min(r, k_i, n - k_i)$.

**Complexity**

- Time complexity: $O(n)$.
We have one or two passes over the input string depending its length's oddity.

- Space complexity: $O(1)$.
Only a few scalar variables are used.

**Measurements**

The execution stats in C++ hit double 100% with 0 ms time:

Submissions:
* [C++ 0 ms 13.04 Mb](https://leetcode.com/problems/minimum-number-of-flips-to-make-the-binary-string-alternating/submissions/1937933169)
* [C 0 ms 10.22 Mb](https://leetcode.com/problems/minimum-number-of-flips-to-make-the-binary-string-alternating/submissions/1938956550)
* [Java 7 ms 46.86 Mb](https://leetcode.com/problems/minimum-number-of-flips-to-make-the-binary-string-alternating/submissions/1938902762)
* [Scala 100 ms 69.42 Mb](https://leetcode.com/problems/minimum-number-of-flips-to-make-the-binary-string-alternating/submissions/1939018053)
* [Python 43 ms 19.71 Mb](https://leetcode.com/problems/minimum-number-of-flips-to-make-the-binary-string-alternating/submissions/1938945355)

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-flips-to-make-the-binary-string-alternating/solutions/7625460/)_

```python
class Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach2:
    def minFlips(self, s):
        n = len(s)
        e, o = (n + 1) // 2, n // 2
        x = s[::2].count('1') - s[1::2].count('1')
        r = min(e - x, o + x)
        if n & 1:
            for c in s:
                x = 2 * (ord(c) & 1) - x
                r = min(r, e - x, o + x)
        return r
```

### 🐍 Python 3: Python3 ||  tally the flips  || T/S: 94% / 71% — [`Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach3.py`](./Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach3.py)

#### 📝 Explanation

[https://leetcode.com/problems/minimum-number-of-flips-to-make-the-binary-string-alternating/submissions/1940315270/](https://leetcode.com/problems/minimum-number-of-flips-to-make-the-binary-string-alternating/submissions/1940315270/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(1), in which *N* ~ `len(s)`.

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-flips-to-make-the-binary-string-alternating/solutions/7631175/)_

```python
class Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach3:
    def minFlips(self, s: str) -> int:

        n, list0, list1, s, ans = len(s), [0,0], [0,0], list(map(int,s)), inf

        for i,digit in enumerate(s):
            list0[(i&1)^(digit)]+= 1

        if not n%2: return min(list0)

        for i,digit in enumerate(s):
            list0[ i&1^digit]-= 1
            list1[~i&1^digit]+= 1

            ans = min(ans,list0[0]+list1[0],list0[1]+list1[1])

        return ans
```
