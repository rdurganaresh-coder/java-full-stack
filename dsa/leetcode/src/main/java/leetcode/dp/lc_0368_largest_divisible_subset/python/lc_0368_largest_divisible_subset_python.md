[← Back to Dynamic Programming](../../README.md)

# 🧩 #368 — Largest Divisible Subset (Python)

## 📖 Problem Statement

Given a set of **distinct** positive integers `nums`, return the largest subset `answer` such that every pair `(answer[i], answer[j])` of elements in this subset satisfies:

  * `answer[i] % answer[j] == 0`, or
  * `answer[j] % answer[i] == 0`



If there are multiple solutions, return any of them.

**Example 1:**
    
    
    **Input:** nums = [1,2,3]
    **Output:** [1,2]
    **Explanation:** [1,3] is also accepted.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,4,8]
    **Output:** [1,2,4,8]
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= 2 * 10^9`
  * All the integers in `nums` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0368_LargestDivisibleSubset_Approach1_test.py`](../../../../../../test/python/dp/lc_0368_largest_divisible_subset/Solution0368_LargestDivisibleSubset_Approach1_test.py) · [`Solution0368_LargestDivisibleSubset_Approach2_test.py`](../../../../../../test/python/dp/lc_0368_largest_divisible_subset/Solution0368_LargestDivisibleSubset_Approach2_test.py) · [`Solution0368_LargestDivisibleSubset_Approach3_test.py`](../../../../../../test/python/dp/lc_0368_largest_divisible_subset/Solution0368_LargestDivisibleSubset_Approach3_test.py)

### 🐍 Python 1: 💡 Interview Approach for Beginners - Clean Code — [`Solution0368_LargestDivisibleSubset_Approach1.py`](./Solution0368_LargestDivisibleSubset_Approach1.py)

#### 📝 Explanation

**Youtube Solution ( In Hindi Language Only )**

**Common Sense**

In Each group atleast one element would be present, so for size 1 we can have n no. of groups.

Now let's make some sense, how would you add a number in the group
Group: [1, 3, 6]
and you have 9, would you be able to add ?
Of Course not why because 9 would not be divisble by 6.

What about 12 ? Yes you can add 12.

**Observation to Add New Number**

