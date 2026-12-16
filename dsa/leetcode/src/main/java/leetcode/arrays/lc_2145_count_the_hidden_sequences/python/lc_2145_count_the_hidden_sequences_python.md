[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2145 — Count the Hidden Sequences (Python)

## 📖 Problem Statement

You are given a **0-indexed** array of `n` integers `differences`, which describes the **differences** between each pair of **consecutive** integers of a **hidden** sequence of length `(n + 1)`. More formally, call the hidden sequence `hidden`, then we have that `differences[i] = hidden[i + 1] - hidden[i]`.

You are further given two integers `lower` and `upper` that describe the **inclusive** range of values `[lower, upper]` that the hidden sequence can contain.

  * For example, given `differences = [1, -3, 4]`, `lower = 1`, `upper = 6`, the hidden sequence is a sequence of length `4` whose elements are in between `1` and `6` (**inclusive**). 
    * `[3, 4, 1, 5]` and `[4, 5, 2, 6]` are possible hidden sequences.
    * `[5, 6, 3, 7]` is not possible since it contains an element greater than `6`.
    * `[1, 2, 3, 4]` is not possible since the differences are not correct.



Return _the number of**possible** hidden sequences there are._ If there are no possible sequences, return `0`.

**Example 1:**
    
    
    **Input:** differences = [1,-3,4], lower = 1, upper = 6
    **Output:** 2
    **Explanation:** The possible hidden sequences are:
    - [3, 4, 1, 5]
    - [4, 5, 2, 6]
    Thus, we return 2.
    

**Example 2:**
    
    
    **Input:** differences = [3,-4,5,1,-2], lower = -4, upper = 5
    **Output:** 4
    **Explanation:** The possible hidden sequences are:
    - [-3, 0, -4, 1, 2, 0]
    - [-2, 1, -3, 2, 3, 1]
    - [-1, 2, -2, 3, 4, 2]
    - [0, 3, -1, 4, 5, 3]
    Thus, we return 4.
    

**Example 3:**
    
    
    **Input:** differences = [4,-7,2], lower = 3, upper = 6
    **Output:** 0
    **Explanation:** There are no possible hidden sequences. Thus, we return 0.
    

**Constraints:**

  * `n == differences.length`
  * `1 <= n <= 10^5`
  * `-10^5 <= differences[i] <= 10^5`
  * `-10^5 <= lower <= upper <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2145_CountTheHiddenSequences_Approach1_test.py`](../../../../../../test/python/arrays/lc_2145_count_the_hidden_sequences/Solution2145_CountTheHiddenSequences_Approach1_test.py) · [`Solution2145_CountTheHiddenSequences_Approach2_test.py`](../../../../../../test/python/arrays/lc_2145_count_the_hidden_sequences/Solution2145_CountTheHiddenSequences_Approach2_test.py) · [`Solution2145_CountTheHiddenSequences_Approach3_test.py`](../../../../../../test/python/arrays/lc_2145_count_the_hidden_sequences/Solution2145_CountTheHiddenSequences_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2145_CountTheHiddenSequences_Approach1.py`](./Solution2145_CountTheHiddenSequences_Approach1.py)

```python
class Solution2145_CountTheHiddenSequences_Approach1:
    def numberOfArrays(
        self, differences: List[int], lower: int, upper: int
    ) -> int:
        x = y = cur = 0
        for d in differences:
            cur += d
            x = min(x, cur)
            y = max(y, cur)
            if y - x > upper - lower:
                return 0
        return (upper - lower) - (y - x) + 1
```

### 🐍 Python 2: 1 liner py3 vs C++ loop||beats 100% — [`Solution2145_CountTheHiddenSequences_Approach2.py`](./Solution2145_CountTheHiddenSequences_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
consider only the range between  min & max for prefix sum
compare with upper-lower

**Approach**

<!-- Describe your approach to solving the problem. -->
python 1 liner is sufficient to solve
`hidden[i]=x + prefixSum[i]` for 1-indexed prefix sum & x is unkown
=>
$lower\leq \min(hidden) \leq hidden[i]<= \max(hidden) \leq upper \ \forall i$
how many x satisfies the following inequalities?

$
lower \leq \min(prefixSum)+x\leq \max(prefixSum)+x \leq upper
$
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n )$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
1-liner: $O(n )$
C++ :$O(1)$
**Code|30ms**

**C++ ||0ms**

**Use inequalities & prefix sum can also solve LC 1685**

[1685. Sum of Absolute Differences in a Sorted Array](https://leetcode.com/problems/sum-of-absolute-differences-in-a-sorted-array/solutions/4326482/c-python-math-sum-50ms-beats-100/)
[LC 1685, please turn on english subtiles if necessary]

_Explanation source: [original post](https://leetcode.com/problems/count-the-hidden-sequences/solutions/6672289/)_

```python
class Solution2145_CountTheHiddenSequences_Approach2:
    def numberOfArrays(self, diff: List[int], lower: int, upper: int) -> int:
        return (K:=list(accumulate(diff, initial=0))) and max(0, upper-lower+1-max(K)+min(K))
```

### 🐍 Python 3: ✅ Python |  one line uwu — [`Solution2145_CountTheHiddenSequences_Approach3.py`](./Solution2145_CountTheHiddenSequences_Approach3.py)

```python
class Solution2145_CountTheHiddenSequences_Approach3(object):
    def numberOfArrays(self, differences, lower, upper):
        return max(0, upper - lower - max((s := 0, *[s := s + x for x in differences])) + min((s := 0, *[s := s + x for x in differences])) + 1)
```
