[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2176 — Count Equal and Divisible Pairs in an Array (Python)

## 📖 Problem Statement

Given a **0-indexed** integer array `nums` of length `n` and an integer `k`, return _the**number of pairs**_ `(i, j)` _where_ `0 <= i < j < n`, _such that_ `nums[i] == nums[j]` _and_ `(i * j)` _is divisible by_ `k`. 

**Example 1:**
    
    
    **Input:** nums = [3,1,2,2,2,1,3], k = 2
    **Output:** 4
    **Explanation:**
    There are 4 pairs that meet all the requirements:
    - nums[0] == nums[6], and 0 * 6 == 0, which is divisible by 2.
    - nums[2] == nums[3], and 2 * 3 == 6, which is divisible by 2.
    - nums[2] == nums[4], and 2 * 4 == 8, which is divisible by 2.
    - nums[3] == nums[4], and 3 * 4 == 12, which is divisible by 2.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4], k = 1
    **Output:** 0
    **Explanation:** Since no value in nums is repeated, there are no pairs (i,j) that meet all the requirements.
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i], k <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach1_test.py`](../../../../../../test/python/arrays/lc_2176_count_equal_and_divisible_pairs_in_an_array/Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach1_test.py) · [`Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach2_test.py`](../../../../../../test/python/arrays/lc_2176_count_equal_and_divisible_pairs_in_an_array/Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach2_test.py) · [`Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach3_test.py`](../../../../../../test/python/arrays/lc_2176_count_equal_and_divisible_pairs_in_an_array/Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach1.py`](./Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach1.py)

```python
class Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach1:
    def countPairs(self, nums: List[int], k: int) -> int:
        n = len(nums)
        res = 0  # number of pairs meeting the requirements
        for i in range(n - 1):
            for j in range(i + 1, n):
                if (i * j) % k == 0 and nums[i] == nums[j]:
                    res += 1
        return res
```

### 🐍 Python 2: 🔥BEATS 💯%🎯 | 2 : Approach |✨SUPER EASY BEGINNERS👏| JAVA | JS | C | C++ | PYTHON | DART — [`Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach2.py`](./Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach2.py)

#### 📝 Explanation

---

----

-----

**Approach 1**

---

**💡 Intuition**

We are given a list of integers and asked to count the number of **index pairs `(i, j)`** such that:
- `i < j`
- `nums[i] == nums[j]`
- `(i * j) % k == 0`

A brute-force approach is acceptable here since the constraint sizes are likely manageable (typically `n <= 1000`). We simply need to iterate over all valid pairs and apply the given conditions. There are no optimization tricks needed — the condition itself restricts the number of valid pairs.

---

**🛠️ Approach**

1. Loop through all possible index pairs `(i, j)` where `i < j`.
2. For each pair:
   - Check if `nums[i] == nums[j]`.
   - Check if the product `i * j` is divisible by `k`.
3. If both conditions are met, increment the count.
4. Return the total count.

This is a simple **brute-force nested loop** approach.

---

**⏱️ Complexity**

- **Time complexity:** $$O(n^2)$$
  - Because we examine all pairs `(i, j)` such that `0 <= i < j < n`. For each such pair, we do constant time checks.
- **Space complexity:** $$O(1)$$
  - We use a fixed number of variables. No extra space is used apart from loop counters and the count variable.

---

**✅ Code Implementations**

----

-----

**Approach 2**

---

---

**💡 Intuition**

Instead of checking every possible pair in the array, we observe that the condition `nums[i] == nums[j]` significantly reduces the number of valid pairs.
So we can group all indices of equal elements together and only check index pairs within those groups for the divisibility condition `(i * j) % k == 0`.
This optimization helps reduce the number of unnecessary comparisons, especially when the list has many duplicates.

---

**🛠️ Approach**

1. **Group Indices by Value**:
   - Traverse the array and build a map where keys are the elements and values are lists of indices where that element occurs.

2. **Process Each Group**:
   - For each list of indices corresponding to the same element:
     - Iterate over all index pairs `(i, j)` such that `i < j`.
     - Check if `(i * j) % k == 0`, and if so, increment the count.

This is much faster when there are many repeating values because it skips checking across different values.

---

**⏱️ Complexity**

- **Time complexity**: $$O(n^2)$$ in the worst case, where all `n` elements are the same and we compare all pairs.
  However, in practice, the time is significantly reduced due to grouping and skipping unmatched values.

- **Space complexity**: $$O(n)$$
  - We store a map with lists of indices. In the worst case (all values unique), we store all indices.

---

**✅ Code**

---

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/count-equal-and-divisible-pairs-in-an-array/solutions/6659008/)_

