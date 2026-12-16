[← Back to Strings](../../README.md)

# 🧩 #1689 — Partitioning Into Minimum Number Of Deci-Binary Numbers (Python)

## 📖 Problem Statement

A decimal number is called **deci-binary** if each of its digits is either `0` or `1` without any leading zeros. For example, `101` and `1100` are **deci-binary** , while `112` and `3001` are not.

Given a string `n` that represents a positive decimal integer, return _the**minimum** number of positive **deci-binary** numbers needed so that they sum up to _`n` _._

**Example 1:**
    
    
    **Input:** n = "32"
    **Output:** 3
    **Explanation:** 10 + 11 + 11 = 32
    

**Example 2:**
    
    
    **Input:** n = "82734"
    **Output:** 8
    

**Example 3:**
    
    
    **Input:** n = "27346209830709182346"
    **Output:** 9
    

**Constraints:**

  * `1 <= n.length <= 10^5`
  * `n` consists of only digits.
  * `n` does not contain any leading zeros and represents a positive integer.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach1_test.py`](../../../../../../test/python/strings/lc_1689_partitioning_into_minimum_number_of_deci_binary_numbers/Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach1_test.py) · [`Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach2_test.py`](../../../../../../test/python/strings/lc_1689_partitioning_into_minimum_number_of_deci_binary_numbers/Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach2_test.py)

### 🐍 Python 1: ⚡ Simpler Than You Think - Greedy Insight That Beats 100% — [`Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach1.py`](./Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach1.py)

#### 📝 Explanation

**Intuition**

- A deci-binary number contains only digits 0 or 1.
- We are given a decimal number n, and we must split it into the minimum number of deci-binary numbers whose sum equals n.

**Approach**

- Traverse the string.
- Track the maximum digit.
- Return that digit.

**Complexity**

- Time complexity: O(n)

- Space complexity: O(1)

_Explanation source: [original post](https://leetcode.com/problems/partitioning-into-minimum-number-of-deci-binary-numbers/solutions/7616128/)_

```python
class Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach1:
    def minPartitions(self, n: str) -> int:
        return int(max(n))
```

### 🐍 Python 2: Single loop->1 liner|beats 100% — [`Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach2.py`](./Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Suppose that x is the largest digit occurring in `n`. It needs x numbers with 1 on its each position. That's.

Greedy 1 pass.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `ans=0`
2. Proceed a loop

3. return `ans`
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code|0ms**

**Python 1-liner**

_Explanation source: [original post](https://leetcode.com/problems/partitioning-into-minimum-number-of-deci-binary-numbers/solutions/7616016/)_

```python
class Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach2:
    def minPartitions(self, n: str) -> int:
        return ord(max(x for x in n))-ord('0')
```
