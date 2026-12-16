[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2294 — Partition Array Such That Maximum Difference Is K (Python)

## 📖 Problem Statement

You are given an integer array `nums` and an integer `k`. You may partition `nums` into one or more **subsequences** such that each element in `nums` appears in **exactly** one of the subsequences.

Return _the**minimum** number of subsequences needed such that the difference between the maximum and minimum values in each subsequence is **at most** _`k` _._

A **subsequence** is a sequence that can be derived from another sequence by deleting some or no elements without changing the order of the remaining elements.

**Example 1:**
    
    
    **Input:** nums = [3,6,1,2,5], k = 2
    **Output:** 2
    **Explanation:**
    We can partition nums into the two subsequences [3,1,2] and [6,5].
    The difference between the maximum and minimum value in the first subsequence is 3 - 1 = 2.
    The difference between the maximum and minimum value in the second subsequence is 6 - 5 = 1.
    Since two subsequences were created, we return 2. It can be shown that 2 is the minimum number of subsequences needed.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3], k = 1
    **Output:** 2
    **Explanation:**
    We can partition nums into the two subsequences [1,2] and [3].
    The difference between the maximum and minimum value in the first subsequence is 2 - 1 = 1.
    The difference between the maximum and minimum value in the second subsequence is 3 - 3 = 0.
    Since two subsequences were created, we return 2. Note that another optimal solution is to partition nums into the two subsequences [1] and [2,3].
    

**Example 3:**
    
    
    **Input:** nums = [2,2,4,5], k = 0
    **Output:** 3
    **Explanation:**
    We can partition nums into the three subsequences [2,2], [4], and [5].
    The difference between the maximum and minimum value in the first subsequences is 2 - 2 = 0.
    The difference between the maximum and minimum value in the second subsequences is 4 - 4 = 0.
    The difference between the maximum and minimum value in the third subsequences is 5 - 5 = 0.
    Since three subsequences were created, we return 3. It can be shown that 3 is the minimum number of subsequences needed.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^5`
  * `0 <= k <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach1_test.py`](../../../../../../test/python/arrays/lc_2294_partition_array_such_that_maximum_difference_is_k/Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach1_test.py) · [`Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach2_test.py`](../../../../../../test/python/arrays/lc_2294_partition_array_such_that_maximum_difference_is_k/Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach2_test.py) · [`Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach3_test.py`](../../../../../../test/python/arrays/lc_2294_partition_array_such_that_maximum_difference_is_k/Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach1.py`](./Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach1.py)

```python
class Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach1:
    def partitionArray(self, nums: list[int], k: int) -> int:
        nums.sort()
        ans = 1
        rec = nums[0]
        for num in nums:
            if num - rec > k:
                ans += 1
                rec = num
        return ans
```

### 🐍 Python 2: Greedy Counting sort vs Sort+binary search|C++beats 100% Py3 — [`Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach2.py`](./Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Use the similar method like solving yesterday's daily question [2966. Divide Array Into Arrays With Max Difference](https://leetcode.com/problems/divide-array-into-arrays-with-max-difference/solutions/6855627/counting-sort-cc-vs-py3-1-linerbeats-100-xbs8), i.e Greedy + Counting sort, is the method.

This question asks how many partitions it could be. Just consider the min & max of this subsequence could be for which `max-min<=k`; Greedy sorting is the method. For comparison, a method using builtin sort+ binary search is implemented which has run time 33ms, slow!
**Approach**

<!-- Describe your approach to solving the problem. -->
[Please turn on the English subtitles if necessary]
1. if `|nums|==1` return 1 which is the edge case
2. Declare the C-array `freq[100001]={0}` due to the constraints.
3. Set `xMax=-1` initially
4. Use a loop to count `freq[x]` for x in `nums` & to find `xMax=max(nums)`
5. Let `partitions=0` be the desired returning answer
6. Proceed the nested loop as follows

**comparisons among different methods**

|Method| elapsed time| Time record | Space |
|---|---|---|---|
|C++ sort|32ms|75.46%|86.92MB|
|C++ counting sort|0ms|100%|87.45MB|
|python counting sort|43ms|98.35%|29.08MB|
|C++ sort+ binary search|33ms|70.52%|86.74MB|
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
counting sort: $O(n+m)$ where $m=\max(nums)$
sort+binary search: $O(n\log n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(100001)$
sort: $O(1)$
**Code|C++ 0ms**

**Python code done in film|43ms beats 98.35%**

**C++ sort+binary search |33ms**

_Explanation source: [original post](https://leetcode.com/problems/partition-array-such-that-maximum-difference-is-k/solutions/6859518/)_

```python
class Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach2:
    def partitionArray(self, nums: List[int], k: int) -> int:
        if len(nums)==1: return 1
        xMax=max(nums)
        freq=[0]*(1+xMax)
        for x in nums:
            freq[x]+=1
        par, x=0, 0
        while x<=xMax:
            while x<=xMax and freq[x]==0:
                x+=1
            if x>xMax: break
            end=x+k
            par+=1
            x=end+1
        return par
```

### 🐍 Python 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach3.py`](./Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach3.py)

#### 📝 Explanation

---
----

**💡 Intuition**

To group elements such that the maximum difference within any group is at most `k`, sort the array and use a greedy approach. Start a new group when the difference between the current element and the first element of the group exceeds `k`.

---

**🧠 Approach**

1. **Sort the array** to ensure elements are in increasing order.
2. Use two pointers:

   * `l` marks the start of the current group.
   * Iterate through the array; if `nums[i] - nums[l] > k`, increment the group count and reset `l = i`.
3. Return the count of groups.

---

**⏱️ Complexity**

* **Time complexity:** $O(n \log n)$ for sorting.
* **Space complexity:** $O(1)$ (in-place sorting and constant extra space).

---

**✅ Code**

---

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/partition-array-such-that-maximum-difference-is-k/solutions/6861444/)_

```python
class Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach3:
    def partitionArray(self, nums: list[int], k: int) -> int:
        nums.sort()
        ans = 1
        l = 0
        for i in range(1, len(nums)):
            if nums[i] - nums[l] > k:
                ans += 1
                l = i
        return ans
```
