[← Back to Dynamic Programming](../../README.md)

# 🧩 #2597 — The Number of Beautiful Subsets (Python)

## 📖 Problem Statement

You are given an array `nums` of positive integers and a **positive** integer `k`.

A subset of `nums` is **beautiful** if it does not contain two integers with an absolute difference equal to `k`.

Return _the number of**non-empty beautiful** subsets of the array_ `nums`.

A **subset** of `nums` is an array that can be obtained by deleting some (possibly none) elements from `nums`. Two subsets are different if and only if the chosen indices to delete are different.

**Example 1:**
    
    
    **Input:** nums = [2,4,6], k = 2
    **Output:** 4
    **Explanation:** The beautiful subsets of the array nums are: [2], [4], [6], [2, 6].
    It can be proved that there are only 4 beautiful subsets in the array [2,4,6].
    

**Example 2:**
    
    
    **Input:** nums = [1], k = 1
    **Output:** 1
    **Explanation:** The beautiful subset of the array nums is [1].
    It can be proved that there is only 1 beautiful subset in the array [1].
    

**Constraints:**

  * `1 <= nums.length <= 18`
  * `1 <= nums[i], k <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2597_TheNumberOfBeautifulSubsets_Approach1_test.py`](../../../../../../test/python/dp/lc_2597_the_number_of_beautiful_subsets/Solution2597_TheNumberOfBeautifulSubsets_Approach1_test.py) · [`Solution2597_TheNumberOfBeautifulSubsets_Approach2_test.py`](../../../../../../test/python/dp/lc_2597_the_number_of_beautiful_subsets/Solution2597_TheNumberOfBeautifulSubsets_Approach2_test.py) · [`Solution2597_TheNumberOfBeautifulSubsets_Approach3_test.py`](../../../../../../test/python/dp/lc_2597_the_number_of_beautiful_subsets/Solution2597_TheNumberOfBeautifulSubsets_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2597_TheNumberOfBeautifulSubsets_Approach1.py`](./Solution2597_TheNumberOfBeautifulSubsets_Approach1.py)

```python
class Solution2597_TheNumberOfBeautifulSubsets_Approach1:
    def beautifulSubsets(self, nums, k):
        return self._count_beautiful_subsets(nums, k, 0, 0)

    def _count_beautiful_subsets(self, nums, difference, index, mask):
        # Base case: Return 1 if mask is greater than 0 (non-empty subset)
        if index == len(nums):
            return 1 if mask > 0 else 0

        # Flag to check if the current subset is beautiful
        is_beautiful = True

        # Check if the current number forms a beautiful pair with any
        # previous number in the subset
        for j in range(index):
            if ((1 << j) & mask) == 0 or abs(
                nums[j] - nums[index]
            ) != difference:
                continue
            else:
                is_beautiful = False
                break

        # Recursively calculate beautiful subsets including and excluding
        # the current number
        skip = self._count_beautiful_subsets(nums, difference, index + 1, mask)
        take = (
            self._count_beautiful_subsets(
                nums, difference, index + 1, mask + (1 << index)
            )
            if is_beautiful
            else 0
        )

        return skip + take
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2597_TheNumberOfBeautifulSubsets_Approach2.py`](./Solution2597_TheNumberOfBeautifulSubsets_Approach2.py)

```python
class Solution2597_TheNumberOfBeautifulSubsets_Approach2:
    def beautifulSubsets(self, nums, k):
        # Frequency map to track elements
        freq_map = defaultdict(int)
        # Sort nums array
        nums.sort()
        return self._count_beautiful_subsets(nums, k, freq_map, 0) - 1

    def _count_beautiful_subsets(self, nums, difference, freq_map, i):
        # Base case: Return 1 for a subset of size 1
        if i == len(nums):
            return 1

        # Count subsets where nums[i] is not taken
        total_count = self._count_beautiful_subsets(
            nums, difference, freq_map, i + 1
        )

        # If nums[i] can be taken without violating the condition
        if nums[i] - difference not in freq_map:
            freq_map[nums[i]] += 1  # Mark nums[i] as taken

            # Recursively count subsets where nums[i] is taken
            total_count += self._count_beautiful_subsets(
                nums, difference, freq_map, i + 1
            )
            freq_map[nums[i]] -= 1  # Backtrack: mark nums[i] as not taken

            # Remove nums[i] from freq_map if its count becomes 0
            if freq_map[nums[i]] == 0:
                del freq_map[nums[i]]

        return total_count
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2597_TheNumberOfBeautifulSubsets_Approach3.py`](./Solution2597_TheNumberOfBeautifulSubsets_Approach3.py)

```python
class Solution2597_TheNumberOfBeautifulSubsets_Approach3:
    def beautifulSubsets(self, nums: List[int], k: int) -> int:
        total_count = 1
        freq_map = defaultdict(lambda: defaultdict(int))

        # Calculate frequencies based on remainder
        for x in nums:
            freq_map[x % k][x] += 1

        # Calculate subsets for each remainder group
        for fr in freq_map.values():
            subsets = sorted(fr.items())
            total_count *= self._count_beautiful_subsets(
                subsets, len(subsets), k, 0
            )

        return total_count - 1  # Subtract 1 for the empty subset

    def _count_beautiful_subsets(self, subsets, num_subsets, difference, i):
        # Base case: Return 1 for a subset of size 1
        if i == num_subsets:
            return 1

        # Calculate subsets where the current subset is not taken
        skip = self._count_beautiful_subsets(
            subsets, num_subsets, difference, i + 1
        )

        # Calculate subsets where the current subset is taken
        take = (1 << subsets[i][1]) - 1

        # If next number has a 'difference', calculate subsets; otherwise, move to next
        if (
            i + 1 < num_subsets
            and subsets[i + 1][0] - subsets[i][0] == difference
        ):
            take *= self._count_beautiful_subsets(
                subsets, num_subsets, difference, i + 2
            )
        else:
            take *= self._count_beautiful_subsets(
                subsets, num_subsets, difference, i + 1
            )

        return skip + take  # Return total count of subsets
```
