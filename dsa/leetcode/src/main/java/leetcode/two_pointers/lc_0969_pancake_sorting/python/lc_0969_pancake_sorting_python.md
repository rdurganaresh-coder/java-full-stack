[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #969 — Pancake Sorting (Python)

## 📖 Problem Statement

Given an array of integers `arr`, sort the array by performing a series of **pancake flips**.

In one pancake flip we do the following steps:

  * Choose an integer `k` where `1 <= k <= arr.length`.
  * Reverse the sub-array `arr[0...k-1]` (**0-indexed**).



For example, if `arr = [3,2,1,4]` and we performed a pancake flip choosing `k = 3`, we reverse the sub-array `[3,2,1]`, so `arr = [_1_ ,_2_ ,_3_ ,4]` after the pancake flip at `k = 3`.

Return _an array of the_`k` _-values corresponding to a sequence of pancake flips that sort_`arr`. Any valid answer that sorts the array within `10 * arr.length` flips will be judged as correct.

**Example 1:**
    
    
    **Input:** arr = [3,2,4,1]
    **Output:** [4,2,4,3]
    **Explanation:**
    We perform 4 pancake flips, with k values 4, 2, 4, and 3.
    Starting state: arr = [3, 2, 4, 1]
    After 1st flip (k = 4): arr = [_1_ , _4_ , _2_ , _3_]
    After 2nd flip (k = 2): arr = [_4_ , _1_ , 2, 3]
    After 3rd flip (k = 4): arr = [_3_ , _2_ , _1_ , _4_]
    After 4th flip (k = 3): arr = [_1_ , _2_ , _3_ , 4], which is sorted.
    

**Example 2:**
    
    
    **Input:** arr = [1,2,3]
    **Output:** []
    **Explanation:** The input is already sorted, so there is no need to flip anything.
    Note that other answers, such as [3, 3], would also be accepted.
    

**Constraints:**

  * `1 <= arr.length <= 100`
  * `1 <= arr[i] <= arr.length`
  * All integers in `arr` are unique (i.e. `arr` is a permutation of the integers from `1` to `arr.length`).

---

## 🐍 Python Solutions

**Python tests:** [`Solution0969_PancakeSorting_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0969_pancake_sorting/Solution0969_PancakeSorting_Approach1_test.py) · [`Solution0969_PancakeSorting_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0969_pancake_sorting/Solution0969_PancakeSorting_Approach2_test.py) · [`Solution0969_PancakeSorting_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_0969_pancake_sorting/Solution0969_PancakeSorting_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0969_PancakeSorting_Approach1.py`](./Solution0969_PancakeSorting_Approach1.py)

```python
class Solution0969_PancakeSorting_Approach1:
    def pancakeSort(self, A: List[int]) -> List[int]:
        """ sort like bubble-sort
            sink the largest number to the bottom at each round
        """
        def flip(sublist, k):
            i = 0
            while i < k / 2:
                sublist[i], sublist[k-i-1] = sublist[k-i-1], sublist[i]
                i += 1

        ans = []
        value_to_sort = len(A)
        while value_to_sort > 0:
            # locate the position for the value to sort in this round
            index = A.index(value_to_sort)

            # sink the value_to_sort to the bottom,
            #   with at most two steps of pancake flipping.
            if index != value_to_sort - 1:
                # flip the value to the head if necessary
                if index != 0:
                    ans.append(index+1)
                    flip(A, index+1)
                # now that the value is at the head, flip it to the bottom
                ans.append(value_to_sort)
                flip(A, value_to_sort)

            # move on to the next round
            value_to_sort -= 1

        return ans
```

### 🐍 Python 2: 🔥From Bill Gates' Research Paper to LeetCode | Pancake Sorting | Greedy + Prefix Reversal — [`Solution0969_PancakeSorting_Approach2.py`](./Solution0969_PancakeSorting_Approach2.py)

#### 📝 Explanation

**Intuition**

The main idea is to place the largest remaining element at its correct position in each iteration.

We can only perform prefix reversals (flips), so we use at most two flips to move the current maximum element to its correct position:

1. Bring the maximum element to the beginning.
2. Move it from the beginning to its correct position.

After placing the maximum element, we reduce the unsorted portion and repeat.

[👉Bill Gates' Research Paper Link :- Click](https://smallpdf.com/file#s=cc76bad3-9fef-417a-b707-e78a02dd1332)

**Approach**

1. Initialize `end = arr.length` and an empty list `ans` to store flip operations.
2. Find the index of the current maximum element (`end`) using the `find()` method.
3. Flip the array from index `0` to `idx` to bring the maximum element to the beginning.
4. Flip the array from index `0` to `end - 1` to move the maximum element to its correct position.
5. Store both flip sizes (`idx + 1` and `end`) in the answer list.
6. Decrease `end` and repeat until the array is sorted.
7. Return the list of flip operations.

**Complexity Analysis**

- **Time Complexity: O(n²)** — Finding the maximum element takes O(n), and flipping takes O(n) in the worst case. We repeat this process for each element.
- **Space Complexity: O(1) auxiliary space** — We modify the input array in place. The answer list is excluded from auxiliary space.

_Explanation source: [original post](https://leetcode.com/problems/pancake-sorting/solutions/8643452/)_

```python
class Solution0969_PancakeSorting_Approach2:
    def flip(self, arr, end):
        start = 0

        while start < end:
            arr[start], arr[end] = arr[end], arr[start]
            start += 1
            end -= 1

    def find(self, arr, target):
        for i in range(len(arr)):
            if arr[i] == target:
                return i
        return -1

    def pancakeSort(self, arr):
        end = len(arr)
        ans = []

        while end != 1:
            idx = self.find(arr, end)

            self.flip(arr, idx)
            self.flip(arr, end - 1)

            ans.append(idx + 1)
            ans.append(end)

            end -= 1

        return ans
```

### 🐍 Python 3: Python3 | Greedy solution 🔥 — [`Solution0969_PancakeSorting_Approach3.py`](./Solution0969_PancakeSorting_Approach3.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
I used a greedy approach to solve this problem.

For each value `k`, we want find index `i` of `k`. If index `i` is equal to `k-1`, then we can continue, because it is in the right place. Otherwise, if index `i` isn't at the start of the array already, we flip everything from 0 to index `i`, and update `res`. At each round we also flip everything to its right position, by flipping everything from 0 to `k`.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n^2)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/pancake-sorting/solutions/7574967/)_

```python
class Solution0969_PancakeSorting_Approach3:
    def pancakeSort(self, arr: List[int]) -> List[int]:
        n = len(arr)
        res = []
        for k in range(n, 0, -1):
            i = arr.index(k)

            if i == k - 1:
                continue

            if i != 0:
                arr[:i+1] = arr[:i+1][::-1]
                res.append(i+1)

            arr[:k] = arr[:k][::-1]
            res.append(k)
        return res
```
