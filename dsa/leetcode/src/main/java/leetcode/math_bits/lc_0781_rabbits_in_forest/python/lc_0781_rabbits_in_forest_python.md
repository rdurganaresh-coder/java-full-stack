[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #781 — Rabbits in Forest (Python)

## 📖 Problem Statement

There is a forest with an unknown number of rabbits. We asked n rabbits **"How many other rabbits have the same color as you?"** and collected the answers in an integer array `answers` where `answers[i]` is the answer of the `i^th` rabbit.

Given the array `answers`, return _the minimum number of rabbits that could be in the forest_.

**Example 1:**
    
    
    **Input:** answers = [1,1,2]
    **Output:** 5
    **Explanation:**
    The two rabbits that answered "1" could both be the same color, say red.
    The rabbit that answered "2" can't be red or the answers would be inconsistent.
    Say the rabbit that answered "2" was blue.
    Then there should be 2 other blue rabbits in the forest that didn't answer into the array.
    The smallest possible number of rabbits in the forest is therefore 5: 3 that answered plus 2 that didn't.
    

**Example 2:**
    
    
    **Input:** answers = [10,10,10]
    **Output:** 11
    

**Constraints:**

  * `1 <= answers.length <= 1000`
  * `0 <= answers[i] < 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0781_RabbitsInForest_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0781_rabbits_in_forest/Solution0781_RabbitsInForest_Approach1_test.py) · [`Solution0781_RabbitsInForest_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0781_rabbits_in_forest/Solution0781_RabbitsInForest_Approach2_test.py) · [`Solution0781_RabbitsInForest_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0781_rabbits_in_forest/Solution0781_RabbitsInForest_Approach3_test.py)

### 🐍 Python 1: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution0781_RabbitsInForest_Approach1.py`](./Solution0781_RabbitsInForest_Approach1.py)

#### 📝 Explanation

---

----

---
---

**🧠 Intuition**

Each rabbit's answer tells us **how many other rabbits share its color**. So if a rabbit says "2", it implies **a group of 3 rabbits (2 + itself)**. Multiple rabbits might give the same answer, but that doesn't guarantee they all belong to the same group.

Thus, we must:
- Count how many rabbits gave each answer.
- Group them in batches of (answer + 1).
- If the number of rabbits isn't a multiple of (answer + 1), we assume extra full groups to satisfy all claims.

---

**⚙️ Approach**

1. **Count Frequencies:** Use a hash map to count how many times each answer appears.
2. **Group Calculations:** For each unique answer `k`, compute how many full groups of size `k + 1` are required to satisfy all `v` rabbits.
3. **Total Rabbits:** Multiply the number of such groups by `k + 1` and sum up for all answers.

This ensures we don't underestimate the number of rabbits based on overlapping answers.

---

**📊 Complexity**

- **Time Complexity:** $$O(n)$$
  We traverse the input list once and then process each unique answer. Both operations are linear with respect to the size of the input.

- **Space Complexity:** $$O(n)$$
  In the worst case, all answers are unique, so we store up to $$n$$ keys in the map.

---

----

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/rabbits-in-forest/solutions/6669671/)_

```python
from collections import Counter
from math import ceil

class Solution0781_RabbitsInForest_Approach1:
    def numRabbits(self, answers: List[int]) -> int:
        freq = Counter(answers)
        total = 0
        for k, v in freq.items():
            group_size = k + 1
            groups = ceil(v / group_size)
            total += groups * group_size
        return total
```

### 🐍 Python 2: 100% 💡||🧠 Minimum Rabbits in the Forest – Explained with Python, Java, and JavaScript 🐇 — [`Solution0781_RabbitsInForest_Approach2.py`](./Solution0781_RabbitsInForest_Approach2.py)

#### 📝 Explanation

**🐰 Rabbits in the Forest**

**🔍 Problem Summary**

Each rabbit gives a number `k`, which means:
> "There are **k other rabbits** that have the same color as me."

So the total group size for that rabbit must be `k + 1`.

🎯 **Goal:** Find the **minimum total number of rabbits** that could be in the forest, based on the responses.

---

**🧭 Strategy**

1. **Sort** the answers to easily group the same values.
2. For each value:
   - If the value is `0`, that rabbit is unique 🧍‍♂️ ➕ add 1 to the result.
   - If this is the start of a new group:
     - Add `k + 1` to the result 🧺 (new group of that color).
     - Track how many more of that type we can accept.
   - If we’re still inside a valid group:
     - Just fill the group 🧩 by decreasing the count.

---

**⚙️ How It Works (Example)**

Input: `[1, 1, 2]`

- Two rabbits say `1` ➡️ one group of size `2`
- One rabbit says `2` ➡️ must reserve a group of `3` even if we only saw one of them

✅ Result: `2 (from 1s) + 3 (from the 2)` = **5**

---

**⏱️ Complexity**

- **Time:** `O(n log n)` due to sorting
- **Space:** `O(1)` extra space (ignoring input)

---

---

**💻 Code**

---

_Explanation source: [original post](https://leetcode.com/problems/rabbits-in-forest/solutions/6668589/)_

```python
class Solution0781_RabbitsInForest_Approach2:
    def numRabbits(self, answers):
        answers.sort()
        res = 0
        count = 0

        for i in range(len(answers)):
            if answers[i] == 0:
                res += 1  
            elif i == 0 or answers[i] != answers[i - 1] or count == 0:
                res += answers[i] + 1  
                count = answers[i]
            else:
                count -= 1 
        return res
```

### 🐍 Python 3: ✅ Python | very easy solution | one line uwu — [`Solution0781_RabbitsInForest_Approach3.py`](./Solution0781_RabbitsInForest_Approach3.py)

```python
from collections import Counter
from math import ceil

class Solution0781_RabbitsInForest_Approach3:
    def numRabbits(self, answers):
        return sum(ceil(c / (x + 1)) * (x + 1) for x, c in Counter(answers).items())
```
