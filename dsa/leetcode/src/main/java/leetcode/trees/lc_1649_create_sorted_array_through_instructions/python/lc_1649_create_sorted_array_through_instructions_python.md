[← Back to Trees & Tries](../../README.md)

# 🧩 #1649 — Create Sorted Array through Instructions (Python)

## 📖 Problem Statement

Given an integer array `instructions`, you are asked to create a sorted array from the elements in `instructions`. You start with an empty container `nums`. For each element from **left to right** in `instructions`, insert it into `nums`. The **cost** of each insertion is the **minimum** of the following:

  * The number of elements currently in `nums` that are **strictly less than** `instructions[i]`.
  * The number of elements currently in `nums` that are **strictly greater than** `instructions[i]`.



For example, if inserting element `3` into `nums = [1,2,3,5]`, the **cost** of insertion is `min(2, 1)` (elements `1` and `2` are less than `3`, element `5` is greater than `3`) and `nums` will become `[1,2,3,3,5]`.

Return _the**total cost** to insert all elements from _`instructions` _into_`nums`. Since the answer may be large, return it **modulo** `10^9 + 7`

**Example 1:**
    
    

    **Input:** instructions = [1,5,6,2]

    **Output:** 1

    **Explanation:** Begin with nums = [].

    Insert 1 with cost min(0, 0) = 0, now nums = [1].

    Insert 5 with cost min(1, 0) = 0, now nums = [1,5].

    Insert 6 with cost min(2, 0) = 0, now nums = [1,5,6].

    Insert 2 with cost min(1, 2) = 1, now nums = [1,2,5,6].

    The total cost is 0 + 0 + 0 + 1 = 1.

**Example 2:**
    
    

    **Input:** instructions = [1,2,3,6,5,4]

    **Output:** 3

    **Explanation:** Begin with nums = [].

    Insert 1 with cost min(0, 0) = 0, now nums = [1].

    Insert 2 with cost min(1, 0) = 0, now nums = [1,2].

    Insert 3 with cost min(2, 0) = 0, now nums = [1,2,3].

    Insert 6 with cost min(3, 0) = 0, now nums = [1,2,3,6].

    Insert 5 with cost min(3, 1) = 1, now nums = [1,2,3,5,6].

    Insert 4 with cost min(3, 2) = 2, now nums = [1,2,3,4,5,6].

    The total cost is 0 + 0 + 0 + 0 + 1 + 2 = 3.

    

**Example 3:**
    
    

    **Input:** instructions = [1,3,3,3,2,4,2,1,2]

    **Output:** 4

    **Explanation:** Begin with nums = [].

    Insert 1 with cost min(0, 0) = 0, now nums = [1].

    Insert 3 with cost min(1, 0) = 0, now nums = [1,3].

    Insert 3 with cost min(1, 0) = 0, now nums = [1,3,3].

    Insert 3 with cost min(1, 0) = 0, now nums = [1,3,3,3].

    Insert 2 with cost min(1, 3) = 1, now nums = [1,2,3,3,3].

    Insert 4 with cost min(5, 0) = 0, now nums = [1,2,3,3,3,4].

    ​​​​​​​Insert 2 with cost min(1, 4) = 1, now nums = [1,2,2,3,3,3,4].

    ​​​​​​​Insert 1 with cost min(0, 6) = 0, now nums = [1,1,2,2,3,3,3,4].

    ​​​​​​​Insert 2 with cost min(2, 4) = 2, now nums = [1,1,2,2,2,3,3,3,4].

    The total cost is 0 + 0 + 0 + 0 + 1 + 0 + 1 + 0 + 2 = 4.

    

**Constraints:**

  * `1 <= instructions.length <= 10^5`
  * `1 <= instructions[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1649_CreateSortedArrayThroughInstructions_Approach1_test.py`](../../../../../../test/python/trees/lc_1649_create_sorted_array_through_instructions/Solution1649_CreateSortedArrayThroughInstructions_Approach1_test.py) · [`Solution1649_CreateSortedArrayThroughInstructions_Approach2_test.py`](../../../../../../test/python/trees/lc_1649_create_sorted_array_through_instructions/Solution1649_CreateSortedArrayThroughInstructions_Approach2_test.py) · [`Solution1649_CreateSortedArrayThroughInstructions_Approach3_test.py`](../../../../../../test/python/trees/lc_1649_create_sorted_array_through_instructions/Solution1649_CreateSortedArrayThroughInstructions_Approach3_test.py)

### 🐍 Python 1: Create Sorted Arrays through Instructions — Fenwick Tree (BIT) & Inversion Counting Optimization. — [`Solution1649_CreateSortedArrayThroughInstructions_Approach1.py`](./Solution1649_CreateSortedArrayThroughInstructions_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/create-sorted-array-through-instructions/solutions/8111049/)_

