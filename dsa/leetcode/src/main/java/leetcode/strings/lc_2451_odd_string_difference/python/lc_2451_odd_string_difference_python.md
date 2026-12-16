[← Back to Strings](../../README.md)

# 🧩 #2451 — Odd String Difference (Python)

## 📖 Problem Statement

You are given an array of equal-length strings `words`. Assume that the length of each string is `n`.

Each string `words[i]` can be converted into a **difference integer array** `difference[i]` of length `n - 1` where `difference[i][j] = words[i][j+1] - words[i][j]` where `0 <= j <= n - 2`. Note that the difference between two letters is the difference between their **positions** in the alphabet i.e. the position of `'a'` is `0`, `'b'` is `1`, and `'z'` is `25`.

  * For example, for the string `"acb"`, the difference integer array is `[2 - 0, 1 - 2] = [2, -1]`.



All the strings in words have the same difference integer array, **except one**. You should find that string.

Return _the string in_`words` _that has different**difference integer array**._

**Example 1:**
    
    
    **Input:** words = ["adc","wzy","abc"]
    **Output:** "abc"
    **Explanation:** 
    - The difference integer array of "adc" is [3 - 0, 2 - 3] = [3, -1].
    - The difference integer array of "wzy" is [25 - 22, 24 - 25]= [3, -1].
    - The difference integer array of "abc" is [1 - 0, 2 - 1] = [1, 1]. 
    The odd array out is [1, 1], so we return the corresponding string, "abc".
    

**Example 2:**
    
    
    **Input:** words = ["aaa","bob","ccc","ddd"]
    **Output:** "bob"
    **Explanation:** All the integer arrays are [0, 0] except for "bob", which corresponds to [13, -13].
    

**Constraints:**

  * `3 <= words.length <= 100`
  * `n == words[i].length`
  * `2 <= n <= 20`
  * `words[i]` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2451_OddStringDifference_Approach1_test.py`](../../../../../../test/python/strings/lc_2451_odd_string_difference/Solution2451_OddStringDifference_Approach1_test.py) · [`Solution2451_OddStringDifference_Approach2_test.py`](../../../../../../test/python/strings/lc_2451_odd_string_difference/Solution2451_OddStringDifference_Approach2_test.py) · [`Solution2451_OddStringDifference_Approach3_test.py`](../../../../../../test/python/strings/lc_2451_odd_string_difference/Solution2451_OddStringDifference_Approach3_test.py)

### 🐍 Python 1: Simple Python Code Beats-->100% — [`Solution2451_OddStringDifference_Approach1.py`](./Solution2451_OddStringDifference_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/odd-string-difference/solutions/8629817/)_

```python
class Solution2451_OddStringDifference_Approach1:
    def oddString(self, words: list[str]) -> str:
        a=[]
        for i in words:
            l=[]
            for j in range(1,len(i)):
                l.append(ord(i[j])-ord(i[j-1]))
            a.append(l)
        for j in range(len(a)):
            if a[j] not in a[:j]+a[j+1:]:
                return words[j]
```

### 🐍 Python 2: Hash Set - Minimum Space — [`Solution2451_OddStringDifference_Approach2.py`](./Solution2451_OddStringDifference_Approach2.py)

#### 📝 Explanation

**Complexity**

- Time: $$O(m \times n)$$
- Space: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/odd-string-difference/solutions/8101424/)_

```python
class Solution2451_OddStringDifference_Approach2:
    def oddString(self, words: List[str]) -> str:
        d0, d1, d2 = [self.diff(words[i]) for i in range(3)]
        s = {d0, d1, d2}
        if len(s) > 1:
            return words[2 if d0 == d1 else 1 if d0 == d2 else 0]

        for i in range(2, len(words)):
            k = self.diff(words[i])
            if k not in s:
                return words[i]
            s.add(k)

    def diff(self, s: str) -> Tuple[int, ...]:
        return tuple(ord(s[i + 1]) - ord(s[i]) for i in range(len(s) - 1))
```

### 🐍 Python 3: 100% Runtime Performance: Using the "Anchor Strategy" for Anomaly Detection — [`Solution2451_OddStringDifference_Approach3.py`](./Solution2451_OddStringDifference_Approach3.py)

#### 📝 Explanation

**Intuition**

In competitive programming, we often obsess over micro-optimizations. But sometimes, the most "optimal" solution is the one that is logically clean, easy to debug, and hits **100% performance** on the very first submission.

Today, we are looking at the **Odd String Difference** problem. The goal: find the one string in a list whose character-difference pattern is unique.

**The Problem at a Glance**

Given a list of words, calculate the difference between the ASCII values of adjacent characters. All words share the same pattern except one.
- **Input**: [`"adc", "wzy", "abc"`]
- **Differences**:
    - `adc`: `[d-a, c-d]` $\rightarrow$ `[3, -1]`
    - `wzy`: `[z-w, y-z]` $\rightarrow$ `[3, -1]`
    - `abc`: `[b-a, c-b]` $\rightarrow$ `[1, 1]`

**The "Anchor" Strategy**

The key to hitting **100% speed** is establishing a "normal" baseline (the anchor) as quickly as possible and then exiting the loop the moment the outlier is found. By checking the first three words, we can instantly determine which pattern is the "majority" one.

**The 100% Spped Solution**

**Why this Solution Wins**

**1. 100% Runtime Performance**

Because we use simple list comparisons and basic loops, we stay within Python’s most efficient execution path. Python handles list equality checks (`!=`) very quickly at the C-level, allowing us to outperform more complex data structures.

**2. Optimization of Development Speed**

This solution was **correct on the first attempt**. In real-world engineering, "Time to Market" is a resource. Choosing a clean, readable logic over an overly-clever one leads to an acceptance rate that stands out (61% for this problem).

**3. The Early Exit**

The `for` loop acts as a fast-scanner. It doesn't waste time checking every word if the outlier is found early on. In any optimization problem, avoiding unnecessary work is the fastest way to get to the result.

**The Memory Trade-off**

While this solution hit the 100% speed ceiling, the memory usage sat around 54%.
- **The Reason**: We store the `diffList` for every word.
- **The Lesson**: In many cases, **memory is cheaper than time**. Unless you are working on an embedded system with tiny RAM, trading a bit of space for a clear, 100%-speed algorithm is almost always the right call.

_Explanation source: [original post](https://leetcode.com/problems/odd-string-difference/solutions/7593323/)_

```python
class Solution2451_OddStringDifference_Approach3:
    def diffWord(self, word):
        result = []
        for i in range(1, len(word)):
            result.append(ord(word[i]) - ord(word[i-1]))
        return result   

    def oddString(self, words: List[str]) -> str:
        if len(words) == 2:
            return words[0]

        diffList = []

        for word in words:
            diffList.append(self.diffWord(word))

        if (diffList[0] != diffList[1]) and (diffList[1] == diffList[2]):
            return words[0]

        for i in range(1, len(diffList)):
            if diffList[i] != diffList[0]:
                return words[i]
```
