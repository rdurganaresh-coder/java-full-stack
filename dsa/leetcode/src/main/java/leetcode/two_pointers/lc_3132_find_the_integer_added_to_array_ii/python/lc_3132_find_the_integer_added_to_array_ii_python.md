[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #3132 — Find the Integer Added to Array II (Python)

## 📖 Problem Statement

You are given two integer arrays `nums1` and `nums2`.

We say that `nums2` is reachable from `nums1` with an integer `x` if there exist two elements in `nums1` that, when removed, and `x` is added to all the remaining elements of `nums1` (or subtracted in the case of a negative `x`), the resulting array becomes equal to `nums2`. Two arrays are considered **equal** when they contain the same integers with the same frequencies.

Return the **minimum** possible integer `x` that makes `nums2` reachable from `nums1`.

It is guaranteed that `nums2` is reachable from `nums1` with at least one `x`.

**Example 1:**

**Input:** nums1 = [4,20,16,12,8], nums2 = [14,18,10]

**Output:** -2

**Explanation:**

After removing elements at indices `[0,4]` and adding -2, `nums1` becomes `[18,14,10]`.

**Example 2:**

**Input:** nums1 = [3,5,5,3], nums2 = [7,7]

**Output:** 2

**Explanation:**

After removing elements at indices `[0,3]` and adding 2, `nums1` becomes `[7,7]`.

**Constraints:**

  * `3 <= nums1.length <= 200`
  * `nums2.length == nums1.length - 2`
  * `0 <= nums1[i], nums2[i] <= 1000`
  * It is guaranteed that `nums2` is reachable from `nums1` with at least one `x`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3132_FindTheIntegerAddedToArrayIi_test.py`](../../../../../../test/python/two_pointers/lc_3132_find_the_integer_added_to_array_ii/Solution3132_FindTheIntegerAddedToArrayIi_test.py)

### 🐍 Python 1: Python3 | 3 Smallest Candidates + Counter Containment | O(n) — [`Solution3132_FindTheIntegerAddedToArrayIi.py`](./Solution3132_FindTheIntegerAddedToArrayIi.py)

#### 📝 Explanation

**Intuition**

After adding `x` to every element of `nums1` and removing two of them, order is preserved — so `min(nums2)` must be the image of some element of `nums1`, and that element can only be beaten by the two we removed. It is therefore among the **three smallest** values of `nums1`.

That gives at most three candidate shifts. Two of them may be bogus (they correspond to a removed element), but at least one is real, so we just test all three and keep the answer the problem asks for.

**Approach**

- Take the three smallest values of `nums1` via `heapq.nsmallest(3, nums1)`. Each candidate `v` proposes the shift `diff = min(nums2) - v`.
- Larger `v` gives smaller `diff`, so scan the candidates in **descending** order and return on the first success — no need to collect and minimize afterwards.
- A shift is valid iff `nums2` is a sub-multiset of the shifted `nums1`. Values repeat, so compare with `Counter`; `c2 <= c1` does exactly this containment check, and there is no need to subtract or take absolute values.
- Since `len(nums1) - len(nums2) == 2` is guaranteed, containment alone is sufficient — the leftover is automatically the two removed elements.

**Complexity**

`n = len(nums1)`

- Time: `O(n)` — at most three passes building a `Counter`, each linear
- Space: `O(n)` for the counters

_Explanation source: [original post](https://leetcode.com/problems/find-the-integer-added-to-array-ii/solutions/8517566/)_

```python
class Solution3132_FindTheIntegerAddedToArrayIi:
    def minimumAddedInteger(self, nums1: List[int], nums2: List[int]) -> int:
        c2, m = Counter(nums2), min(nums2)
        for v in sorted(heapq.nsmallest(3, nums1), reverse=True):
            diff = m - v
            if c2 <= Counter(x + diff for x in nums1):
                return diff
```
