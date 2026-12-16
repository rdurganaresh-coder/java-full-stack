[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #2593 — Find Score of an Array After Marking All Elements (Python)

## 📖 Problem Statement

You are given an array `nums` consisting of positive integers.

Starting with `score = 0`, apply the following algorithm:

  * Choose the smallest integer of the array that is not marked. If there is a tie, choose the one with the smallest index.
  * Add the value of the chosen integer to `score`.
  * Mark **the chosen element and its two adjacent elements if they exist**.
  * Repeat until all the array elements are marked.



Return _the score you get after applying the above algorithm_.

**Example 1:**
    
    
    **Input:** nums = [2,1,3,4,5,2]
    **Output:** 7
    **Explanation:** We mark the elements as follows:
    - 1 is the smallest unmarked element, so we mark it and its two adjacent elements: [_2_ ,_1_ ,_3_ ,4,5,2].
    - 2 is the smallest unmarked element, so we mark it and its left adjacent element: [_2_ ,_1_ ,_3_ ,4,_5_ ,_2_].
    - 4 is the only remaining unmarked element, so we mark it: [_2_ ,_1_ ,_3_ ,_4_ ,_5_ ,_2_].
    Our score is 1 + 2 + 4 = 7.
    

**Example 2:**
    
    
    **Input:** nums = [2,3,5,1,3,2]
    **Output:** 5
    **Explanation:** We mark the elements as follows:
    - 1 is the smallest unmarked element, so we mark it and its two adjacent elements: [2,3,_5_ ,_1_ ,_3_ ,2].
    - 2 is the smallest unmarked element, since there are two of them, we choose the left-most one, so we mark the one at index 0 and its right adjacent element: [_2_ ,_3_ ,_5_ ,_1_ ,_3_ ,2].
    - 2 is the only remaining unmarked element, so we mark it: [_2_ ,_3_ ,_5_ ,_1_ ,_3_ ,_2_].
    Our score is 1 + 2 + 2 = 5.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach1_test.py`](../../../../../../test/python/heaps/lc_2593_find_score_of_an_array_after_marking_all_elements/Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach1_test.py) · [`Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach2_test.py`](../../../../../../test/python/heaps/lc_2593_find_score_of_an_array_after_marking_all_elements/Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach2_test.py) · [`Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach3_test.py`](../../../../../../test/python/heaps/lc_2593_find_score_of_an_array_after_marking_all_elements/Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach1.py`](./Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach1.py)

```python
class Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach1:
    def findScore(self, nums: List[int]) -> int:
        ans = 0
        custom_sorted = [(num, idx) for idx, num in enumerate(nums)]
        custom_sorted.sort()
        marked = [False] * len(nums)

        for i in range(len(nums)):
            number = custom_sorted[i][0]
            index = custom_sorted[i][1]
            if not marked[index]:
                ans += number
                marked[index] = True
                # mark adjacent elements if they exist
                if index - 1 >= 0:
                    marked[index - 1] = True
                if index + 1 < len(nums):
                    marked[index + 1] = True

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach2.py`](./Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach2.py)

```python
class Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach2:
    def findScore(self, nums):
        ans = 0
        marked = [False] * len(nums)

        heap = []
        for i in range(len(nums)):
            heapq.heappush(heap, (nums[i], i))

        while heap:
            number, index = heapq.heappop(heap)
            if not marked[index]:
                ans += number
                marked[index] = True
                # mark adjacent elements if they exist
                if index - 1 >= 0:
                    marked[index - 1] = True
                if index + 1 < len(nums):
                    marked[index + 1] = True

        return ans
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach3.py`](./Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach3.py)

```python
class Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach3:
    def findScore(self, nums: List[int]) -> int:
        ans = 0
        i = 0
        while i < len(nums):
            current_start = i
            while i + 1 < len(nums) and nums[i + 1] < nums[i]:
                i += 1
            current_index = i
            while current_index >= current_start:
                ans += nums[current_index]
                current_index -= 2
            i += 2
        return ans
```
