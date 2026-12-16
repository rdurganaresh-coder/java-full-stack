[← Back to Trees & Tries](../../README.md)

# 🧩 #2179 — Count Good Triplets in an Array (Python)

## 📖 Problem Statement

You are given two **0-indexed** arrays `nums1` and `nums2` of length `n`, both of which are **permutations** of `[0, 1, ..., n - 1]`.

A **good triplet** is a set of `3` **distinct** values which are present in **increasing order** by position both in `nums1` and `nums2`. In other words, if we consider `pos1_v` as the index of the value `v` in `nums1` and `pos2_v` as the index of the value `v` in `nums2`, then a good triplet will be a set `(x, y, z)` where `0 <= x, y, z <= n - 1`, such that `pos1_x < pos1_y < pos1_z` and `pos2_x < pos2_y < pos2_z`.

Return _the**total number** of good triplets_.

**Example 1:**
    
    
    **Input:** nums1 = [2,0,1,3], nums2 = [0,1,2,3]
    **Output:** 1
    **Explanation:** 
    There are 4 triplets (x,y,z) such that pos1_x < pos1_y < pos1_z. They are (2,0,1), (2,0,3), (2,1,3), and (0,1,3). 
    Out of those triplets, only the triplet (0,1,3) satisfies pos2_x < pos2_y < pos2_z. Hence, there is only 1 good triplet.
    

**Example 2:**
    
    
    **Input:** nums1 = [4,0,1,3,2], nums2 = [4,1,0,2,3]
    **Output:** 4
    **Explanation:** The 4 good triplets are (4,0,3), (4,0,2), (4,1,3), and (4,1,2).
    

**Constraints:**

  * `n == nums1.length == nums2.length`
  * `3 <= n <= 10^5`
  * `0 <= nums1[i], nums2[i] <= n - 1`
  * `nums1` and `nums2` are permutations of `[0, 1, ..., n - 1]`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2179_CountGoodTripletsInAnArray_Approach1_test.py`](../../../../../../test/python/trees/lc_2179_count_good_triplets_in_an_array/Solution2179_CountGoodTripletsInAnArray_Approach1_test.py) · [`Solution2179_CountGoodTripletsInAnArray_Approach2_test.py`](../../../../../../test/python/trees/lc_2179_count_good_triplets_in_an_array/Solution2179_CountGoodTripletsInAnArray_Approach2_test.py) · [`Solution2179_CountGoodTripletsInAnArray_Approach3_test.py`](../../../../../../test/python/trees/lc_2179_count_good_triplets_in_an_array/Solution2179_CountGoodTripletsInAnArray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2179_CountGoodTripletsInAnArray_Approach1.py`](./Solution2179_CountGoodTripletsInAnArray_Approach1.py)

```python
class FenwickTree:
    def __init__(self, size):
        self.tree = [0] * (size + 1)

    def update(self, index, delta):
        index += 1
        while index <= len(self.tree) - 1:
            self.tree[index] += delta
            index += index & -index

    def query(self, index):
        index += 1
        res = 0
        while index > 0:
            res += self.tree[index]
            index -= index & -index
        return res


class Solution2179_CountGoodTripletsInAnArray_Approach1:
    def goodTriplets(self, nums1: List[int], nums2: List[int]) -> int:
        n = len(nums1)
        pos2, reversedIndexMapping = [0] * n, [0] * n
        for i, num2 in enumerate(nums2):
            pos2[num2] = i
        for i, num1 in enumerate(nums1):
            reversedIndexMapping[pos2[num1]] = i
        tree = FenwickTree(n)
        res = 0
        for value in range(n):
            pos = reversedIndexMapping[value]
            left = tree.query(pos)
            tree.update(pos, 1)
            right = (n - 1 - pos) - (value - left)
            res += left * right
        return res
```

### 🐍 Python 2: 🔥BEATS 💯%🎯 | 3 Approach |✨SUPER EASY BEGINNERS👏| JAVA | JS | C | C++ | PYTHON | DART — [`Solution2179_CountGoodTripletsInAnArray_Approach2.py`](./Solution2179_CountGoodTripletsInAnArray_Approach2.py)

#### 📝 Explanation

---
---

-----
-----
**Approach 1 (BruteForce (TLE) - DP)**

---

**💡 Intuition**

The problem is asking for the number of **good triplets** that appear as **subsequences in the same order** in both arrays `nums1` and `nums2`. A natural way to approach this is to generate **all common subsequences** of both arrays and extract triplets (length-3 subsequences) from them. We can then count the number of unique such triplets.

---

**⚙️ Approach**

