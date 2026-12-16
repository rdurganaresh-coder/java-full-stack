[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1053 — Previous Permutation With One Swap (Python)

## 📖 Problem Statement

Given an array of positive integers `arr` (not necessarily distinct), return _the_ _lexicographically_ _largest permutation that is smaller than_ `arr`, that can be **made with exactly one swap**. If it cannot be done, then return the same array.

**Note** that a _swap_ exchanges the positions of two numbers `arr[i]` and `arr[j]`

**Example 1:**
    
    
    **Input:** arr = [3,2,1]
    **Output:** [3,1,2]
    **Explanation:** Swapping 2 and 1.
    

**Example 2:**
    
    
    **Input:** arr = [1,1,5]
    **Output:** [1,1,5]
    **Explanation:** This is already the smallest permutation.
    

**Example 3:**
    
    
    **Input:** arr = [1,9,4,6,7]
    **Output:** [1,7,4,6,9]
    **Explanation:** Swapping 9 and 7.
    

**Constraints:**

  * `1 <= arr.length <= 10^4`
  * `1 <= arr[i] <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1053_PreviousPermutationWithOneSwap_Approach1_test.py`](../../../../../../test/python/arrays/lc_1053_previous_permutation_with_one_swap/Solution1053_PreviousPermutationWithOneSwap_Approach1_test.py) · [`Solution1053_PreviousPermutationWithOneSwap_Approach2_test.py`](../../../../../../test/python/arrays/lc_1053_previous_permutation_with_one_swap/Solution1053_PreviousPermutationWithOneSwap_Approach2_test.py)

### 🐍 Python 1: Python3 Simple code 100% — [`Solution1053_PreviousPermutationWithOneSwap_Approach1.py`](./Solution1053_PreviousPermutationWithOneSwap_Approach1.py)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(n)$$

- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/previous-permutation-with-one-swap/solutions/8110210/)_

```python
class Solution1053_PreviousPermutationWithOneSwap_Approach1:
    def prevPermOpt1(self, arr: List[int]) -> List[int]:
        n = len(arr)
        l = 0
        r = n - 1

        for i in range(n - 2, -1, -1):
            if arr[r] < arr[i]:
                l = i
                break
            else:
                r = i

        if r == 0:
            return arr

        for i in range(l + 1, n):
            if arr[l] > arr[i] and arr[i] > arr[r]:
                r = i

        arr[l], arr[r] = arr[r], arr[l]

        return arr
```

### 🐍 Python 2: Python3| C++ | Detailed Optimal Greedy Approach 🔥🔥🔥 — [`Solution1053_PreviousPermutationWithOneSwap_Approach2.py`](./Solution1053_PreviousPermutationWithOneSwap_Approach2.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
I solved this problem with a greedy approach.

We iterate backwards from `n-1` to `0`. The first `arr[i]` that is greater than `arr[i+1]`, means that is the pivot point that we can make the number smaller, without making it too small. We create `largest` and set it to `-1` as a initial value, and now we can iterate backward from `n-1` to index `i`. The largest value that is smaller than the value at index `i` will be swapped with the value at index `i`. Then we can return `arr` early. This is because since we've already done the swap, this is going to be the best so we can just return.

If the given array was the best already, then we'll return `arr` regardless in the end anyway.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$
**PLEASE UPVOTE IF THIS WAS HELPFUL!!!**

_Explanation source: [original post](https://leetcode.com/problems/previous-permutation-with-one-swap/solutions/7633353/)_

```python
class Solution1053_PreviousPermutationWithOneSwap_Approach2:
    def prevPermOpt1(self, arr: List[int]) -> List[int]:
        n = len(arr)
        for i in range(n-2, -1, -1):
            if arr[i] > arr[i+1]:
                largest = -1
                for j in range(n-1, i, -1):
                    if arr[i] > arr[j] and (largest == -1 or arr[j] >= arr[largest]):
                        largest = j
                arr[i], arr[largest] = arr[largest], arr[i]
                return arr

        return arr
```
