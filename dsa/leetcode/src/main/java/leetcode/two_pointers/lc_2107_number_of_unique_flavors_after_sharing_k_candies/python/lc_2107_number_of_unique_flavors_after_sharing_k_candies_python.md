[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2107 — Number of Unique Flavors After Sharing K Candies (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/number-of-unique-flavors-after-sharing-k-candies/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution2107_NumberOfUniqueFlavorsAfterSharingKCandies_test.py`](../../../../../../test/python/two_pointers/lc_2107_number_of_unique_flavors_after_sharing_k_candies/Solution2107_NumberOfUniqueFlavorsAfterSharingKCandies_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2107_NumberOfUniqueFlavorsAfterSharingKCandies.py`](./Solution2107_NumberOfUniqueFlavorsAfterSharingKCandies.py)

```python
class Solution2107_NumberOfUniqueFlavorsAfterSharingKCandies:
    def shareCandies(self, candies, k):
        # Store the total number of unique flavors in the array.
        flav_freq = defaultdict(int)
        for c in candies:
            flav_freq[c] += 1

        # Get the total number of unique flavors in the array.
        unique_flav = len(flav_freq)

        # Get the flavors used completely in the window.
        used_in_window = 0
        for i in range(k):
            flav_freq[candies[i]] -= 1
            if flav_freq[candies[i]] == 0:
                used_in_window += 1

        # Get the flavors in the remaining array currently.
        max_flav = unique_flav - used_in_window

        # Slide the window to the right.
        for i in range(k, len(candies)):
            # Remove the candy on the left end from the window.
            flav_freq[candies[i - k]] += 1
            if flav_freq[candies[i - k]] == 1:
                used_in_window -= 1

            # Add the candy on the right end at index i.
            flav_freq[candies[i]] -= 1
            if flav_freq[candies[i]] == 0:
                used_in_window += 1

            max_flav = max(max_flav, unique_flav - used_in_window)

        return max_flav
```