1. **Recursive Dynamic Programming with Memoization**:
   We define a recursive function `dp(i, j)` that computes all common subsequences starting from indices `i` in `nums1` and `j` in `nums2`. Memoization is used to avoid recomputation.

2. **Generate All Common Subsequences**:
   Using the `dp` function, we generate all subsequences that appear in both `nums1` and `nums2` in the same relative order.

3. **Filter for Valid Triplets**:
   We only keep subsequences longer than length 2. Then, for each such sequence, we extract all unique combinations of triplets using three nested loops.

4. **Avoid Duplicates**:
   We use a `Set<String>` to store unique triplets by converting them to comma-separated strings.

---

**⏱ Complexity**

- **Time Complexity**:
  - Worst-case exponential due to recursive generation of all subsequences:
    $$O(3^{\min(n, m)})$$
    where `n` and `m` are the lengths of `nums1` and `nums2`.
  - Extracting triplets from each subsequence adds another factor depending on the number and length of common subsequences.

- **Space Complexity**:
  - Memoization storage:
    $$O(n \cdot m)$$ keys × average size of sets of lists.
  - Total space depends on the number of unique subsequences and triplets, which could be large:
    $$O(k \cdot l)$$ where `k` is the number of subsequences and `l` is their average length.

---

**✅ Code**

---
---

**Approach 2 (Fenwick Tree)**

---

------

**💡 Intuition**

The problem is to find the number of **good triplets** where triplets `(i, j, k)` satisfy `nums1[i] < nums1[j] < nums1[k]` and these indices also appear in the same order in `nums2`. The goal is to efficiently compute this using data structures that allow us to count occurrences of elements satisfying the constraints for each potential triplet.

We use a **Fenwick Tree (Binary Indexed Tree)** for both the left and right side queries. The idea is to calculate for each element in `nums1`, how many elements to the left are smaller (`left`), and how many elements to the right are larger (`right`), then multiply them to get the total number of good triplets.

---

**⚙️ Approach**

1. **Position Mapping**:
   First, we map each element of `nums1` to its position in `nums2` using a hash map `pos2`. This allows us to compare the positions of elements in `nums1` relative to `nums2`.

2. **Fenwick Tree (BIT)**:
   We use two Fenwick Trees (`bitLeft` and `bitRight`):
   - `bitLeft`: This will be used to track how many elements to the left of the current element in `nums1` are smaller.
   - `bitRight`: This will track how many elements to the right of the current element in `nums1` are larger.

3. **Count Right Side First**:
   Traverse `nums1` from right to left, and for each element, calculate how many elements larger than it have appeared so far using `bitRight`. Update `bitRight` to include the current element's position after processing.

4. **Count Left and Calculate Triplets**:
   Traverse `nums1` from left to right, and for each element, calculate how many elements smaller than it have appeared on the left using `bitLeft`. Then, using the precomputed `rightCount`, calculate the number of valid triplets by multiplying the left count and right count. Update `bitLeft` after processing the element.

5. **Result**:
   The final result is the sum of all valid triplets computed during the traversal.

---

**⏱ Complexity**

- **Time Complexity**:
  Each update and query operation in the Fenwick Tree takes `O(log n)`. Since we perform an update and query for each element in `nums1`, the total time complexity is:
  $$O(n \log n)$$ where `n` is the length of `nums1`.

- **Space Complexity**:
  We store the positions of elements (`pos2`), the mapped positions of `nums1` in `nums2` (`mapped`), and the Fenwick Trees (`bitLeft` and `bitRight`), each of which takes `O(n)` space. Thus, the space complexity is:
  $$O(n)$$.

---

**✅ Code**

-----
-----

**Approach 3**

---

**💡 Intuition**

We want to count triplets `(i, j, k)` in two arrays `nums1` and `nums2`, where:
- `nums1[i] < nums1[j] < nums1[k]` (in `nums1`)
- These triplets also appear in the same relative order in `nums2`.

The core idea here is to:
1. **Map values of `nums1` to their indices**, so we can easily compare their positions.
2. **Sort and count** the elements in `nums1` as we iterate over `nums2`, calculating how many smaller elements appear before the current element (for the left side) and how many larger elements appear after (for the right side).

To achieve efficient counting, we use a **binary search** approach to find the positions of elements in `sortedIndices`, ensuring that the complexity of insertion and counting is kept minimal.

---

**⚙️ Approach**

1. **Mapping Values to Indices**:
   For each element in `nums1`, we store its index in a map (`valueToIndex`). This allows us to quickly find the index of any element from `nums2` in `nums1`.

