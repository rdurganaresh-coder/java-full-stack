[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2364 — Count Number of Bad Pairs (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`. A pair of indices `(i, j)` is a **bad pair** if `i < j` and `j - i != nums[j] - nums[i]`.

Return _the total number of**bad pairs** in _`nums`.

**Example 1:**
    
    
    **Input:** nums = [4,1,3,3]
    **Output:** 5
    **Explanation:** The pair (0, 1) is a bad pair since 1 - 0 != 1 - 4.
    The pair (0, 2) is a bad pair since 2 - 0 != 3 - 4, 2 != -1.
    The pair (0, 3) is a bad pair since 3 - 0 != 3 - 4, 3 != -1.
    The pair (1, 2) is a bad pair since 2 - 1 != 3 - 1, 1 != 2.
    The pair (2, 3) is a bad pair since 3 - 2 != 3 - 3, 1 != 0.
    There are a total of 5 bad pairs, so we return 5.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4,5]
    **Output:** 0
    **Explanation:** There are no bad pairs.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2364_CountNumberOfBadPairs_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2364_count_number_of_bad_pairs/Solution2364_CountNumberOfBadPairs_Approach1_test.py) · [`Solution2364_CountNumberOfBadPairs_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2364_count_number_of_bad_pairs/Solution2364_CountNumberOfBadPairs_Approach2_test.py) · [`Solution2364_CountNumberOfBadPairs_Approach3_test.py`](../../../../../../test/python/math_bits/lc_2364_count_number_of_bad_pairs/Solution2364_CountNumberOfBadPairs_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2364_CountNumberOfBadPairs_Approach1.py`](./Solution2364_CountNumberOfBadPairs_Approach1.py)

```python
class Solution2364_CountNumberOfBadPairs_Approach1:
    def countBadPairs(self, nums: List[int]) -> int:
        bad_pairs = 0
        diff_count = {}

        for pos in range(len(nums)):
            diff = pos - nums[pos]

            # Count of previous positions with same difference
            good_pairs_count = diff_count.get(diff, 0)

            # Total possible pairs minus good pairs = bad pairs
            bad_pairs += pos - good_pairs_count

            # Update count of positions with this difference
            diff_count[diff] = good_pairs_count + 1

        return bad_pairs
```

### 🐍 Python 2: 🚀 Beats 100% | 🔥 HashMap + Math Approach 💡| Easiest Solution Ever | Algorithm Explained   — [`Solution2364_CountNumberOfBadPairs_Approach2.py`](./Solution2364_CountNumberOfBadPairs_Approach2.py)

#### 📝 Explanation

**Youtube**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

---

**💡 Problem Breakdown**

We are given an array and need to count **bad pairs**. A pair $$(i, j) $$is bad if:

$$j−i $$ !=$$ nums[j]−nums[i]$$

This can be rewritten as:

$$nums[j]−j $$!=$$ nums[i]−i
$$

So, we just need to track how many times each nums[i] - i value appears and use it to count **good pairs**.

---

**📝 Game Plan**

1️⃣ **Total Pairs Formula**
   - The total number of pairs in an array of size \( n \) is:
    (n(n-1))/2

2️⃣ **Counting Good Pairs Efficiently**
   - Use a **hash map** to track the frequency of \( nums[i] - i \).
   - Each time we see the same value again, it forms a **good pair**.

3️⃣ **Subtract Good Pairs from Total Pairs**
   - This gives us the **bad pairs** count.

---

**🚀 Code Implementations**

**🟢 Java Solution**

---

**🔵 Python 3 Solution**

---

**🟣 C++ Solution**

---

---

**📊 Complexity Analysis**

- **Time Complexity:** **O(n)** → One pass through the array.
- **Space Complexity:** **O(n)** → Hash map stores differences.

---

**💡 Why This Works Like Magic?**

✔️ **Avoids brute force**
✔️ **Uses a single loop, making it super fast**
✔️ **No sorting or nested loops**

---

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

_Explanation source: [original post](https://leetcode.com/problems/count-number-of-bad-pairs/solutions/6395666/)_

```python
class Solution2364_CountNumberOfBadPairs_Approach2:
    def countBadPairs(self, nums: List[int]) -> int:
        freq = {}
        good_pairs = 0

        for i, num in enumerate(nums):
            key = num - i
            good_pairs += freq.get(key, 0)
            freq[key] = freq.get(key, 0) + 1

        n = len(nums)
        return (n * (n - 1)) // 2 - good_pairs
```

### 🐍 Python 3: 🔥🔥||Easy Solution||Beats 100% in most||With proof||C➕➕🖥️🐍C#️⃣☕💎||🔥🔥 — [`Solution2364_CountNumberOfBadPairs_Approach3.py`](./Solution2364_CountNumberOfBadPairs_Approach3.py)

#### 📝 Explanation

**!!Have A Nice Day!!**

**💡 Intuition**

To solve the problem of counting bad pairs, we can leverage the concept of mapping values to their respective indices. By mapping each value minus its index to the number of occurrences, we can easily determine the count of good pairs.

**🚀 Approach**

- Initialize Variables: Create a hash map to store the count of occurrences of each value minus its index.
- Populate the Map: Iterate through the array, calculate the difference between each value and its index, and store these differences in the map with their counts.
- Count Good Pairs: Iterate through the entries in the map and, for each entry with a count greater than or equal to 2, calculate the number of good pairs using the combination formula 𝑛𝐶2=𝑛(𝑛−1)2.
- Calculate Bad Pairs: Subtract the count of good pairs from the total number of pairs in the array to get the count of bad pairs.

**⌚ Complexity**

**Time complexity:**
O(n)
**Space complexity:**
O(n)

**✅**

_Explanation source: [original post](https://leetcode.com/problems/count-number-of-bad-pairs/solutions/6395908/)_

```python
class Solution2364_CountNumberOfBadPairs_Approach3:
    def countBadPairs(self, nums: List[int]) -> int:
        return (n:=len(nums))*(n-1)//2-sum(f*(f-1)//2 for f in Counter(x-i for i, x in enumerate(nums)).values())
```
