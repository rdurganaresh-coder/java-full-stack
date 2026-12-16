[← Back to Strings](../../README.md)

# 🧩 #3036 — Number of Subarrays That Match a Pattern II (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` of size `n`, and a **0-indexed** integer array `pattern` of size `m` consisting of integers `-1`, `0`, and `1`.

A subarray `nums[i..j]` of size `m + 1` is said to match the `pattern` if the following conditions hold for each element `pattern[k]`:

  * `nums[i + k + 1] > nums[i + k]` if `pattern[k] == 1`.
  * `nums[i + k + 1] == nums[i + k]` if `pattern[k] == 0`.
  * `nums[i + k + 1] < nums[i + k]` if `pattern[k] == -1`.



Return _the**count** of subarrays in_ `nums` _that match the_ `pattern`.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4,5,6], pattern = [1,1]
    **Output:** 4
    **Explanation:** The pattern [1,1] indicates that we are looking for strictly increasing subarrays of size 3. In the array nums, the subarrays [1,2,3], [2,3,4], [3,4,5], and [4,5,6] match this pattern.
    Hence, there are 4 subarrays in nums that match the pattern.
    

**Example 2:**
    
    
    **Input:** nums = [1,4,4,1,3,5,5,3], pattern = [1,0,-1]
    **Output:** 2
    **Explanation:** Here, the pattern [1,0,-1] indicates that we are looking for a sequence where the first number is smaller than the second, the second is equal to the third, and the third is greater than the fourth. In the array nums, the subarrays [1,4,4,1], and [3,5,5,3] match this pattern.
    Hence, there are 2 subarrays in nums that match the pattern.
    

**Constraints:**

  * `2 <= n == nums.length <= 10^6`
  * `1 <= nums[i] <= 10^9`
  * `1 <= m == pattern.length < n`
  * `-1 <= pattern[i] <= 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3036_NumberOfSubarraysThatMatchAPatternIi_test.py`](../../../../../../test/python/strings/lc_3036_number_of_subarrays_that_match_a_pattern_ii/Solution3036_NumberOfSubarraysThatMatchAPatternIi_test.py)

### 🐍 Python 1: [ C++ | Java | Kotlin | Python ] Simple rolling hash solution, O(n) time, detailed explanation — [`Solution3036_NumberOfSubarraysThatMatchAPatternIi.py`](./Solution3036_NumberOfSubarraysThatMatchAPatternIi.py)

#### 📝 Explanation

**Intuition**

The key insight is that we can use a rolling hash algorithm to efficiently check for matching subarrays. Instead of comparing each subarray element by element, we can convert the pattern and subarrays into a hash value and compare those hashes. This is particularly efficient for large arrays.

The solution transforms both the pattern and the sliding window of nums into a sequence of -1, 0, and 1 (shifted by +1 to be 0, 1, 2 for better hash computation) based on the comparison between adjacent elements.

**Approach**

1. **Hash Function**
   - We implement a custom hash function that computes a rolling hash using BASE = 3 (since we have 3 possible values: 0, 1, 2)
   - The hash is computed as: `h = (h * BASE + value) % MOD` for each value in the sequence
   - We use a large prime MOD to minimize hash collisions

2. **Pattern Processing**
   - Convert the pattern array into a sequence of numbers by adding 1 to each value
   - Compute the target hash value for this pattern

3. **Computing Base Power**
   - Calculate BASE^(n-1) % MOD which is needed for rolling hash updates
   - This value is used to remove the leftmost element's contribution when sliding the window

4. **Array Processing**
   - Convert the input array into a sequence of comparisons between adjacent elements
   - For each pair (a, b):
     * If b > a, store 2 (original 1 + 1)
     * If b == a, store 1 (original 0 + 1)
     * If b < a, store 0 (original -1 + 1)

5. **Rolling Hash Window**
   - Compute the initial hash for the first window
   - For each subsequent window:
     * Remove the leftmost element: `hash = hash - leftmost * BASE^(n-1)`
     * Shift left: `hash = hash * BASE`
     * Add new rightmost element: `hash = hash + new_element`
     * All operations are done modulo MOD
   - Increment answer when current hash matches target hash

**Complexity**

- Time Complexity: $$O(n)$$ where n is the length of nums
  * Converting nums to hills array: $$O(n)$$
  * Computing initial hash: $$O(m)$$ where `m` is pattern length
  * Rolling hash window: $$O(n)$$

- Space Complexity: $$O(n)$$
  * We store the `hills` array which has length `n-1`
  * Other variables use constant space

The rolling hash approach is much more efficient than naive pattern matching which would require $$O(n*m)$$ comparisons. By using hashing, we reduce the comparison to $$O(1)$$ for each window.

_Explanation source: [original post](https://leetcode.com/problems/number-of-subarrays-that-match-a-pattern-ii/solutions/6412200/)_

```python
class Solution3036_NumberOfSubarraysThatMatchAPatternIi:
    BASE = 3
    MOD = 1_000_000_000_000_000 - 11

    def hash(self, arr: list[int], start: int, end: int) -> int:
        h = 0
        for i in range(start, end):
            h = (h * self.BASE % self.MOD + arr[i]) % self.MOD
        return h

    def countMatchingSubarrays(self, nums: list[int], pattern: list[int]) -> int:
        n = len(pattern)        
        pattern_list = [x + 1 for x in pattern]
        target_hash = self.hash(pattern_list, 0, len(pattern_list))        
        base_pow = pow(self.BASE, n - 1, self.MOD)

        hills = [(b > a) - (b < a) + 1 for a, b in zip(nums, nums[1:])]        
        current_hash = self.hash(hills, 0, n)

        ans = int(target_hash == current_hash)        
        for i in range(n, len(hills)):
            current_hash = ((current_hash + self.MOD - hills[i - n] * base_pow % self.MOD) % self.MOD * self.BASE % self.MOD + hills[i]) % self.MOD
            ans += int(target_hash == current_hash)

        return ans
```
