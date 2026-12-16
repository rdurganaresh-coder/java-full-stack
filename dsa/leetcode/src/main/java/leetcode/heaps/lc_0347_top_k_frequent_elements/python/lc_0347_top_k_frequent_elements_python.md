[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #347 — Top K Frequent Elements (Python)

## 📖 Problem Statement

Given an integer array `nums` and an integer `k`, return _the_ `k` _most frequent elements_. You may return the answer in **any order**.

**Example 1:**

**Input:** nums = [1,1,1,2,2,3], k = 2

**Output:** [1,2]

**Example 2:**

**Input:** nums = [1], k = 1

**Output:** [1]

**Example 3:**

**Input:** nums = [1,2,1,2,1,2,3,1,3,2], k = 2

**Output:** [1,2]

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-10^4 <= nums[i] <= 10^4`
  * `k` is in the range `[1, the number of unique elements in the array]`.
  * It is **guaranteed** that the answer is **unique**.



**Follow up:** Your algorithm's time complexity must be better than `O(n log n)`, where n is the array's size.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0347_TopKFrequentElements_Approach1_test.py`](../../../../../../test/python/heaps/lc_0347_top_k_frequent_elements/Solution0347_TopKFrequentElements_Approach1_test.py) · [`Solution0347_TopKFrequentElements_Approach2_test.py`](../../../../../../test/python/heaps/lc_0347_top_k_frequent_elements/Solution0347_TopKFrequentElements_Approach2_test.py) · [`Solution0347_TopKFrequentElements_Approach3_test.py`](../../../../../../test/python/heaps/lc_0347_top_k_frequent_elements/Solution0347_TopKFrequentElements_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0347_TopKFrequentElements_Approach1.py`](./Solution0347_TopKFrequentElements_Approach1.py)

```python
from collections import Counter
class Solution0347_TopKFrequentElements_Approach1:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]: 
        # O(1) time 
        if k == len(nums):
            return nums

        # 1. Build hash map: character and how often it appears
        # O(N) time
        count = Counter(nums)   
        # 2-3. Build heap of top k frequent elements and
        # convert it into an output array
        # O(N log k) time
        return heapq.nlargest(k, count.keys(), key=count.get)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0347_TopKFrequentElements_Approach2.py`](./Solution0347_TopKFrequentElements_Approach2.py)

```python
from collections import Counter
class Solution0347_TopKFrequentElements_Approach2:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        count = Counter(nums)
        unique = list(count.keys())

        def partition(left, right, pivot_index) -> int:
            pivot_frequency = count[unique[pivot_index]]
            # 1. Move the pivot to end
            unique[pivot_index], unique[right] = unique[right], unique[pivot_index]  

            # 2. Move all less frequent elements to the left
            store_index = left
            for i in range(left, right):
                if count[unique[i]] < pivot_frequency:
                    unique[store_index], unique[i] = unique[i], unique[store_index]
                    store_index += 1

            # 3. Move the pivot to its final place
            unique[right], unique[store_index] = unique[store_index], unique[right]  

            return store_index

        def quickselect(left, right, k_smallest) -> None:
            """
            Sort a list within left..right till kth less frequent element
            takes its place. 
            """
            # base case: the list contains only one element
            if left == right: 
                return

            # Select a random pivot_index
            pivot_index = random.randint(left, right)     

            # Find the pivot position in a sorted list   
            pivot_index = partition(left, right, pivot_index)

            # If the pivot is in its final sorted position
            if k_smallest == pivot_index:
                 return 
            # go left
            elif k_smallest < pivot_index:
                quickselect(left, pivot_index - 1, k_smallest)
            # go right
            else:
                quickselect(pivot_index + 1, right, k_smallest)

        n = len(unique) 
        # kth top frequent element is (n - k)th less frequent.
        # Do a partial sort: from less frequent to the most frequent, till
        # (n - k)th less frequent element takes its place (n - k) in a sorted array. 
        # All elements on the left are less frequent.
        # All the elements on the right are more frequent.  
        quickselect(0, n - 1, n - k)
        # Return top k frequent elements
        return unique[n - k:]
```

### 🐍 Python 3: Best Solution for Arrays 🚀 in C++, Python and Java || 100% working — [`Solution0347_TopKFrequentElements_Approach3.py`](./Solution0347_TopKFrequentElements_Approach3.py)

#### 📝 Explanation

**📚 Intuition**

We need to find the **top K most frequent elements** in an array. First, let's count how often each number appears and then extract the top K frequent numbers! 🔥

**🚀 Approach**

1. **Count Frequencies** using a hash map. 📊
2. **Bucket Sort** the numbers based on their frequencies. 🪣
3. **Collect** the top K frequent elements. 🎯

**⏱️ Complexity**

- **Time Complexity:** $$O(N)$$
- **Space Complexity:** $$O(N)$$

**💻 Code**

**Connect with me on LinkedIn for more insights! 🌟 Link in bio**

_Explanation source: [original post](https://leetcode.com/problems/top-k-frequent-elements/solutions/6265088/)_

```python
class Solution0347_TopKFrequentElements_Approach3:
    def topKFrequent(self, nums, k):
        from collections import Counter
        count = Counter(nums)
        bucket = [[] for _ in range(len(nums) + 1)]
        for num, freq in count.items():
            bucket[freq].append(num)
        res = []
        for i in range(len(nums), 0, -1):
            for num in bucket[i]:
                res.append(num)
                if len(res) == k:
                    return res
```
