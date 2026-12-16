[← Back to Design & Data Structures](../../README.md)

# 🧩 #384 — Shuffle an Array (Python)

## 📖 Problem Statement

Given an integer array `nums`, design an algorithm to randomly shuffle the array. All permutations of the array should be **equally likely** as a result of the shuffling.

Implement the `Solution` class:

  * `Solution(int[] nums)` Initializes the object with the integer array `nums`.
  * `int[] reset()` Resets the array to its original configuration and returns it.
  * `int[] shuffle()` Returns a random shuffling of the array.



**Example 1:**
    
    
    **Input**
    ["Solution", "shuffle", "reset", "shuffle"]
    [[[1, 2, 3]], [], [], []]
    **Output**
    [null, [3, 1, 2], [1, 2, 3], [1, 3, 2]]
    
    **Explanation**
    Solution solution = new Solution([1, 2, 3]);
    solution.shuffle();    // Shuffle the array [1,2,3] and return its result.
                           // Any permutation of [1,2,3] must be equally likely to be returned.
                           // Example: return [3, 1, 2]
    solution.reset();      // Resets the array back to its original configuration [1,2,3]. Return [1, 2, 3]
    solution.shuffle();    // Returns the random shuffling of array [1,2,3]. Example: return [1, 3, 2]
    
    

**Constraints:**

  * `1 <= nums.length <= 50`
  * `-10^6 <= nums[i] <= 10^6`
  * All the elements of `nums` are **unique**.
  * At most `10^4` calls **in total** will be made to `reset` and `shuffle`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0384_ShuffleAnArray_Approach1_test.py`](../../../../../../test/python/design/lc_0384_shuffle_an_array/Solution0384_ShuffleAnArray_Approach1_test.py) · [`Solution0384_ShuffleAnArray_Approach2_test.py`](../../../../../../test/python/design/lc_0384_shuffle_an_array/Solution0384_ShuffleAnArray_Approach2_test.py) · [`Solution0384_ShuffleAnArray_Approach3_test.py`](../../../../../../test/python/design/lc_0384_shuffle_an_array/Solution0384_ShuffleAnArray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0384_ShuffleAnArray_Approach1.py`](./Solution0384_ShuffleAnArray_Approach1.py)

```python
class Solution0384_ShuffleAnArray_Approach1:
    def __init__(self, nums):
        self.array = nums
        self.original = list(nums)

    def reset(self):
        self.array = self.original
        self.original = list(self.original)
        return self.array

    def shuffle(self):
        aux = list(self.array)

        for idx in range(len(self.array)):
            remove_idx = random.randrange(len(aux))
            self.array[idx] = aux.pop(remove_idx)

        return self.array
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0384_ShuffleAnArray_Approach2.py`](./Solution0384_ShuffleAnArray_Approach2.py)

```python
class Solution0384_ShuffleAnArray_Approach2:
    def __init__(self, nums):
        self.array = nums
        self.original = list(nums)

    def reset(self):
        self.array = self.original
        self.original = list(self.original)
        return self.array

    def shuffle(self):
        for i in range(len(self.array)):
            swap_idx = random.randrange(i, len(self.array))
            self.array[i], self.array[swap_idx] = self.array[swap_idx], self.array[i]
        return self.array
```

### 🐍 Python 3: STL shuffle vs Fisher-Yates Algorithm — [`Solution0384_ShuffleAnArray_Approach3.py`](./Solution0384_ShuffleAnArray_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
It's an OOP problem. Apply STL shuffle or Fisher-Yates algorithm.
**Approach**

<!-- Describe your approach to solving the problem. -->
[Please turn on the English subtitles if necessary]
1. Let `random_device rd;
mt19937_64 gen(rd());` be used as global variables
1. STL std::shuffle is good for shuffle.
2. The Fisher-Yates algorithm is as follows

Proceed for `nums=[1,2,3,4,5,6,7,8,9]`

Code Map in visual studio C++

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$ for each call
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(n)$
**Code| Fisher-Yates for shuffle of both C++ and Python**

**Use built-in function for shuffle**

_Explanation source: [original post](https://leetcode.com/problems/shuffle-an-array/solutions/6676446/)_

```python
class Solution0384_ShuffleAnArray_Approach3:

    def __init__(self, nums: List[int]):
        self.arr=nums[:] # deep copy
        self.n=len(nums)

    def reset(self) -> List[int]:
        return self.arr 

    def shuffle(self) -> List[int]:
        ans=self.arr[:] # deep copy
        for i in range(self.n-1):
            j=randint(i, self.n-1)
            ans[i], ans[j]=ans[j], ans[i]
        return ans



# Your Solution object will be instantiated and called as such:
# obj = Solution(nums)
# param_1 = obj.reset()
# param_2 = obj.shuffle()
```
