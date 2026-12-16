[← Back to Dynamic Programming](../../README.md)

# 🧩 #2163 — Minimum Difference in Sums After Removal of Elements (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` consisting of `3 * n` elements.

You are allowed to remove any **subsequence** of elements of size **exactly** `n` from `nums`. The remaining `2 * n` elements will be divided into two **equal** parts:

  * The first `n` elements belonging to the first part and their sum is `sum_first`.
  * The next `n` elements belonging to the second part and their sum is `sum_second`.



The **difference in sums** of the two parts is denoted as `sum_first - sum_second`.

  * For example, if `sum_first = 3` and `sum_second = 2`, their difference is `1`.
  * Similarly, if `sum_first = 2` and `sum_second = 3`, their difference is `-1`.



Return _the**minimum difference** possible between the sums of the two parts after the removal of _`n` _elements_.

**Example 1:**
    
    
    **Input:** nums = [3,1,2]
    **Output:** -1
    **Explanation:** Here, nums has 3 elements, so n = 1. 
    Thus we have to remove 1 element from nums and divide the array into two equal parts.
    - If we remove nums[0] = 3, the array will be [1,2]. The difference in sums of the two parts will be 1 - 2 = -1.
    - If we remove nums[1] = 1, the array will be [3,2]. The difference in sums of the two parts will be 3 - 2 = 1.
    - If we remove nums[2] = 2, the array will be [3,1]. The difference in sums of the two parts will be 3 - 1 = 2.
    The minimum difference between sums of the two parts is min(-1,1,2) = -1. 
    

**Example 2:**
    
    
    **Input:** nums = [7,9,5,8,1,3]
    **Output:** 1
    **Explanation:** Here n = 2. So we must remove 2 elements and divide the remaining array into two parts containing two elements each.
    If we remove nums[2] = 5 and nums[3] = 8, the resultant array will be [7,9,1,3]. The difference in sums will be (7+9) - (1+3) = 12.
    To obtain the minimum difference, we should remove nums[1] = 9 and nums[4] = 1. The resultant array becomes [7,5,8,3]. The difference in sums of the two parts is (7+5) - (8+3) = 1.
    It can be shown that it is not possible to obtain a difference smaller than 1.
    

