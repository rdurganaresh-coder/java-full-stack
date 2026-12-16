[← Back to Binary Search](../../README.md)

# 🧩 #2251 — Number of Flowers in Full Bloom (Python)

## 📖 Problem Statement

You are given a **0-indexed** 2D integer array `flowers`, where `flowers[i] = [start_i, end_i]` means the `i^th` flower will be in **full bloom** from `start_i` to `end_i` (**inclusive**). You are also given a **0-indexed** integer array `people` of size `n`, where `people[i]` is the time that the `i^th` person will arrive to see the flowers.

Return _an integer array_`answer` _of size_`n` _, where_`answer[i]`_is the**number** of flowers that are in full bloom when the _`i^th` _person arrives._

**Example 1:**

![](../java/images/lc_2251_number_of_flowers_in_full_bloom_img1.jpg)
    
    
    **Input:** flowers = [[1,6],[3,7],[9,12],[4,13]], people = [2,3,7,11]
    **Output:** [1,2,2,2]
    **Explanation:** The figure above shows the times when the flowers are in full bloom and when the people arrive.
    For each person, we return the number of flowers in full bloom during their arrival.
    

**Example 2:**

![](../java/images/lc_2251_number_of_flowers_in_full_bloom_img2.jpg)
    
    
    **Input:** flowers = [[1,10],[3,3]], people = [3,3,2]
    **Output:** [2,2,1]
    **Explanation:** The figure above shows the times when the flowers are in full bloom and when the people arrive.
    For each person, we return the number of flowers in full bloom during their arrival.
    

**Constraints:**

  * `1 <= flowers.length <= 5 * 10^4`
  * `flowers[i].length == 2`
  * `1 <= start_i <= end_i <= 10^9`
  * `1 <= people.length <= 5 * 10^4`
  * `1 <= people[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2251_NumberOfFlowersInFullBloom_Approach1_test.py`](../../../../../../test/python/binary_search/lc_2251_number_of_flowers_in_full_bloom/Solution2251_NumberOfFlowersInFullBloom_Approach1_test.py) · [`Solution2251_NumberOfFlowersInFullBloom_Approach2_test.py`](../../../../../../test/python/binary_search/lc_2251_number_of_flowers_in_full_bloom/Solution2251_NumberOfFlowersInFullBloom_Approach2_test.py) · [`Solution2251_NumberOfFlowersInFullBloom_Approach3_test.py`](../../../../../../test/python/binary_search/lc_2251_number_of_flowers_in_full_bloom/Solution2251_NumberOfFlowersInFullBloom_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2251_NumberOfFlowersInFullBloom_Approach1.py`](./Solution2251_NumberOfFlowersInFullBloom_Approach1.py)

```python
class Solution2251_NumberOfFlowersInFullBloom_Approach1:
    def fullBloomFlowers(self, flowers: List[List[int]], people: List[int]) -> List[int]:
        flowers.sort()
        sorted_people = sorted(people)
        dic = {}
        heap = []

        i = 0
        for person in sorted_people:
            while i < len(flowers) and flowers[i][0] <= person:
                heapq.heappush(heap, flowers[i][1])
                i += 1

            while heap and heap[0] < person:
                heapq.heappop(heap)

            dic[person] = len(heap)

        return [dic[x] for x in people]
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2251_NumberOfFlowersInFullBloom_Approach2.py`](./Solution2251_NumberOfFlowersInFullBloom_Approach2.py)

```python
from sortedcontainers import SortedDict

class Solution2251_NumberOfFlowersInFullBloom_Approach2:
    def fullBloomFlowers(self, flowers: List[List[int]], people: List[int]) -> List[int]:
        difference = SortedDict({0: 0})
        for start, end in flowers:
            difference[start] = difference.get(start, 0) + 1
            difference[end + 1] = difference.get(end + 1, 0) - 1

        positions = []
        prefix = []
        curr = 0
        for key, val in difference.items():
            positions.append(key)
            curr += val
            prefix.append(curr)

        ans = []
        for person in people:
            i = bisect_right(positions, person) - 1
            ans.append(prefix[i])

        return ans
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2251_NumberOfFlowersInFullBloom_Approach3.py`](./Solution2251_NumberOfFlowersInFullBloom_Approach3.py)

```python
class Solution2251_NumberOfFlowersInFullBloom_Approach3:
    def fullBloomFlowers(self, flowers: List[List[int]], people: List[int]) -> List[int]:
        starts = []
        ends = []

        for start, end in flowers:
            starts.append(start)
            ends.append(end + 1)

        starts.sort()
        ends.sort()
        ans = []

        for person in people:
            i = bisect_right(starts, person)
            j = bisect_right(ends, person)
            ans.append(i - j)

        return ans
```
