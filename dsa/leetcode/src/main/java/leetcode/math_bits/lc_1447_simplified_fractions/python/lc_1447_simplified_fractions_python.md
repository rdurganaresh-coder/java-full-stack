[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1447 — Simplified Fractions (Python)

## 📖 Problem Statement

Given an integer `n`, return _a list of all**simplified** fractions between _`0` _and_`1` _(exclusive) such that the denominator is less-than-or-equal-to_`n`. You can return the answer in **any order**.

**Example 1:**
    
    
    **Input:** n = 2
    **Output:** ["1/2"]
    **Explanation:** "1/2" is the only unique fraction with a denominator less-than-or-equal-to 2.
    

**Example 2:**
    
    
    **Input:** n = 3
    **Output:** ["1/2","1/3","2/3"]
    

**Example 3:**
    
    
    **Input:** n = 4
    **Output:** ["1/2","1/3","1/4","2/3","3/4"]
    **Explanation:** "2/4" is not a simplified fraction because it can be simplified to "1/2".
    

**Constraints:**

  * `1 <= n <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1447_SimplifiedFractions_test.py`](../../../../../../test/python/math_bits/lc_1447_simplified_fractions/Solution1447_SimplifiedFractions_test.py)

### 🐍 Python 1: 🔢✨ "Simplified Fractions Collector" — Get Only the Irreducible Ones! ✨🔢 — [`Solution1447_SimplifiedFractions.py`](./Solution1447_SimplifiedFractions.py)

#### 📝 Explanation

**Intuition**

To list all simplified (irreducible) fractions less than 1, we must avoid duplicates like 2/4, 3/6, etc.
Using a map with the float value of the fraction helps track already-added simplified versions by their decimal form.

**Approach**

Use a nested loop:
Outer loop for the denominator i from 2 to n.
Inner loop for the numerator j from 1 to i-1.

For each fraction j/i, calculate its float value.

Use an unordered_map<float, int> to store only unique float values.

If a value hasn’t been seen before (not in mp), it is assumed to be a simplified fraction, so we add it to the result list.

⚠️ Note: This approach works within the given constraints (n ≤ 100), but float precision may cause false positives/negatives for larger values.

**Complexity**

+ Time complexity:
O(n^2)
Two nested loops for numerator and denominator.

+ Space complexity:
O(n^2) in the worst case, storing up to 𝑛(𝑛−1)/2 float values in the map.

_Explanation source: [original post](https://leetcode.com/problems/simplified-fractions/solutions/7036245/)_

```python
class Solution1447_SimplifiedFractions:
    def simplifiedFractions(self, n: int) -> List[str]:
        result = []
        seen = set()

        for i in range(2, n + 1):  # denominator
            for j in range(1, i):  # numerator
                val = j / i
                if val not in seen:
                    seen.add(val)
                    result.append(f"{j}/{i}")

        return result
```
