[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3158 — Find the XOR of Numbers Which Appear Twice (Python)

## 📖 Problem Statement

You are given an array `nums`, where each number in the array appears **either** __ once __ or __ twice.

Return the bitwise __`XOR` of all the numbers that appear twice in the array, or 0 if no number appears twice.

**Example 1:**

**Input:** nums = [1,2,1,3]

**Output:** 1

**Explanation:**

The only number that appears twice in `nums` is 1.

**Example 2:**

**Input:** nums = [1,2,3]

**Output:** 0

**Explanation:**

No number appears twice in `nums`.

**Example 3:**

**Input:** nums = [1,2,2,1]

**Output:** 3

**Explanation:**

Numbers 1 and 2 appeared twice. `1 XOR 2 == 3`.

**Constraints:**

  * `1 <= nums.length <= 50`
  * `1 <= nums[i] <= 50`
  * Each number in `nums` appears either once or twice.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3158_FindTheXorOfNumbersWhichAppearTwice_test.py`](../../../../../../test/python/math_bits/lc_3158_find_the_xor_of_numbers_which_appear_twice/Solution3158_FindTheXorOfNumbersWhichAppearTwice_test.py)

### 🐍 Python 1: CPp / JAvA / PyTHON ||🫅Bit Manipulation ||👍100% beats ||😊Easy to understand — [`Solution3158_FindTheXorOfNumbersWhichAppearTwice.py`](./Solution3158_FindTheXorOfNumbersWhichAppearTwice.py)

#### 📝 Explanation

**CPP version**

**🧠 Intuition**

The problem asks us to XOR all elements that appear **exactly twice** in the array.
We need a way to count occurrences and apply XOR only on those elements that appear twice.

---

**🚀 Approach**

1️⃣ **Frequency Map**
Use an `unordered_map` to count how many times each number appears in the array.

2️⃣ **Apply XOR**
While iterating, if a number has already appeared once before, apply XOR on it. This ensures we XOR each number only **once when it becomes a duplicate**.

🛑 Only numbers that appear **exactly twice** are considered.

---

**📊 Complexity**

- **Time Complexity**:
  $$O(n)$$ – Each number is visited once, and map operations take constant time.

- **Space Complexity**:
  $$O(n)$$ – For storing the frequency of elements in the map.

---

---

**💻 Code**

---
**☕ Java version**

**🧠 Intuition**

We want to find numbers that appear **exactly twice** and XOR them.
Use a HashMap to track the frequency of each number, and XOR only those that appear twice.

---

**🚀 Approach**

1️⃣ Traverse the array and maintain a frequency map using `HashMap<Integer, Integer>`
2️⃣ When the count reaches **2**, XOR that number with the result.
   - We XOR only when the number becomes a duplicate (i.e., second time).

---

**📊 Complexity**

- **Time Complexity**:
  $$O(n)$$ — Loop through `nums` once.

- **Space Complexity**:
  $$O(n)$$ — For storing frequency in HashMap.

---

---

**💻 Java Code**

---
**🐍 Python Version**

**🧠 Intuition**

Use a dictionary to count how often each number appears.
When a number appears exactly **twice**, apply XOR on it.

---

**🚀 Approach**

1️⃣ Initialize a `defaultdict(int)` for frequency.
2️⃣ Loop through the array and for every number that appears exactly twice, XOR it.

---

**📊 Complexity**

- **Time Complexity**:
  $$O(n)$$ — Single pass through the list.

- **Space Complexity**:
  $$O(n)$$ — Dictionary to store frequencies.

---

**💻 Python Code**

_Explanation source: [original post](https://leetcode.com/problems/find-the-xor-of-numbers-which-appear-twice/solutions/6798428/)_

```python
from collections import defaultdict

class Solution3158_FindTheXorOfNumbersWhichAppearTwice:
    def duplicateNumbersXOR(self, nums):
        freq = defaultdict(int)
        xor = 0
        for num in nums:
            freq[num] += 1
            if freq[num] == 2:
                xor ^= num
        return xor
```
