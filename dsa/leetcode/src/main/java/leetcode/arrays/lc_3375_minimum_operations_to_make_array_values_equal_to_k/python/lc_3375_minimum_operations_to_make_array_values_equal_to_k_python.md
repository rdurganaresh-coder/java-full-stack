[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3375 — Minimum Operations to Make Array Values Equal to K (Python)

## 📖 Problem Statement

You are given an integer array `nums` and an integer `k`.

An integer `h` is called **valid** if all values in the array that are **strictly greater** than `h` are _identical_.

For example, if `nums = [10, 8, 10, 8]`, a **valid** integer is `h = 9` because all `nums[i] > 9` are equal to 10, but 5 is not a **valid** integer.

You are allowed to perform the following operation on `nums`:

  * Select an integer `h` that is _valid_ for the **current** values in `nums`.
  * For each index `i` where `nums[i] > h`, set `nums[i]` to `h`.



Return the **minimum** number of operations required to make every element in `nums` **equal** to `k`. If it is impossible to make all elements equal to `k`, return -1.

**Example 1:**

**Input:** nums = [5,2,5,4,5], k = 2

**Output:** 2

**Explanation:**

The operations can be performed in order using valid integers 4 and then 2.

**Example 2:**

**Input:** nums = [2,1,2], k = 2

**Output:** -1

**Explanation:**

It is impossible to make all the values equal to 2.

**Example 3:**

**Input:** nums = [9,7,5,3], k = 1

**Output:** 4

**Explanation:**

The operations can be performed using valid integers in the order 7, 5, 3, and 1.

**Constraints:**

  * `1 <= nums.length <= 100 `
  * `1 <= nums[i] <= 100`
  * `1 <= k <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach1_test.py`](../../../../../../test/python/arrays/lc_3375_minimum_operations_to_make_array_values_equal_to_k/Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach1_test.py) · [`Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach2_test.py`](../../../../../../test/python/arrays/lc_3375_minimum_operations_to_make_array_values_equal_to_k/Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach2_test.py) · [`Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach3_test.py`](../../../../../../test/python/arrays/lc_3375_minimum_operations_to_make_array_values_equal_to_k/Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach1.py`](./Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach1.py)

```python
class Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach1:
    def minOperations(self, nums: List[int], k: int) -> int:
        st = set()
        for x in nums:
            if x < k:
                return -1
            elif x > k:
                st.add(x)
        return len(st)
```

### 🐍 Python 2: Efficient Minimum Operations with Set-Based Optimization and Early Exit for Fast Results — [`Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach2.py`](./Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
1. First, we check if the target value 'k' can be achieved. If 'k' is greater than the minimum value in the list 'nums', then it's impossible to achieve 'k' since no operation can increase values beyond the smallest element. Hence, we return -1.
 2. We need to know how many unique elements are in the list, since every unique element gives us  a potential transformation operation. We will count unique elements using a set.
3. If 'k' is already in the list, we subtract 1 from the number of unique elements because no  transformation is needed to achieve 'k'.
4. If 'k' is not in the list, we simply return the count of unique elements in the list.
**Complexity**

- Time complexity:
The time complexity is O(n), where n is the length of the list 'nums'. Converting the list to a  set and checking whether 'k' is in the set are both O(n) operations.

- Space complexity:
The space complexity is O(n) because we use a set to store the unique elements in the list, which requires linear space.

**Conclusion**

 This approach efficiently solves the problem by using a set to count unique elements and performs simple checks to determine if 'k' is already in the list or not. It guarantees a minimal time and space complexity.

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-array-values-equal-to-k/solutions/6631221/)_

```python
class Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach2:
    def minOperations(self, nums, k):
        """
        Function to calculate the minimum number of operations needed to achieve the given value k by applying 
        a specific operation on the list of numbers.

        Parameters:
        nums (List[int]): A list of integers.
        k (int): The target value to be achieved through operations.

        Returns:
        int: The minimum number of operations needed or -1 if it's not possible.
        """
        # Step 1: If 'k' is greater than the smallest number in 'nums', return -1 because it's impossible.
        # We return -1 early, to avoid unnecessary computations when it's clear that the problem cannot be solved.
        if k > min(nums):
            return -1

        # Step 2: Count the number of unique elements in the list by converting it to a set.
        # Converting the list to a set removes duplicates, leaving us with only unique elements.
        unique_elements = set(nums)
        unique_count = len(unique_elements)

        # Step 3: If 'k' is already in the list, return the number of unique elements minus 1.
        # No operation is needed to reach 'k', so we subtract 1 from the unique count.
        if k in unique_elements:
            return unique_count - 1
        else:
            # Step 4: If 'k' is not in the list, return the number of unique elements.
            # In this case, we must perform at least one operation for each unique element in the list.
            return unique_count
```

### 🐍 Python 3: 🔥BEATS 💯%🎯 | Space: O(1) |✨SUPER EASY BEGINNERS👏| JAVA | JS | C | C++ | PYTHON | DART — [`Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach3.py`](./Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach3.py)

#### 📝 Explanation

----

---

**Intuition**

The key insight is to identify how many elements in the array are already equal to `k`, how many are greater than `k`, and whether any are smaller than `k`. If an element is **smaller than `k`**, we cannot transform it into `k` (based on the problem's implied rules), so the task becomes **impossible** in that case.

**Approach**

1. **Sort** the array to process elements in increasing order.
2. Count how many elements are:
   - Exactly equal to `k` (`countK`)
   - **Distinctly** greater than `k` (`greater`)
   - **Less than `k`** (if any, immediately return `-1`)
3. If all elements are already equal to `k`, return `0`.
4. If any element is less than `k`, it's not possible to transform it to `k` → return `-1`.
5. Otherwise, return the number of distinct values **greater than `k`**, since each such distinct value might need a separate operation to reduce it to `k`.

**Complexity**

- **Time complexity:** $$O(n \log n)$$
  Due to sorting the array.

- **Space complexity:** $$O(1)$$
  Only constant extra space is used.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-array-values-equal-to-k/solutions/6632024/)_

```python
class Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach3:
    def minOperations(self, nums: List[int], k: int) -> int:
        nums.sort()
        count_k = 0
        greater = 0
        last_greater = None
        smaller_exist = False

        for num in nums:
            if num == k:
                count_k += 1
            elif num > k:
                if num != last_greater:
                    last_greater = num
                    greater += 1
            else:
                smaller_exist = True

        if count_k == len(nums):
            return 0
        if smaller_exist:
            return -1
        return greater
```