Now one more thing to observe here is If I just divide the newly (to be) added number by the maximum element of my group I can make sure the whole group is divided. ( Because the group's LCM is the maximum number )

**Can I add number less than the maximum number in group ?**

Well yes ! Let's see
Group: [1, 4, 8]
and now can I add 2 here ? yes ! Now new Group would be [1, 2, 4, 8]

So I have to handle two things,
1. If the number is greater or equal to maximum of group, then it should be divisible by maximum.
2. If the number is less than maximum of group, it should divide all the group members.

We can see that in first point, It is much easy to add I just need to know maximum but in second point I need to traverse the whole group to be able to add new element.

**What If Say, I Can handle both in First Point itself**

Previously we have seen two points by which we can add new number to a group.
But What if I always make sure that I add new number using first point only. I mean what if I always make sure that the number I am adding is always greater than group ?

Take a Pause and Think about it , How can we do it ?

Okay, so basically I will sort the array to make sure the element which I am going to add is always greater.

Now I don't need to know the group.

So for current element, I can check all the previous and check divisibility and if it is divisble then it can be added to group so I will increase the group size by 1.

Now I know the size, but here I also need to know the group element, So I also keep track of the element. So whenever I increase the group size I will add the previous element. So that I can backtrack the origin of the group. ( Group's starting point would be marked as -1 )

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Sort the Array ( ascending order )
2. For Each Element traverse the previous element
3. If element is divisible by any previous element it means it can be part of that group by we also need to make sure it is part of the group with maximum size, So if we found any bigger group we will add it to that group
4. If we update the group size, it means we have added new element I will update my previous of the current element with group's maximum till now ( before adding )
5. I will also track the index of the last element added in the biggest group
6. Now I will backtraverse from that maximum index ( defined in previous point ) using my previous element array and one by one add into my result list

**Complexity**

- Time complexity: O(n^2)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**If you really come this far, just smile !**

_Explanation source: [original post](https://leetcode.com/problems/largest-divisible-subset/solutions/4699839/)_

```python
class Solution0368_LargestDivisibleSubset_Approach1:
    def largestDivisibleSubset(self, nums: List[int]) -> List[int]:
        nums.sort()
        n = len(nums)
        groupSize = [1] * n
        prevElement = [-1] * n
        maxIndex = 0

        for i in range(n):
            for j in range(i):
                if nums[i] % nums[j] == 0:
                    if groupSize[i] < 1 + groupSize[j]:
                        groupSize[i] = 1 + groupSize[j]
                        prevElement[i] = j
            if groupSize[i] > groupSize[maxIndex]:
                maxIndex = i

        result = []
        while maxIndex != -1:
            result.insert(0, nums[maxIndex])
            maxIndex = prevElement[maxIndex]

        return result
```

### 🐍 Python 2: Clean O(N²) Dynamic Programming + Backtrack | Sort-Based Divisibility Subset Build — [`Solution0368_LargestDivisibleSubset_Approach2.py`](./Solution0368_LargestDivisibleSubset_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
-  We want to find the largest subset of numbers where for any two elements a and b, one divides the other (i.e., a % b == 0 or b % a == 0).
- Sorting the array helps because any divisor of a number comes before it.
- Then we can use Dynamic Programming to build up the solution.
**Approach**

<!-- Describe your approach to solving the problem. -->
 1. Sort the numbers in ascending order.
 2. Use a DP array where dp[i] stores the length of the largest subset ending at nums[i].
 3. For each number, check all previous numbers and update dp[i] if divisible.
 4. Track the maximum subset size and its ending index.
 5. Reconstruct the subset by walking backwards through the array.
 6. Reverse the result to return the subset in correct order.
**Complexity**

**Time Complexity: O(n^2), where n is the number of elements in the list.**

 - For each element, we may compare it with all previous elements.
**Space Complexity: O(n)**

 - We use extra space for the dp array and the result list.

_Explanation source: [original post](https://leetcode.com/problems/largest-divisible-subset/solutions/6621737/)_

```python
class Solution0368_LargestDivisibleSubset_Approach2:
    def largestDivisibleSubset(self, nums):
        # Step 1: Sort the numbers so that divisors come before their multiples
        nums.sort()
        n = len(nums)

        # dp[i] will hold the size of the largest divisible subset ending with nums[i]
        dp = [1] * n

        # Variables to track the size and ending index of the maximum subset
        max_size = 1
        max_index = 0

        # Step 2: Fill the dp array using nested loops
        for i in range(1, n):
            for j in range(i):
                # If nums[i] is divisible by nums[j], it can be chained to the subset ending at nums[j]
                if nums[i] % nums[j] == 0:
                    if dp[j] + 1 > dp[i]:
                        dp[i] = dp[j] + 1

            # Update the largest subset info if we found a longer one
            if dp[i] > max_size:
                max_size = dp[i]
                max_index = i

        # Step 3: Reconstruct the subset by walking backward from max_index
        result = []
        current_num = nums[max_index]
        current_size = max_size

        for i in range(max_index, -1, -1):
            # If the current number is divisible and matches the expected size
            if current_num % nums[i] == 0 and dp[i] == current_size:
                result.append(nums[i])
                current_num = nums[i]
                current_size -= 1

        # Since we collected elements in reverse order, reverse to return in ascending order
        result.reverse()
        return result
```

### 🐍 Python 3: ✅ One Line Solution — [`Solution0368_LargestDivisibleSubset_Approach3.py`](./Solution0368_LargestDivisibleSubset_Approach3.py)

#### 📝 Explanation

(Disclaimer: it is not an example to follow in a real project - it is written for fun and training)

**Code #1.1 - Oneliner**

**Code #1.2 - Unwrapped**

[Ref](https://leetcode.com/problems/largest-divisible-subset/solutions/84002/4-lines-in-python)

---
See similar solution: [2901. Longest Unequal Adjacent Groups Subsequence II](https://leetcode.com/problems/longest-unequal-adjacent-groups-subsequence-ii/solutions/6741145/six-simple-lines-of-code-by-mikposp)

---

_Explanation source: [original post](https://leetcode.com/problems/largest-divisible-subset/solutions/4701670/)_

```python
class Solution0368_LargestDivisibleSubset_Approach3:
    def largestDivisibleSubset(self, a: List[int]) -> List[int]:
        return max(reduce(lambda d,q:d|{q:max((d[p] for p in d if q%p<1),key=len)+[q]},sorted(a),{1:[]}).values(),key=len)
```