**Constraints:**

  * `nums.length == 3 * n`
  * `1 <= n <= 10^5`
  * `1 <= nums[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach1_test.py`](../../../../../../test/python/dp/lc_2163_minimum_difference_in_sums_after_removal_of_elements/Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach1_test.py) · [`Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach2_test.py`](../../../../../../test/python/dp/lc_2163_minimum_difference_in_sums_after_removal_of_elements/Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach2_test.py) · [`Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach3_test.py`](../../../../../../test/python/dp/lc_2163_minimum_difference_in_sums_after_removal_of_elements/Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach1.py`](./Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach1.py)

```python
class Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach1:
    def minimumDifference(self, nums: List[int]) -> int:
        n3, n = len(nums), len(nums) // 3

        part1 = [0] * (n + 1)
        # max heap
        total = sum(nums[:n])
        ql = [-x for x in nums[:n]]
        heapq.heapify(ql)
        part1[0] = total

        for i in range(n, n * 2):
            total += nums[i]
            heapq.heappush(ql, -nums[i])
            total -= -heapq.heappop(ql)
            part1[i - (n - 1)] = total

        # min heap
        part2 = sum(nums[n * 2 :])
        qr = nums[n * 2 :]
        heapq.heapify(qr)
        ans = part1[n] - part2

        for i in range(n * 2 - 1, n - 1, -1):
            part2 += nums[i]
            heapq.heappush(qr, nums[i])
            part2 -= heapq.heappop(qr)
            ans = min(ans, part1[i - n] - part2)

        return ans
```

### 🐍 Python 2: 2 heaps +DP||C++68ms Beats 99.23%|Py3 — [`Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach2.py`](./Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Done long ago.
To remove a subsequence of length n such that the remaining sum of 1st half minus sum of the 2nd half is to obtain mininum.
A heap for the 1st half,  other heap for the 2nd half. The elements in the middle can replace the elements in the 1st & 2nd parts.

Both C++ & Python are made.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `n=|nums|/3`
2. Set the vector `diff(n+1,0)` over `long long`
3. Declare max-heap `priority_queue<int> pqL(nums.begin(), nums.begin()+n)` initially to hold the 1st half of the remaining sequence
4. Declare min-heap `priority_queue<int, vector<int>, greater<int>> pqR(nums.begin()+2*n, nums.end())` initially to hold the 2nd half of the remaining subsequence
5. Let `sum=sum(nums[0:n])`
6. Proceed the loop to find the smaller summation for 1st half

7. Resue `sum` for `sum=sum[2n:]`
8. Proceed the loop to find the bigger summation for the 2nd half

9. return `min(diff)`
10. Add Python code; the part for computing `min(diff)` is integrated with the last loop.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n\log n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(n)$
**Code||C++ 68ms**

_Explanation source: [original post](https://leetcode.com/problems/minimum-difference-in-sums-after-removal-of-elements/solutions/6972327/)_

```python
class Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach2:
    def minimumDifference(self, nums: List[int]) -> int:
        n=len(nums)//3
        diff=[0]*(n+1)
        heapify(pqL:=[-x for x in nums[:n]])
        heapify(pqR:=nums[2*n:])
        Sum=sum(nums[:n])
        ans=Sum
        for i in range(n, 2*n+1):
            diff[i-n]=Sum
            x=nums[i]
            if x>=-pqL[0]: continue
            Sum+=x+pqL[0]
            heapreplace(pqL, -x)
        Sum=sum(nums[2*n:])
        ans-=Sum
        for i in range(2*n-1, n-2, -1):
            diff[i-n+1]-=Sum
            ans=min(ans, diff[i-n+1])
            x=nums[i]
            if x<=pqR[0]: continue
            Sum+=x-pqR[0]
            heapreplace(pqR, x)
        return ans
```

### 🐍 Python 3: Best Explanation With Diagram & illustration, no GPT || Heap In Prefix-Suffix, Beats %93.81 — [`Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach3.py`](./Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach3.py)

#### 📝 Explanation

**Video Explanation**

[ Video is in Hindi, English Audio available in setting in few hours ]

**Lecture Notes & Thinking Analogy**

> This notes are hand-written , They are long but if you read you will Understand Solution
This Might have illustration, dry run, concept approaches, etc...

>
<details>
<summary><b>Question Explanation</b> (click)</summary>

</details>

>
<details>
<summary><b>Will Recursion Help ?</b> (click)</summary>

PS. O(N) or O(N log K) is also possible

</details>

>

<details>
<summary><b>Observation Deduction</b> (click)</summary>

</details>

>

> Time complexity: `O( Nlogk )` Space complexity: `O( N )`

_Explanation source: [original post](https://leetcode.com/problems/minimum-difference-in-sums-after-removal-of-elements/solutions/6972594/)_

```python
class Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach3:
    def minimumDifference(self, nums: List[int]) -> int:
        n = len(nums)
        k = n // 3

        # Step 1: Build prefix sums using max-heap
        maxHeap = []
        prefix = [0] * n
        sum_ = 0

        # process starting k element
        for i in range(k):
            heapq.heappush(maxHeap, -nums[i])  # use negation for max heap
            sum_ += nums[i]
        prefix[k - 1] = sum_

        # process more element and choose k only
        for i in range(k, 2 * k):
            if -maxHeap[0] > nums[i]:
                sum_ = prefix[i - 1] - (-heapq.heappop(maxHeap)) + nums[i]
                heapq.heappush(maxHeap, -nums[i])
                prefix[i] = sum_
            else:
                prefix[i] = prefix[i - 1]  # carry forward the previous sum

        # Step 2: Build suffix sums using min-heap
        minHeap = []
        suffix = [0] * n
        sum_ = 0

        for i in range(n - 1, n - k - 1, -1):
            heapq.heappush(minHeap, nums[i])
            sum_ += nums[i]
        suffix[n - k] = sum_

        for i in range(n - k - 1, k - 1, -1):
            if minHeap[0] < nums[i]:
                sum_ = suffix[i + 1] - heapq.heappop(minHeap) + nums[i]
                heapq.heappush(minHeap, nums[i])
                suffix[i] = sum_
            else:
                suffix[i] = suffix[i + 1]  # carry forward the previous sum

        # Step 3: Compute minimum difference of partitions
        ans = float('inf')
        for i in range(k - 1, 2 * k):
            ans = min(ans, prefix[i] - suffix[i + 1])

        return ans
```
