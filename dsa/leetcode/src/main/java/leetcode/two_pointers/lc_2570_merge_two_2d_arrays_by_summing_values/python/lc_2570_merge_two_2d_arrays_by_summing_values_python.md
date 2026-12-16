[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2570 — Merge Two 2D Arrays by Summing Values (Python)

## 📖 Problem Statement

You are given two **2D** integer arrays `nums1` and `nums2.`

  * `nums1[i] = [id_i, val_i]` indicate that the number with the id `id_i` has a value equal to `val_i`.
  * `nums2[i] = [id_i, val_i]` indicate that the number with the id `id_i` has a value equal to `val_i`.



Each array contains **unique** ids and is sorted in **ascending** order by id.

Merge the two arrays into one array that is sorted in ascending order by id, respecting the following conditions:

  * Only ids that appear in at least one of the two arrays should be included in the resulting array.
  * Each id should be included **only once** and its value should be the sum of the values of this id in the two arrays. If the id does not exist in one of the two arrays, then assume its value in that array to be `0`.



Return _the resulting array_. The returned array must be sorted in ascending order by id.

**Example 1:**
    
    
    **Input:** nums1 = [[1,2],[2,3],[4,5]], nums2 = [[1,4],[3,2],[4,1]]
    **Output:** [[1,6],[2,3],[3,2],[4,6]]
    **Explanation:** The resulting array contains the following:
    - id = 1, the value of this id is 2 + 4 = 6.
    - id = 2, the value of this id is 3.
    - id = 3, the value of this id is 2.
    - id = 4, the value of this id is 5 + 1 = 6.
    

**Example 2:**
    
    
    **Input:** nums1 = [[2,4],[3,6],[5,5]], nums2 = [[1,3],[4,3]]
    **Output:** [[1,3],[2,4],[3,6],[4,3],[5,5]]
    **Explanation:** There are no common ids, so we just include each id with its value in the resulting list.
    

**Constraints:**

  * `1 <= nums1.length, nums2.length <= 200`
  * `nums1[i].length == nums2[j].length == 2`
  * `1 <= id_i, val_i <= 1000`
  * Both arrays contain unique ids.
  * Both arrays are in strictly ascending order by id.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2570_MergeTwo2dArraysBySummingValues_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_2570_merge_two_2d_arrays_by_summing_values/Solution2570_MergeTwo2dArraysBySummingValues_Approach1_test.py) · [`Solution2570_MergeTwo2dArraysBySummingValues_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_2570_merge_two_2d_arrays_by_summing_values/Solution2570_MergeTwo2dArraysBySummingValues_Approach2_test.py) · [`Solution2570_MergeTwo2dArraysBySummingValues_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_2570_merge_two_2d_arrays_by_summing_values/Solution2570_MergeTwo2dArraysBySummingValues_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2570_MergeTwo2dArraysBySummingValues_Approach1.py`](./Solution2570_MergeTwo2dArraysBySummingValues_Approach1.py)

```python
class Solution2570_MergeTwo2dArraysBySummingValues_Approach1:
    def mergeArrays(
        self, nums1: List[List[int]], nums2: List[List[int]]
    ) -> List[List[int]]:
        key_to_sum = {}

        # Copying the array nums1 to the map.
        for nums in nums1:
            key_to_sum[nums[0]] = nums[1]

        # Adding the values to existing keys or create new entries.
        for nums in nums2:
            key_to_sum[nums[0]] = key_to_sum.get(nums[0], 0) + nums[1]

        merged_array = []
        for key, value in sorted(key_to_sum.items()):
            merged_array.append([key, value])

        return merged_array
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2570_MergeTwo2dArraysBySummingValues_Approach2.py`](./Solution2570_MergeTwo2dArraysBySummingValues_Approach2.py)

```python
class Solution2570_MergeTwo2dArraysBySummingValues_Approach2:
    def mergeArrays(
        self, nums1: list[list[int]], nums2: list[list[int]]
    ) -> list[list[int]]:
        N1, N2 = len(nums1), len(nums2)
        ptr1, ptr2 = 0, 0

        merged_array = []
        while ptr1 < N1 and ptr2 < N2:
            # If the id is same, add the values and insert to the result.
            # Increment both pointers.
            if nums1[ptr1][0] == nums2[ptr2][0]:
                merged_array.append(
                    [nums1[ptr1][0], nums1[ptr1][1] + nums2[ptr2][1]]
                )
                ptr1 += 1
                ptr2 += 1
            elif nums1[ptr1][0] < nums2[ptr2][0]:
                # If the id in nums1 is smaller, add it to result and increment the pointer
                merged_array.append(nums1[ptr1])
                ptr1 += 1
            else:
                # If the id in nums2 is smaller, add it to result and increment the pointer
                merged_array.append(nums2[ptr2])
                ptr2 += 1

        # If pairs are remaining in the nums1, then add them to the result.
        while ptr1 < N1:
            merged_array.append(nums1[ptr1])
            ptr1 += 1

        # If pairs are remaining in the nums2, then add them to the result.
        while ptr2 < N2:
            merged_array.append(nums2[ptr2])
            ptr2 += 1

        return merged_array
```

### 🐍 Python 3: Beats 100% | Merge Two 2D Arrays by Summing Values | Optimized Approach — [`Solution2570_MergeTwo2dArraysBySummingValues_Approach3.py`](./Solution2570_MergeTwo2dArraysBySummingValues_Approach3.py)

#### 📝 Explanation

**Youtube**

---

**🚀 **Beats 100% | Merge Two 2D Arrays by Summing Values | Optimized Approach**

---

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

---

**💡 Problem Breakdown**

We are given two 2D integer arrays **nums1** and **nums2**, where:
- `nums1[i] = [id_i, val_i]` represents an ID with a value.
- `nums2[i] = [id_i, val_i]` represents an ID with a value.

**Goal**

Merge these two arrays into **one sorted 2D array** such that:
1. Each unique `id` appears **only once**.
2. If an `id` exists in both arrays, sum its values.
3. If an `id` appears in only one array, take its value as it is.
4. The final array must be **sorted in ascending order by `id`**.

---

**⏳ Complexity Analysis**

- **Time Complexity:** `O(N + M)`, where `N` and `M` are the sizes of `nums1` and `nums2`.
- **Space Complexity:** `O(N + M)`, for storing merged results.

---

**📝 Code Implementation**

**🔵 Java Solution**

---

**🟢 C++ Solution**

---

**🟣 Python3 Solution**

---

**🔴 C Solution**

---

**🟠 C# Solution**

---

**🟡 JavaScript Solution**

---

**🟣 TypeScript Solution**

---

**🔼 Please Upvote**

💡 **Let me know if you want further optimizations! 🚀🔥**

_Explanation source: [original post](https://leetcode.com/problems/merge-two-2d-arrays-by-summing-values/solutions/6483863/)_

```python
class Solution2570_MergeTwo2dArraysBySummingValues_Approach3:
    def mergeArrays(self, nums1: List[List[int]], nums2: List[List[int]]) -> List[List[int]]:
        result = []
        i, j = 0, 0

        while i < len(nums1) and j < len(nums2):
            if nums1[i][0] == nums2[j][0]:
                result.append([nums1[i][0], nums1[i][1] + nums2[j][1]])
                i += 1
                j += 1
            elif nums1[i][0] < nums2[j][0]:
                result.append(nums1[i])
                i += 1
            else:
                result.append(nums2[j])
                j += 1

        result.extend(nums1[i:])
        result.extend(nums2[j:])

        return result
```