```python
class Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach2:
    def countPairs(self, nums: List[int], k: int) -> int:
        count = 0
        n = len(nums)

        for i in range(n - 1):
            for j in range(i + 1, n):
                if nums[i] == nums[j] and (i * j) % k == 0:
                    count += 1

        return count
```

### 🐍 Python 3: 🔥🌀 NARUTO VIDEO Clean Logic: Naive to Shikamaru's Brain!🔥🌀 - SIMPLE EASIEST EXPLANATION🧠 — [`Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach3.py`](./Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach3.py)

#### 📝 Explanation

**🌀 Clean Logic & Code Walkthrough: DRY RUN 🔥**

> **WITHIN 120 secs** ⏩🏃🏻‍♀️💨

---

**🧩 **Leetcode 2176: Count Equal and Divisible Pairs in an Array**

“You’re given a list of numbers, and your job is to count all the valid pairs (i, j) such that:

1️⃣ `nums[i] == nums[j]`
2️⃣ `i < j`
3️⃣ `(i * j) % k == 0`

Return the total number of such pairs.”

---

🍜 **Naruto Analogy**
Imagine each number in the array is a Genin from a village. Genins with the same number are from the same village.

Only pairs of Genins from the same village can team up, but they need to follow a rule — their exam timeslot product (i * j) must be divisible by `k`.

So, we’re finding:
✅ Genins from the same village (same number)
✅ Whose timeslot product (i * j) is divisible by `k`

---

🚶‍♀️ **What We Could Have Done...**
Let’s start basic — imagine you're **Naruto**, diving headfirst into every possible pair 💥:

---

**🔻 **Naive Attempt** (Like Naruto trying every door at once)**

🧱 **What’s wrong with this?**

It checks **every pair** — even when the numbers are totally different.

Way too many checks! Like Naruto rushing into 100 clones hoping one is right 😵‍💫.

**Time Complexity**: O(n²) — sluggish like **Choji** after too many chips.

---

**✅ **Optimized Approach — Shikamaru Enters the Scene**

🧠 **Thought Process**:
We only care about **Genins from the same village**, so we **group them**.

Then, we only check combinations **within each group**.

Less chaos, more strategy = smarter pairing.

---

✅ **Efficient Code**

---

✨ **Explanation Breakdown**:
- **Step 1**: **Group Genins** — We group Genins by their values. This way, we only focus on checking pairs that belong to the same group.
- **Step 2**: For each number, we check the **valid pairs** from the previously seen indices. We ensure that the pair's product `(i * j)` is divisible by `k`.
- **Step 3**: After processing the current number, we add its index `i` to the list of indices for that number in the map (`pos`).

---

🧪 **Dry Run**
**Input**: `nums = [3, 1, 2, 2, 2, 1, 3], k = 2`
**Same-number index groups**:

- `3 → [0, 6]`
- `1 → [1, 5]`
- `2 → [2, 3, 4]`

**Valid pairs**:

- `(0, 6)`: `0 * 6 = 0` → divisible ✅
- `(2, 3)`: `6 % 2 = 0` ✅
- `(2, 4)`: `8 % 2 = 0` ✅
- `(3, 4)`: `12 % 2 = 0` ✅

➡️ **Total = 4**

---

📊 **Complexity Chart**

**Brute Force Approach Complexity**

| **Approach**      | **Time Complexity** | **Space Complexity**  | **Honest Notes**                          |
|-------------------|---------------------|-----------------------|-------------------------------------------|
| **Brute Force**   | O(n²)               | O(1)                  | Like Naruto blindly attacking clones 💥   |

**Efficient Approach Complexity**

| **Approach**      | **Time Complexity** | **Space Complexity**  | **Honest Notes**                          |
|-------------------|---------------------|-----------------------|-------------------------------------------|
| **Optimized Map** | O(n²) worst, but usually better | O(n)                  | Like **Shikamaru** forming squads first 🧠 |

---

🔚 **Final Wrap-Up**
“A shinobi is measured by how little effort he needs to win.” — probably **Shikamaru** 🧠

So here’s what we did:

- We **grouped** only same-valued numbers 🧘
- We only checked combinations **worth checking** 📊
- And we counted **meaningful pairs** 🧾

Not all ninja fights are about brute strength. Sometimes, the smartest **lazy strategy** wins the day. 💼

---

> **KEEP CODING SHINOBI!**

**PLEASE UPVOTE 🌀👍🏻🍜**

_Explanation source: [original post](https://leetcode.com/problems/count-equal-and-divisible-pairs-in-an-array/solutions/6658217/)_

```python
class Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach3:
    def countPairs(self, nums: List[int], k: int) -> int:
        return sum(i < j and nums[i] == nums[j] and (i * j) % k == 0
                   for i in range(len(nums)) for j in range(len(nums)))
```