2. **Sorted Indices List**:
   We maintain a list `sortedIndices` that stores the indices of elements from `nums2` that we've processed so far, **sorted in ascending order**. For each element in `nums2`, we find:
   - **Left Count**: The number of elements in `sortedIndices` that are smaller than the current element's index.
   - **Right Count**: The number of elements greater than the current index in `nums1` (calculated from the total number of elements in `nums1` and the left count).

3. **Binary Search for Position**:
   To efficiently find how many elements in `sortedIndices` are smaller than the current index, we use a helper function `_binarySearchInsertPosition`, which performs a binary search to find the insertion point in the sorted list.

4. **Count Triplets**:
   For each element in `nums2`, the total number of triplets is incremented by the product of `leftCount` and `rightCount`.

5. **Insert Element**:
   After counting the triplets for the current element, its index is inserted into `sortedIndices` at the correct position using the binary search helper.

---

**⏱ Complexity**

- **Time Complexity**:
  - **Mapping indices**: O(n), where `n` is the length of `nums1`.
  - **Binary search and insert**: For each element in `nums2`, both the binary search and insertion take O(log n), and this is done `n` times. So the total complexity for this part is O(n log n).
  - Therefore, the overall time complexity is:
    $$O(n \log n)$$

- **Space Complexity**:
  - We store the mapping (`valueToIndex`) and the sorted indices list (`sortedIndices`), both of which take O(n) space.
  - The space complexity is:
    $$O(n)$$

---

**✅ Code**

----
----
 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/count-good-triplets-in-an-array/solutions/6652444/)_

```python
class Solution2179_CountGoodTripletsInAnArray_Approach2:
    def goodTriplets(self, nums1, nums2):
        result = self.all_common_subsequences(nums1, nums2)
        return len(self.extract_triplets(result))

    def all_common_subsequences(self, nums1, nums2):
        memo = {}

        def dp(i, j):
            key = f"{i}|{j}"
            if key in memo:
                return memo[key]

            result = set()

            if i >= len(nums1) or j >= len(nums2):
                result.add(())
            else:
                if nums1[i] == nums2[j]:
                    for subseq in dp(i + 1, j + 1):
                        result.add((nums1[i],) + subseq)

                for subseq in dp(i + 1, j):
                    result.add(subseq)
                for subseq in dp(i, j + 1):
                    result.add(subseq)

            memo[key] = result
            return result

        all_subsequences = dp(0, 0)
        return [list(seq) for seq in all_subsequences if len(seq) > 2]

    def extract_triplets(self, subsequences):
        triplets = set()

        for subseq in subsequences:
            n = len(subseq)
            for i in range(n - 2):
                for j in range(i + 1, n - 1):
                    for k in range(j + 1, n):
                        triplet = (subseq[i], subseq[j], subseq[k])
                        triplets.add(triplet)

        return {list(triplet) for triplet in triplets}
```

### 🐍 Python 3: 🔥🏴‍☠️ ONE PIECE - HOW IT'S DONE? VIDEO/SHORT 🔥🏴‍☠️ - STEP BY STEP SIMPLE EASIEST EXPLANATION🧠 — [`Solution2179_CountGoodTripletsInAnArray_Approach3.py`](./Solution2179_CountGoodTripletsInAnArray_Approach3.py)

#### 📝 Explanation

**🔍 **Detailed Video**

>**Explained Clearly with Mapping, Fenwick Tree, Dry Run & Complexity (with Luffy’s Strategy) 🏴‍☠️**

📺 Watch here:

**⚡ **Short Video**

>**Luffy’s Trick – explained within 120 Seconds**

▶️ Watch the short:

---

**🧠 PROBLEM OVERVIEW – “A Triple Alliance?”**

🎤 **[Luffy]:**
*“Yohohoho~ today’s adventure ain’t about finding the One Piece… It’s about forming a powerful trio! Imagine picking three Straw Hats — x, y, z — who show up in the **same order** in both Luffy’s memory and Nami’s logbook. If they match in **both maps**, it’s a *Good Triplet*! And our mission? Count ‘em all!”*

> Both `nums1` and `nums2` are shufflings of `[0, 1, ..., n-1]`.
> A triplet `(x, y, z)` is **good** if their order is preserved in both arrays.

---

**📦 EXAMPLE EXPLAINED**

🎤
*“Look for triplets in `nums1` where x < y < z — and make sure they follow the **same order** in `nums2`. For this one, only (0, 1, 3) fits the bill. So answer? Just **1**!”*

---

**🔍 INTUITION – “Why Is This Even Hard?”**

🎤 **[Robin]:**
*"Try every possible triplet? Sounds logical, right?"*

😒 **...until `n = 10^5`.**
Then it's not coding — it's a torture method for your CPU 💀.

---

**🧭 STRATEGY – “How Luffy Would Solve It... With a Map!” 🗺️**

