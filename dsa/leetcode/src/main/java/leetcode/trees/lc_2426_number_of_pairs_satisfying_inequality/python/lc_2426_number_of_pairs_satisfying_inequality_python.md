[← Back to Trees & Tries](../../README.md)

# 🧩 #2426 — Number of Pairs Satisfying Inequality (Python)

## 📖 Problem Statement

You are given two **0-indexed** integer arrays `nums1` and `nums2`, each of size `n`, and an integer `diff`. Find the number of **pairs** `(i, j)` such that:

  * `0 <= i < j <= n - 1` **and**
  * `nums1[i] - nums1[j] <= nums2[i] - nums2[j] + diff`.



Return _the**number of pairs** that satisfy the conditions._

**Example 1:**
    
    
    **Input:** nums1 = [3,2,5], nums2 = [2,2,1], diff = 1
    **Output:** 3
    **Explanation:**
    There are 3 pairs that satisfy the conditions:
    1. i = 0, j = 1: 3 - 2 <= 2 - 2 + 1. Since i < j and 1 <= 1, this pair satisfies the conditions.
    2. i = 0, j = 2: 3 - 5 <= 2 - 1 + 1. Since i < j and -2 <= 2, this pair satisfies the conditions.
    3. i = 1, j = 2: 2 - 5 <= 2 - 1 + 1. Since i < j and -3 <= 2, this pair satisfies the conditions.
    Therefore, we return 3.
    

**Example 2:**
    
    
    **Input:** nums1 = [3,-1], nums2 = [-2,2], diff = -1
    **Output:** 0
    **Explanation:**
    Since there does not exist any pair that satisfies the conditions, we return 0.
    

**Constraints:**

  * `n == nums1.length == nums2.length`
  * `2 <= n <= 10^5`
  * `-10^4 <= nums1[i], nums2[i] <= 10^4`
  * `-10^4 <= diff <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2426_NumberOfPairsSatisfyingInequality_test.py`](../../../../../../test/python/trees/lc_2426_number_of_pairs_satisfying_inequality/Solution2426_NumberOfPairsSatisfyingInequality_test.py)

### 🐍 Python 1: 🧠 How to Think About This Problem | O(N log N) Merge Sort | C++ & Python — [`Solution2426_NumberOfPairsSatisfyingInequality.py`](./Solution2426_NumberOfPairsSatisfyingInequality.py)

#### 📝 Explanation

**The Thinking Process**

Whenever I solve a problem, I first ignore the implementation and ask myself:

> **What is the expected complexity?**

The constraint is

An **O(N²)** solution would perform around `10^10` operations, which is far too slow.

So the expected solution is most likely around

- **O(N log N)** or
- **O(N)**

Whenever I see an **O(N log N)** requirement, I immediately think about common algorithms that achieve this complexity:

- Merge Sort
- Binary Search

Now let's inspect the condition.

We are given

$
nums1[i]-nums1[j]\le nums2[i]-nums2[j]+diff
$

Rearrange it:

$
(nums2[i]-nums1[i])+diff\ge(nums2[j]-nums1[j])
$

Now define a new array

The condition becomes

$
nums[i]+diff\ge nums[j]
$

Notice how the indices still satisfy

At this point, the problem starts looking **very familiar**.

It is similar to [Reverse Pairs](https://leetcode.com/problems/reverse-pairs/), where we also transform the condition into comparing elements from the left half with elements from the right half during Merge Sort.

The only difference is the extra `diff`, but that does not change the overall approach.

If you've solved [Reverse Pairs](https://leetcode.com/problems/reverse-pairs/), you'll recognize this pattern immediately.

---

**Approach**

We perform a standard Merge Sort.

Suppose the left half and right half are already sorted.

For every element in the **right half**, we want to count how many elements in the **left half** satisfy

Since the left half is sorted:

- if `arr[left] + diff < arr[right]`, this element cannot contribute, so move `left`.
- otherwise, every remaining element from `left` to `mid` also satisfies the condition.

Therefore we can directly add

to the answer.

After counting all valid pairs, we simply merge the two sorted halves like a normal Merge Sort.

Since every level of Merge Sort performs linear work and there are `log N` levels, the overall complexity becomes **O(N log N)**.

---

**Similar Problem**

If this pattern feels familiar, that's because it's almost identical to **Reverse Pairs**.

https://leetcode.com/problems/reverse-pairs/

Learning this pattern once will help you solve many divide-and-conquer counting problems.

---

**Complexity**

**Time:** `O(N log N)`

**Space:** `O(N)`

---

_Explanation source: [original post](https://leetcode.com/problems/number-of-pairs-satisfying-inequality/solutions/8395917/)_

```python
class Solution2426_NumberOfPairsSatisfyingInequality:
    def numberOfPairs(self, nums1: List[int], nums2: List[int], diff: int) -> int:
        arr = [b - a for a, b in zip(nums1, nums2)]
        ans = 0

        def merge_sort(l, r):
            nonlocal ans

            if l >= r:
                return

            mid = (l + r) // 2

            merge_sort(l, mid)
            merge_sort(mid + 1, r)

            left = l
            right = mid + 1

            # Count valid pairs
            while left <= mid and right <= r:
                if arr[left] + diff < arr[right]:
                    left += 1
                else:
                    ans += mid - left + 1
                    right += 1

            temp = []
            i, j = l, mid + 1

            while i <= mid and j <= r:
                if arr[i] <= arr[j]:
                    temp.append(arr[i])
                    i += 1
                else:
                    temp.append(arr[j])
                    j += 1

            while i <= mid:
                temp.append(arr[i])
                i += 1

            while j <= r:
                temp.append(arr[j])
                j += 1

            arr[l:r + 1] = temp

        merge_sort(0, len(arr) - 1)
        return ans
```
