[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2966 — Divide Array Into Arrays With Max Difference (Python)

## 📖 Problem Statement

You are given an integer array `nums` of size `n` where `n` is a multiple of 3 and a positive integer `k`.

Divide the array `nums` into `n / 3` arrays of size **3** satisfying the following condition:

  * The difference between **any** two elements in one array is **less than or equal** to `k`.



Return a **2D** array containing the arrays. If it is impossible to satisfy the conditions, return an empty array. And if there are multiple answers, return **any** of them.

**Example 1:**

**Input:** nums = [1,3,4,8,7,9,3,5,1], k = 2

**Output:** [[1,1,3],[3,4,5],[7,8,9]]

**Explanation:**

The difference between any two elements in each array is less than or equal to 2.

**Example 2:**

**Input:** nums = [2,4,2,2,5,2], k = 2

**Output:** []

**Explanation:**

Different ways to divide `nums` into 2 arrays of size 3 are:

  * [[2,2,2],[2,4,5]] (and its permutations)
  * [[2,2,4],[2,2,5]] (and its permutations)



Because there are four 2s there will be an array with the elements 2 and 5 no matter how we divide it. since `5 - 2 = 3 > k`, the condition is not satisfied and so there is no valid division.

**Example 3:**

**Input:** nums = [4,2,9,8,2,12,7,12,10,5,8,5,5,7,9,2,5,11], k = 14

**Output:** [[2,2,2],[4,5,5],[5,5,7],[7,8,8],[9,9,10],[11,12,12]]

**Explanation:**

The difference between any two elements in each array is less than or equal to 14.

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 10^5`
  * `n `is a multiple of 3
  * `1 <= nums[i] <= 10^5`
  * `1 <= k <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach1_test.py`](../../../../../../test/python/arrays/lc_2966_divide_array_into_arrays_with_max_difference/Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach1_test.py) · [`Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach2_test.py`](../../../../../../test/python/arrays/lc_2966_divide_array_into_arrays_with_max_difference/Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach2_test.py) · [`Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach3_test.py`](../../../../../../test/python/arrays/lc_2966_divide_array_into_arrays_with_max_difference/Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach1.py`](./Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach1.py)

```python
class Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach1:
    def divideArray(self, nums: List[int], k: int) -> List[List[int]]:
        nums.sort()
        ans = []
        for i in range(0, len(nums), 3):
            if nums[i + 2] - nums[i] > k:
                return []
            ans.append([nums[i], nums[i + 1], nums[i + 2]])
        return ans
```

### 🐍 Python 2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach2.py`](./Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach2.py)

#### 📝 Explanation

---

**✅ Intuition**

The problem asks us to divide the array into groups of **three elements** such that the **maximum difference within any group is ≤ k**.
The first thought is to **sort the array**, then greedily check if every **consecutive triplet** satisfies the condition.

---

**✅ Approach**

1. **Sort the input array**.
2. Traverse the array in steps of 3:

   * Check whether `nums[i + 2] - nums[i] <= k` (which ensures the max difference in the triplet is within `k`).
   * If valid, add `[nums[i], nums[i+1], nums[i+2]]` to the result.
   * Otherwise, return `[]` (as we cannot form a valid group).
3. After all groups are formed, return the final list.

---

**✅ Complexity**

* **Time complexity:** $O(n \log n)$
  Due to sorting.
* **Space complexity:** $O(n)$
  For storing the result groups.
  ----

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/divide-array-into-arrays-with-max-difference/solutions/6856553/)_

```python
class Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach2:
    def divideArray(self, nums: List[int], k: int) -> List[List[int]]:
        nums.sort()
        res = []

        for i in range(0, len(nums), 3):
            if i + 2 >= len(nums) or nums[i + 2] - nums[i] > k:
                return []
            res.append([nums[i], nums[i + 1], nums[i + 2]])

        return res
```

### 🐍 Python 3: Counting Sort with time O(n+m) vs Sort->1-liner||74ms Beats 100% — [`Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach3.py`](./Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
If normal sort is applied, the time complexity becomes at leat $O(n\log n)$, but running time is 98ms & beats 100%; the python code is 1-liner.

Due to the constraints `1 <= nums[i] <= 10^5,
1 <= k <= 10^5`, using a variant for counting sort is possible. The elapsed time for the revised C++ code  is even faster, 74ms & beats 100%!!! The C code is rare which needs knowledge learned from old school , & is also implemented.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Iterates through nums, updating frequency (`freq`) and tracking `xMax` and `xMin`.
2. A nested for loop iterates over the range of possible values.
Inner loop adds elements to `vec3` and checks conditions for creating subarrays in groups of 3.

|Method| elapsed time| Time record | Space |
|---|---|---|---|
|C++ sort|98ms|100%|109.71MB|
|C++ counting sort|74ms|100%|108.99MB|
|python sort|688ms|98.57%|30.85MB|
|python 1-liner sort|738ms|84.65%|30.75MB|
|C counting sort|567ms|100%|87.30MB|
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
sort: $O(n\log n)$
counting sort:$$O(n+m)$$ where $m$=xMax-xMin+1
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
counting sort:$$O(10^5)$$
**Python 1-liner**

**C++ Code using sort||98ms beats 100%**

**C, C++ Codes using counting sort||Beats 100%**

**Remark to C solution**

Since someone asked me, some notes are give here.

That is something special for C language. LC's C solution needs mostly the mallocation for pointers.

If you see the declaration of C function like
`
int** divideArray(int* nums, int n, int k, int* returnSize, int** returnColumnSizes){...}
`
The returning  `int**` `ans` must be mallocated & may reguarded as a 2D array. The parameters `int* returnSize`, `int** returnColumnSizes` are the variables so-called calling by address.

`returnSize` is `int*` pointer for which `*returnSize` is in fact the value for the size of returning size of for the 1st index of 2D array `ans`. Set `*returnSize=0;`  just to make sure the returning size is really 0, otherwise it cannot pass the complier.

`returnColumnSize` is `int**` pointer(pointer of pointer); its dereference,
 i.e. `*returnColumnSize` may be reguarded as the array of ColumnSize which should be mallocated and assigned values with all 3.

_Explanation source: [original post](https://leetcode.com/problems/divide-array-into-arrays-with-max-difference/solutions/4656943/)_

```python
class Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach3:
    def divideArray(self, nums: List[int], k: int) -> List[List[int]]:
        return (n:=sorted(nums)) and ([] if any(n[3*i+2]-n[3*i]>k for i in range(len(n)//3)) else [n[3*i:3*i+3] for i in range(len(n)//3)])
```
