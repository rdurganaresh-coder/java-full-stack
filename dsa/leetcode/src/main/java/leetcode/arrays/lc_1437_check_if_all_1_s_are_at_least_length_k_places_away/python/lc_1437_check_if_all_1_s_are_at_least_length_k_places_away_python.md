[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1437 — Check If All 1's Are at Least Length K Places Away (Python)

## 📖 Problem Statement

Given an binary array `nums` and an integer `k`, return `true` _if all_`1` _'s are at least_`k` _places away from each other, otherwise return_`false`.

**Example 1:**

![](../java/images/lc_1437_check_if_all_1_s_are_at_least_length_k_places_away_img1.png)
    
    
    **Input:** nums = [1,0,0,0,1,0,0,1], k = 2
    **Output:** true
    **Explanation:** Each of the 1s are at least 2 places away from each other.
    

**Example 2:**

![](../java/images/lc_1437_check_if_all_1_s_are_at_least_length_k_places_away_img2.png)
    
    
    **Input:** nums = [1,0,0,1,0,1], k = 2
    **Output:** false
    **Explanation:** The second 1 and third 1 are only one apart from each other.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= k <= nums.length`
  * `nums[i]` is `0` or `1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach1_test.py`](../../../../../../test/python/arrays/lc_1437_check_if_all_1_s_are_at_least_length_k_places_away/Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach1_test.py) · [`Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach2_test.py`](../../../../../../test/python/arrays/lc_1437_check_if_all_1_s_are_at_least_length_k_places_away/Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach2_test.py) · [`Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach3_test.py`](../../../../../../test/python/arrays/lc_1437_check_if_all_1_s_are_at_least_length_k_places_away/Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach3_test.py)

### 🐍 Python 1: ⚡️Solution of the Day || 🎯99.99% Beats || ✅ Step by Step Explanation — [`Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach1.py`](./Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach1.py)

#### 📝 Explanation

**Intuition**

- Two `1`s must be separated by at least `k` zeros.
- That means:

So the intuition is:

- Keep track of the last position where a `1` was found.

- Every time a new `1` appears, check if the gap satisfies the requirement.

- If the gap is too small, the condition fails.

This is simply a **single pass** comparison of distances between consecutive `1`s.

**Approach**

The function checks whether all `1`s in the binary array nums are at least `k` places apart.

To do this, it:

1. Scans the array from left to right.

1. Records the index of the previous `1` found.

1. For each new `1` encountered, it computes the distance `(i − previous_index − 1)`.

1. If the distance is less than `k`, it returns `false`.

1. Otherwise, it updates `previous_index` and continues scanning.

**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(1)

**✅ Summary**

| Aspect               | Explanation                                                    |
| -------------------- | -------------------------------------------------------------- |
| **Problem**          | Check if all `1`s in the array are at least `k` apart          |
| **Approach**         | Track previous index of `1`, verify distance for every new `1` |
| **Intuition**        | Consecutive `1`s must have at least `k` zeros between them     |
| **Time Complexity**  | O(n)                                                           |
| **Space Complexity** | O(1)

_Explanation source: [original post](https://leetcode.com/problems/check-if-all-1s-are-at-least-length-k-places-away/solutions/7353642/)_

```python
class Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach1(object):
    def kLengthApart(self, nums, k):

        distance = 0
        found = False

        for num in nums:
            if num == 1:

                if distance <= k and found:
                    return False 

                found = True

                distance = 0

            distance += 1

        return True
```

### 🐍 Python 2: Check i-last-1<k if s[i]==1||beats 100% — [`Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach2.py`](./Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
A fairely easy question, just check `i-last-1<k if s[i]==1` where `last` is the last position for `s[last]==1`.

It's to note if `distance=|i-j|`, there are `distance-1` positions between i  & j.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `n=|nums|` & initialize `last` with a negative number with large absolute value, say 1e9, such that `i-last-1>=k` for the 1st i with `s[i]==1`
2. Use a loop to check:

3. If the loop is through, no 2 1's have distance+1<k return true
4. Add a Python code
5. Add a Java code
6. Add a Rust code
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code|C++ 0ms|Java 1ms|Rust 0ms**

_Explanation source: [original post](https://leetcode.com/problems/check-if-all-1s-are-at-least-length-k-places-away/solutions/7353666/)_

```python
class Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach2:
    def kLengthApart(self, nums: List[int], k: int) -> bool:
        n, last=len(nums), -(1<<30)
        for i, x in enumerate(nums):
            if x==1:
                if i-last-1<k: return False
                last=i
        return True
```

### 🐍 Python 3: 🔥BEATS 💯%🎯 | Space: O(1) |✨SUPER EASY BEGINNERS👏| JAVA | JS | C | C++ | PYTHON | DART — [`Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach3.py`](./Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach3.py)

#### 📝 Explanation

----
---

---
---

**Intuition**

We need to verify if all `1`s in the binary array are at least `k` distance apart.
That means: for every pair of consecutive `1`s, there should be at least `k` zeros between them.

We can simply keep track of the last seen position of a `1` and check if the gap between consecutive ones violates the rule.

---

**Approach**

1. Initialize a variable `lastOccured = -1` to store the index of the last `1`.
2. Traverse the array:

   * When we encounter a `1`:

     * If it’s the first one, update `lastOccured = i`.
     * Otherwise, compute the gap as `i - lastOccured - 1`.
     * If `gap < k`, return `false` immediately.
     * Update `lastOccured = i`.
3. If the loop completes without violations, return `true`.

This ensures a **single-pass O(n)** scan with constant extra space.

---

**Complexity**

* **Time Complexity:** ( O(n) ) — single traversal through the array.
* **Space Complexity:** ( O(1) ) — only one variable used.

---

_Explanation source: [original post](https://leetcode.com/problems/check-if-all-1s-are-at-least-length-k-places-away/solutions/7354200/)_

```python
class Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach3:
    def kLengthApart(self, nums, k):
        last_occurred = -1
        for i, num in enumerate(nums):
            if num == 1:
                if last_occurred != -1 and i - last_occurred - 1 < k:
                    return False
                last_occurred = i
        return True
```
