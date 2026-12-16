[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1481 — Least Number of Unique Integers after K Removals (Python)

## 📖 Problem Statement

Given an array of integers `arr` and an integer `k`. Find the _least number of unique integers_ after removing **exactly** `k` elements**.**




**Example 1:**
    
    

    **Input:** arr = [5,5,4], k = 1

    **Output:** 1

    **Explanation** : Remove the single 4, only 5 is left.

    

**Example 2:**
    
    

    **Input:** arr = [4,3,1,1,3,3,2], k = 3

    **Output:** 2

    **Explanation** : Remove 4, 2 and either one of the two 1s or three 3s. 1 and 3 will be left.

**Constraints:**

  * `1 <= arr.length <= 10^5`
  * `1 <= arr[i] <= 10^9`
  * `0 <= k <= arr.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach1_test.py`](../../../../../../test/python/arrays/lc_1481_least_number_of_unique_integers_after_k_removals/Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach1_test.py) · [`Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach2_test.py`](../../../../../../test/python/arrays/lc_1481_least_number_of_unique_integers_after_k_removals/Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach2_test.py) · [`Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach3_test.py`](../../../../../../test/python/arrays/lc_1481_least_number_of_unique_integers_after_k_removals/Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach1.py`](./Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach1.py)

```python
class Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach1:
    def findLeastNumOfUniqueInts(self, arr: List[int], k: int) -> int:
        # Dictionary to track the frequencies of elements
        freq_map = Counter(arr)

        # List to track all the frequencies
        frequencies = list(freq_map.values())

        # Sorting the frequencies
        frequencies.sort()

        # Tracking the number of elements removed
        elements_removed = 0

        for i in range(len(frequencies)):
            # Removing frequencies[i] elements, which equates to
            # removing one unique element
            elements_removed += frequencies[i]

            # If the number of elements removed exceeds k, return
            # the remaining number of unique elements
            if elements_removed > k:
                return len(frequencies) - i

        # We have removed all elements, so no unique integers remain
        # Return 0 in this case
        return 0
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach2.py`](./Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach2.py)

```python
class Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach2:
    def findLeastNumOfUniqueInts(self, arr: List[int], k: int) -> int:
        # Dictionary to track the frequencies of elements
        freq_map = Counter(arr)

        # Min heap to track all the frequencies
        frequencies = list(freq_map.values())
        heapq.heapify(frequencies)

        # Tracking the number of elements removed
        elements_removed = 0

        # Traversing all frequencies
        while frequencies:
            # Removing the least frequent element
            elements_removed += heapq.heappop(frequencies)

            # If the number of elements removed exceeds k, return
            # the remaining number of unique elements
            if elements_removed > k:
                # Add 1 for the remaining element
                return len(frequencies) + 1

        # We have removed all elements, so no unique integers remain
        # Return 0 in this case
        return 0
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach3.py`](./Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach3.py)

```python
class Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach3:
    def findLeastNumOfUniqueInts(self, arr: List[int], k: int) -> int:
        # Dictionary to track the frequencies of elements
        map = {}
        for i in arr:
            map[i] = map.get(i, 0) + 1

        n = len(arr)

        # List to track the frequencies of frequencies
        # The maximum possible frequency of any element
        # will be n, so we'll initialize this list with size n + 1
        count_of_frequencies = [0] * (n + 1)

        # Populating count_of_frequencies list
        for count in map.values():
            count_of_frequencies[count] += 1

        # Variable to track the remaining number of unique elements
        remaining_unique_elements = len(map)

        # Traversing over all possible frequencies
        for i in range(1, n + 1):
            # For each possible frequency i, we'd like to remove as
            # many elements with that frequency as possible.
            # k // i represents the number of maximum possible elements
            # we could remove with k elements left to remove.
            # count_of_frequencies[i] represents the actual number of elements
            # with frequency i.
            num_elements_to_remove = min(k // i, count_of_frequencies[i])

            # Removing the maximum possible elements
            k -= (i * num_elements_to_remove)

            # num_elements_to_remove is the count of unique elements removed
            remaining_unique_elements -= num_elements_to_remove

            # If the number of elements that can be removed is less
            # than the current frequency, we won't be able to remove
            # any more elements with a higher frequency so we can return
            # the remaining number of unique elements
            if k < i:
                return remaining_unique_elements

        # We have traversed all possible frequencies i.e.,
        # removed all elements. Returning 0 in this case.
        return 0
```