**Use Binary Indexed Tree (Fenwick Tree)!**
It helps us track counts of smaller elements efficiently 💡

1. First, map each number in `nums1` to its **position in `nums2`**.
2. Then loop through `nums1` to:
   - Count **how many smaller values appeared before** it in `nums2` → `left[i]`
   - Count **how many greater values appear after** it → `right[i]`
3. Multiply `left[i] * right[i]` for all `i` → gives number of triplets with element `i` in the middle.

---

**💻 CODE**

---

**🧪 DRY RUN – “Now This Zoro Can Follow!”**

Let’s walk through this input step-by-step (and this time, **Zoro won’t get lost**):

1. **Mapped to positions in nums2:**

| nums1 Val | Position in nums2 | `mapped` |
|-----------|-------------------|----------|
| 2         | 2                 | 2        |
| 0         | 0                 | 0        |
| 1         | 1                 | 1        |
| 3         | 3                 | 3        |

---

2. **Calculate left[] and right[]**

| i | mapped[i] | `left[i]` (smaller before) | `right[i]` (greater after) |
|---|-----------|----------------------------|-----------------------------|
| 0 | 2         | 0                          | 1                           |
| 1 | 0         | 0                          | 2                           |
| 2 | 1         | 1                          | 1                           |
| 3 | 3         | 3                          | 0                           |

---

3. **Multiply and sum:**

🎯 **Total = 1 Good Triplet!**

---

**🙄 WHY USE BIT THOUGH?**

🎤

> “Yeah sure, go ahead and brute force every triplet!
> That’ll only take… forever and a half 🙃.”

**Brute Force = O(n³)** → Nope 🚫
**BIT = O(n log n)** → YES ✅

🎤 “BIT helps you ask questions like:
*‘Hey! How many warriors weaker than me have shown up so far?’*
And answers fast — without screaming like Chopper seeing a ghost.”

---

**🧮 COMPLEXITY TABLE**

| Step                         | Time Complexity | Space Complexity |
|------------------------------|-----------------|------------------|
| Build position map           | O(n)            | O(n)             |
| Map nums1 to nums2 indices   | O(n)            | O(n)             |
| BIT update/query for left[]  | O(n log n)      | O(n)             |
| BIT update/query for right[] | O(n log n)      | O(n)             |
| Final result calculation     | O(n)            | O(1)             |
| **Total**                    | **O(n log n)**  | **O(n)**         |

---

**🎉 WRAP-UP – “True Nakama Are Found in Order!”**

🎤 **[Luffy]:**
*“Good triplets are like loyal crewmates — they show up in the same order, no matter which memory you check. With strategy like Robin and speed like Sanji, we counted ‘em using a Binary Indexed Tree. Now THAT’s a power-up!”*

**PLEASE UPVOTE 🏴‍☠️🔥👍🏻**

**[Learning and sharing as I go. If you're into that and trying to stay consistent too — come along, playlist’s up 🔗](https://www.youtube.com/playlist?list=PL4DTkjaxCA5vSLnrA8N2K_d06m3v3P4Kw)**

_Explanation source: [original post](https://leetcode.com/problems/count-good-triplets-in-an-array/solutions/6651813/)_

```python
class Solution2179_CountGoodTripletsInAnArray_Approach3:
    def goodTriplets(self, nums1: List[int], nums2: List[int]) -> int:
        n = len(nums1)

        # Map each number to its index in nums2 – so we know their "real" position
        pos = [0] * n
        for i, val in enumerate(nums2):
            pos[val] = i

        # Convert nums1 into the 'mapped' world of nums2
        mapped = [pos[val] for val in nums1]

        # Basic Binary Indexed Tree setup
        def update(bit, idx, val):
            while idx < len(bit):
                bit[idx] += val
                idx += idx & -idx

        def query(bit, idx):
            res = 0
            while idx > 0:
                res += bit[idx]
                idx -= idx & -idx
            return res

        left = [0] * n
        bit = [0] * (n + 2)  # +2 to avoid boundary screams

        for i in range(n):
            # How many elements < mapped[i] have I seen so far?
            left[i] = query(bit, mapped[i])
            update(bit, mapped[i] + 1, 1)  # BIT is 1-indexed... of course 🙄

        right = [0] * n
        bit = [0] * (n + 2)

        for i in reversed(range(n)):
            # How many elements > mapped[i] are still left?
            right[i] = query(bit, n) - query(bit, mapped[i] + 1)
            update(bit, mapped[i] + 1, 1)

        # Total good triplets = left[i] * right[i] for each i being the middle of triplet
        return sum(left[i] * right[i] for i in range(n))
```
