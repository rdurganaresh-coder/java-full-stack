[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2772 — Apply Operations to Make All Array Elements Equal to Zero (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` and a positive integer `k`.

You can apply the following operation on the array **any** number of times:

  * Choose **any** subarray of size `k` from the array and **decrease** all its elements by `1`.



Return `true` _if you can make all the array elements equal to_`0` _, or_`false` _otherwise_.

A **subarray** is a contiguous non-empty part of an array.

**Example 1:**
    
    
    **Input:** nums = [2,2,3,1,1,0], k = 3
    **Output:** true
    **Explanation:** We can do the following operations:
    - Choose the subarray [2,2,3]. The resulting array will be nums = [**_1_** ,**_1_** ,**_2_** ,1,1,0].
    - Choose the subarray [2,1,1]. The resulting array will be nums = [1,1,**_1_** ,**_0_** ,**_0_** ,0].
    - Choose the subarray [1,1,1]. The resulting array will be nums = [_**0**_ ,_**0**_ ,_**0**_ ,0,0,0].
    

**Example 2:**
    
    
    **Input:** nums = [1,3,1,1], k = 2
    **Output:** false
    **Explanation:** It is not possible to make all the array elements equal to 0.
    

**Constraints:**

  * `1 <= k <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2772_ApplyOperationsToMakeAllArrayElementsEqualToZero_test.py`](../../../../../../test/python/arrays/lc_2772_apply_operations_to_make_all_array_elements_equal_to_zero/Solution2772_ApplyOperationsToMakeAllArrayElementsEqualToZero_test.py)

### 🐍 Python 1: Zero the Array in O(n) Efficiently — [`Solution2772_ApplyOperationsToMakeAllArrayElementsEqualToZero.py`](./Solution2772_ApplyOperationsToMakeAllArrayElementsEqualToZero.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem requires us to determine if we can make all elements in the array `nums` equal to zero by repeatedly selecting a contiguous subarray of size `k` and decrementing all its elements by 1.

A **brute-force** approach where we decrement elements directly would be too slow (**O(n*k)**), so we need a more **efficient** way to track decrements.

**Approach**

<!-- Describe your approach to solving the problem. -->
We iterate through `nums` while maintaining:
- `prefix_sum`: The cumulative effect of past operations.
- `operation[i]`: A difference array that marks where decrement operations end.

For each `nums[i]`, we:
1. **Update `prefix_sum`** by adding `operation[i]` (cumulative decrements applied so far).
2. **Compute `current = nums[i] - prefix_sum`**, the number of decrements still required.
   - If `current < 0`, return False (we over-decremented an element).
   - If `current > 0`, we must apply `current` decrement operations over the next `k` elements.
   - If `i + k > n`, return False (not enough space to apply operation).
3. Mark end of operation  by updating `operation[i + k] -= current`.
4. **Update `prefix_sum`** to reflect the applied decrements.

If we complete the loop without contradiction, return **True**.

---

**Step-by-Step Example**

**Example 1**

**Input**

`nums = [2,2,3,1,1,0]`, `k = 3`

**Processing Steps**

We initialize:
`operation = [0,0,0,0,0,0,0]`
`prefix_sum = 0`

| `i` | `nums[i]` | `prefix_sum`+=`operation[i]` | `current = nums[i] - prefix_sum` | `operation` Changes | Result |
|------|----|---------|-------------|--------------------------------------------------|--------|
| 0  | `2`     | `0+0=0`         | `2-0=2`                            | `operation[3] -= 2` `[0,0,0,-2,0,0,0]` | `prefix_sum+=current=2`  Continue |
| 1  | `2`     | `2+0=2`         | `2-2=0`                            | `[0,0,0,-2,0,0,0]` | `prefix_sum+=current=2`  Continue |
| 2  | `3`     | `2+0=2`         | `3-2=1`                            | `operation[5] -= 1` `[0,0,0,-2,0,-1,0]` | `prefix_sum+=current=3`  Continue |
| 3  | `1`     | `3-2=1`         | `1-1=0`            | `[0,0,0,-2,0,-1,0]`                 | `prefix_sum+=current=1`  Continue |
| 4  | `1`     | `1+0=1`         | `1-1=0`            | `[0,0,0,-2,0,-1,0]`                 | `prefix_sum+=current=1`  Continue |
| 5  | `0`     | `1-1=0`         | `0-0=0`            | `[0,0,0,-2,0,-1,0]`                 | `prefix_sum+=current=0`  endloop; return True |

---

**Example 2**

**Input**

`nums = [1,3,1,1]`, `k = 2`

**Processing Steps**

We initialize:
`operation = [0, 0, 0, 0, 0]`
`prefix_sum = 0`

| `i`  | `nums[i]` | `prefix_sum += operation[i]` | `current = nums[i] - prefix_sum` | `operation` Changes               | Result                      |
|------|----------|----------------------------|--------------------------------|----------------------------------|-----------------------------|
| 0    | `1`      | `0 + 0 = 0`                | `1 - 0 = 1`                    | `operation[2] -= 1` → `[0, 0, -1, 0, 0]` | `prefix_sum += 1` and Continue |
| 1    | `3`      | `1 + 0 = 1`                | `3 - 1 = 2`                    | `operation[3] -= 2` → `[0, 0, -1, -2, 0]` | `prefix_sum += 2` and Continue |
| 2    | `1`      | `3 - 1 = 2`                | `1 - 2 = -1`                   | **(Negative! Return False)**    | **Exit Immediately** 🚨 |

**Complexity**

- **Time Complexity**: **O(n)**
  - We iterate through `nums` once, updating `operation` and `prefix_sum` in constant time.
- **Space Complexity**: **O(n)**
  - We use an auxiliary `operation` array.

**Alternative Approach (In-Place Modification)**

Instead of using an operation array, we modify nums directly.

**Key Takeaways**

1. Difference Array (operation) allows efficient range updates.
2. Prefix Sum helps track cumulative decrements.
3. Processing left-to-right ensures correctness.
4.  Handles edge cases like over-decrementing or exceeding array bounds.

_Explanation source: [original post](https://leetcode.com/problems/apply-operations-to-make-all-array-elements-equal-to-zero/solutions/6458037/)_

```python
class Solution2772_ApplyOperationsToMakeAllArrayElementsEqualToZero:
    def checkArray(self, nums: List[int], k: int) -> bool:
        n = len(nums)
        operation = [0] * (n + 1)  # Difference array
        prefix_sum = 0

        for i in range(n):
            prefix_sum += operation[i]  # Apply effect of previous operations
            current = nums[i] - prefix_sum  # Remaining decrements needed

            if current < 0:  
                return False  # Over-decremented, impossible case

            if current > 0:
                if i + k > n:  
                    return False  # Cannot apply operation beyond array bounds
                operation[i + k] -= current  # Mark end of effect
            prefix_sum += current  # Apply current decrements

        return True
```