```python
class Solution1649_CreateSortedArrayThroughInstructions_Approach1:
    def createSortedArray(self, nums: List[int]) -> int:
        #ans stores the ind : [min , max] for each ind in nums
        ans = {i:[0 ,0] for i in range(len(nums))}

        def merge(left , right):
            #Note that we are only concerned about finding numbers strictly greater that and...
            #...numbers strictly less that, for the numbers in the right list if we insert them in the left list
            #Note that this can be done using Bisection also, but this is for the pure merge sort lovers :)

            #NOW
            #starting from the end left and right we can find the numbers ... 
            #...strictly greater than the numbers on the right if we find the first number 
            #... less that or equal to it on numbers in the left list 
            l = len(left)-1
            r = len(right)-1
            while l > -1 and r > -1:
                if nums[left[l]] <= nums[right[r]]:
                    ans[right[r]][1] += ((len(left)-1) - l)
                    r -= 1
                else:
                    l -= 1

            #if the right pointer is not out of bound this means it is greater that all the numbers on the left list
            while r > -1:
                ans[right[r]][1] += len(left) 
                r -= 1  


            #now while merging we can find numbers strictly less than the numbers in the right list
            #...if we find a number on the left list greater that or equal to it while we iterate from start to end on both 

            l = 0
            r = 0
            res = []
            while l < len(left) and r < len(right):
                #since the left and right lists hold indexes nums[ ... ] they go in here
                if nums[left[l]] < nums[right[r]]:
                    res.append(left[l])
                    l += 1
                else:
                    ans[right[r]][0] += l
                    res.append(right[r])
                    r += 1

            #if the right pointer is not out of bound it means all the numbers on the left are less that what its holding...
            #...and same for the elements that come after it.
            while r < len(right):
                ans[right[r]][0] += l
                res.append(right[r])
                r += 1

            res.extend(left[l:])
            return res

        def split(l , r , arr):
            if l == r:
                return [arr[r]]

            mid = (l+r)//2

            left = split(l , mid , arr)
            right = split(mid+1 , r , arr)

            return merge(left , right)

        #It is better to give the mergesort the indexes and also use the indexes for the dictionary
        #... to account for repeated numbers!!
        split(0 , len(nums)-1 , [i for i in range(len(nums))])

        #take only the mean for the real answer
        real_ans = 0
        for i in ans.keys():
            real_ans += min(ans[i])

        return real_ans % ((10**9) + 7)
```

### 🐍 Python 2: Simple Python Solution: O(nlogn) — [`Solution1649_CreateSortedArrayThroughInstructions_Approach2.py`](./Solution1649_CreateSortedArrayThroughInstructions_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/create-sorted-array-through-instructions/solutions/8602927/)_

```python
class Fenwick:
    def __init__(self, size):
        self.tree = [0] * (size + 1)

    def update(self, index):
        while index < len(self.tree):
            self.tree[index] += 1
            index += index & -index   

    def prefix(self, index):
        total = 0
        while index > 0:
            total += self.tree[index]
            index -= index & -index
        return total    

    def range_sum(self, left , right):
        # if left == right:
        #     return 0
        return self.prefix(right) - self.prefix(left)         

class Solution1649_CreateSortedArrayThroughInstructions_Approach2:
    def createSortedArray(self, instructions: List[int]) -> int:
        values = sorted(set(instructions))
        ranks = {val: i + 1 for i, val in enumerate(values)}
        fenwick = Fenwick(len(values))
        total_cost = 0
        val_len = len(values)

        for num in instructions:
            index = ranks[num]
            lower_cost = fenwick.prefix(index - 1)
            upper_cost = fenwick.range_sum(index, val_len)
            total_cost += min(lower_cost, upper_cost)
            fenwick.update(index)
            # print(f" lower cost {lower_cost} , upper_cost : {upper_cost}, fenwick : { fenwick} , total_cost {total_cost}")

        return total_cost % (10**9 + 7)
```

### 🐍 Python 3: BIT / Fenwick Tree — [`Solution1649_CreateSortedArrayThroughInstructions_Approach3.py`](./Solution1649_CreateSortedArrayThroughInstructions_Approach3.py)

```python
class Solution1649_CreateSortedArrayThroughInstructions_Approach3:
    def createSortedArray(self, instructions: List[int]) -> int:
        maxi = max(instructions)

        tree = [0] * (maxi + 1)
        fr = defaultdict(int)
        MOD = 10**9 + 7

        total = 0

        for i, ins in enumerate(instructions):

            node, count = ins - 1, 0

            while node > 0:
                count += tree[node]

                node -= (node & -node)

            total += min(count, i - count - fr[ins])
            total %= MOD

            node = ins
            fr[ins] += 1

            while node < (maxi + 1):
                tree[node] += 1

                node += (node & -node)

        return total
```
