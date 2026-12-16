[← Back to Binary Search](../../README.md)

# 🧩 #2226 — Maximum Candies Allocated to K Children (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `candies`. Each element in the array denotes a pile of candies of size `candies[i]`. You can divide each pile into any number of **sub piles** , but you **cannot** merge two piles together.

You are also given an integer `k`. You should allocate piles of candies to `k` children such that each child gets the **same** number of candies. Each child can be allocated candies from **only one** pile of candies and some piles of candies may go unused.

Return _the**maximum number of candies** each child can get._

**Example 1:**
    
    
    **Input:** candies = [5,8,6], k = 3
    **Output:** 5
    **Explanation:** We can divide candies[1] into 2 piles of size 5 and 3, and candies[2] into 2 piles of size 5 and 1. We now have five piles of candies of sizes 5, 5, 3, 5, and 1. We can allocate the 3 piles of size 5 to 3 children. It can be proven that each child cannot receive more than 5 candies.
    

**Example 2:**
    
    
    **Input:** candies = [2,5], k = 11
    **Output:** 0
    **Explanation:** There are 11 children but only 7 candies in total, so it is impossible to ensure each child receives at least one candy. Thus, each child gets no candy and the answer is 0.
    

**Constraints:**

  * `1 <= candies.length <= 10^5`
  * `1 <= candies[i] <= 10^7`
  * `1 <= k <= 10^12`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2226_MaximumCandiesAllocatedToKChildren_Approach1_test.py`](../../../../../../test/python/binary_search/lc_2226_maximum_candies_allocated_to_k_children/Solution2226_MaximumCandiesAllocatedToKChildren_Approach1_test.py) · [`Solution2226_MaximumCandiesAllocatedToKChildren_Approach2_test.py`](../../../../../../test/python/binary_search/lc_2226_maximum_candies_allocated_to_k_children/Solution2226_MaximumCandiesAllocatedToKChildren_Approach2_test.py) · [`Solution2226_MaximumCandiesAllocatedToKChildren_Approach3_test.py`](../../../../../../test/python/binary_search/lc_2226_maximum_candies_allocated_to_k_children/Solution2226_MaximumCandiesAllocatedToKChildren_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2226_MaximumCandiesAllocatedToKChildren_Approach1.py`](./Solution2226_MaximumCandiesAllocatedToKChildren_Approach1.py)

```python
class Solution2226_MaximumCandiesAllocatedToKChildren_Approach1:
    def maximumCandies(self, candies, k):
        # Find the maximum number of candies in any pile
        max_candies_in_pile = 0
        for candy in candies:
            max_candies_in_pile = max(max_candies_in_pile, candy)

        # Set the initial search range for binary search
        left = 0
        right = max_candies_in_pile

        # Binary search to find the maximum number of candies each child can get
        while left < right:
            # Calculate the middle value of the current range
            middle = (left + right + 1) // 2

            # Check if it's possible to allocate candies so that each child gets 'middle' candies
            if self._can_allocate_candies(candies, k, middle):
                # If possible, move to the upper half to search for a larger number
                left = middle
            else:
                # Otherwise, move to the lower half
                right = middle - 1

        return left

    def _can_allocate_candies(self, candies, k, num_of_candies):
        # Initialize the total number of children that can be served
        max_num_of_children = 0

        # Iterate over all piles to calculate how many children each pile can serve
        for pile in candies:
            max_num_of_children += pile // num_of_candies

        return max_num_of_children >= k
```

### 🐍 Python 2: ✔️ Binary Search | Python | C++ | Java | JS | Go | C# | Swift — [`Solution2226_MaximumCandiesAllocatedToKChildren_Approach2.py`](./Solution2226_MaximumCandiesAllocatedToKChildren_Approach2.py)

#### 📝 Explanation

**Intuition**

This problem asks us to find the **maximum number of candies** we can give to each of k children. Since we can divide piles but can't merge them, and we're looking for a maximum value, this is a perfect candidate for **binary search**.

**Approach**

**Binary Search Setup**

  - `left = 1`: Minimum possible candies per child (if possible)
  - `right = max(candies)`: Maximum possible candies per child (limited by the largest pile)
  - `result = 0`: Variable to store our current best answer
**Binary Search Process**

  - For each middle value `mid`, calculate how many children can receive `mid` candies
  - This is done by summing up `pile / mid` for each pile
  - If we can satisfy at least `k` children, update our `result` to `mid` and search for larger values
  - Otherwise, search for smaller values

**Complexity**

- Time complexity: `O(n * log(m))`
    - `n` is the length of the candies array
    - `m` is the maximum value in the candies array

- Space complexity: `O(1)`

_Explanation source: [original post](https://leetcode.com/problems/maximum-candies-allocated-to-k-children/solutions/6534126/)_

```python
class Solution2226_MaximumCandiesAllocatedToKChildren_Approach2:
    def maximumCandies(self, candies: List[int], k: int) -> int:        
        left, right = 1, max(candies)
        result = 0

        while left <= right:
            mid = (left + right) // 2

            children_count = sum(pile // mid for pile in candies)

            if children_count >= k:
                result = mid
                left = mid + 1
            else:
                right = mid - 1

        return result
```

### 🐍 Python 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution2226_MaximumCandiesAllocatedToKChildren_Approach3.py`](./Solution2226_MaximumCandiesAllocatedToKChildren_Approach3.py)

#### 📝 Explanation

---

**Intuition**

The problem requires us to distribute candies among `k` children such that each child gets the same number of candies, and we want to maximize this number.

To solve this efficiently, we can use **binary search** on the number of candies each child receives. The minimum possible candies per child is `1`, and the maximum is determined by the **largest pile**.

---

**Approach**

1. **Binary Search Setup**:
   - The **search range** is `[1, max(candies)]`.
   - If the total number of candies is **less than `k`**, we immediately return `0`, as it's impossible to distribute at least one candy per child.

2. **Binary Search Execution**:
   - We pick a middle value `mid` and check whether it's possible to distribute **at least `k`** candies per child (`canDistribute` function).
   - If possible, move the **left boundary (`left = mid + 1`)** to search for a higher possible value.
   - Otherwise, move the **right boundary (`right = mid - 1`)**.

3. **Checking Distribution** (`canDistribute` function):
   - We iterate over all candy piles and count how many children can be served if each child gets `mid` candies.
   - If we can serve `k` children or more, return `true`, otherwise return `false`.

---

**Complexity**

- **Time Complexity**:
  - The **binary search** runs in **O(log M)**, where `M` is the max pile size.
  - Checking distribution takes **O(N)**, where `N` is the number of candy piles.
  - **Total Complexity**: **O(N log M)**.

- **Space Complexity**: **O(1)** (No extra space used apart from variables).

---

---

------

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/maximum-candies-allocated-to-k-children/solutions/6534472/)_

```python
from typing import List

class Solution2226_MaximumCandiesAllocatedToKChildren_Approach3:
    def maximumCandies(self, candies: List[int], k: int) -> int:
        if sum(candies) < k: return 0  # Not enough candies

        left, right = 1, max(candies)
        result = 0

        while left <= right:
            mid = (left + right) // 2
            if self.canDistribute(candies, k, mid):
                result = mid
                left = mid + 1  # Try larger `mid`
            else:
                right = mid - 1  # Try smaller `mid`

        return result

    def canDistribute(self, candies: List[int], k: int, val: int) -> bool:
        return sum(c // val for c in candies) >= k
```
