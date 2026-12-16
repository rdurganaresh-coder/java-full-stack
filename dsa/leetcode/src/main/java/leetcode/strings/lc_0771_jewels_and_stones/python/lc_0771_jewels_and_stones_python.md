[← Back to Strings](../../README.md)

# 🧩 #771 — Jewels and Stones (Python)

## 📖 Problem Statement

You're given strings `jewels` representing the types of stones that are jewels, and `stones` representing the stones you have. Each character in `stones` is a type of stone you have. You want to know how many of the stones you have are also jewels.

Letters are case sensitive, so `"a"` is considered a different type of stone from `"A"`.

**Example 1:**
    
    
    **Input:** jewels = "aA", stones = "aAAbbbb"
    **Output:** 3
    

**Example 2:**
    
    
    **Input:** jewels = "z", stones = "ZZ"
    **Output:** 0
    

**Constraints:**

  * `1 <= jewels.length, stones.length <= 50`
  * `jewels` and `stones` consist of only English letters.
  * All the characters of `jewels` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0771_JewelsAndStones_test.py`](../../../../../../test/python/strings/lc_0771_jewels_and_stones/Solution0771_JewelsAndStones_test.py)

### 🐍 Python 1: Clean ✅ | Simple & Easy 🧠 | 100% Beats 🔥 | Super Efficient ⚡ — [`Solution0771_JewelsAndStones.py`](./Solution0771_JewelsAndStones.py)

#### 📝 Explanation

**Intuition**

This problem asks us to count how many stones are actually jewels by checking each jewel type against the collection of stones. For each type of jewel, we need to count how many stones of that type we have, then sum up all these counts to get the total number of jewels in our stone collection.

**Approach**

We'll use a jewel-by-jewel counting strategy:
1. **Jewel iteration**: Process each character in the jewels string as a jewel type
2. **Existence check**: Verify if the current jewel type exists in the stones collection
3. **Frequency counting**: Count all occurrences of this jewel type in stones using `count()`
4. **Accumulation**: Add the count to our running total
5. **Complete aggregation**: Sum counts for all jewel types to get final result

This approach ensures we count all instances of each jewel type that appears in our stone collection.

**Complexity**

- Time complexity: $$O(j \times s)$$
  Where j is the length of jewels and s is the length of stones, due to calling `count()` for each jewel type.

- Space complexity: $$O(1)$$
  We only use constant extra space for the counter variable.

_Explanation source: [original post](https://leetcode.com/problems/jewels-and-stones/solutions/7227471/)_

```python
class Solution0771_JewelsAndStones(object):
    def numJewelsInStones(self, jewels: str, stones: str) -> int:
        count = 0
        for i in jewels:
            if i in stones:
                count += stones.count(i)
        return count
```
