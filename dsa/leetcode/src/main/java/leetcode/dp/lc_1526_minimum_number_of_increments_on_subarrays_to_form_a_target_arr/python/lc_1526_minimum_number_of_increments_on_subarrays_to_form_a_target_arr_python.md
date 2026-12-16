[← Back to Dynamic Programming](../../README.md)

# 🧩 #1526 — Minimum Number of Increments on Subarrays to Form a Target Array (Python)

## 📖 Problem Statement

You are given an integer array `target`. You have an integer array `initial` of the same size as `target` with all elements initially zeros.

In one operation you can choose **any** subarray from `initial` and increment each value by one.

Return _the minimum number of operations to form a_`target` _array from_`initial`.

The test cases are generated so that the answer fits in a 32-bit integer.

**Example 1:**
    
    
    **Input:** target = [1,2,3,2,1]
    **Output:** 3
    **Explanation:** We need at least 3 operations to form the target array from the initial array.
    [**_0,0,0,0,0_**] increment 1 from index 0 to 4 (inclusive).
    [1,**_1,1,1_** ,1] increment 1 from index 1 to 3 (inclusive).
    [1,2,**_2_** ,2,1] increment 1 at index 2.
    [1,2,3,2,1] target array is formed.
    

**Example 2:**
    
    
    **Input:** target = [3,1,1,2]
    **Output:** 4
    **Explanation:** [**_0,0,0,0_**] -> [1,1,1,**_1_**] -> [**_1_** ,1,1,2] -> [**_2_** ,1,1,2] -> [3,1,1,2]
    

**Example 3:**
    
    
    **Input:** target = [3,1,5,4,2]
    **Output:** 7
    **Explanation:** [**_0,0,0,0,0_**] -> [**_1_** ,1,1,1,1] -> [**_2_** ,1,1,1,1] -> [3,1,**_1,1,1_**] -> [3,1,**_2,2_** ,2] -> [3,1,**_3,3_** ,2] -> [3,1,**_4_** ,4,2] -> [3,1,5,4,2].
    

**Constraints:**

  * `1 <= target.length <= 10^5`
  * `1 <= target[i] <= 10^5`
  * ​​​​​​​The input is generated such that the answer fits inside a 32 bit integer.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach1_test.py`](../../../../../../test/python/dp/lc_1526_minimum_number_of_increments_on_subarrays_to_form_a_target_arr/Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach1_test.py) · [`Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach2_test.py`](../../../../../../test/python/dp/lc_1526_minimum_number_of_increments_on_subarrays_to_form_a_target_arr/Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach2_test.py) · [`Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach3_test.py`](../../../../../../test/python/dp/lc_1526_minimum_number_of_increments_on_subarrays_to_form_a_target_arr/Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach1.py`](./Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach1.py)

```python
class Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach1:
    def minNumberOperations(self, target: List[int]) -> int:
        n = len(target)
        ans = target[0]
        for i in range(1, n):
            ans += max(target[i] - target[i - 1], 0)
        return ans
```

### 🐍 Python 2: 2 animated solutions: divide&conquer + greedy — [`Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach2.py`](./Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach2.py)

#### 📝 Explanation

**Introduction**

Most solutions here seem to present the same approach, which I am tempted to categorize as a "trick" solution. It is extremely easy to implement if you've seen the problem before but it can be very difficult to come up with intuitively, and arguably even harder to properly explain and prove.
I find that a little unreliable; can you really come up with that in an interview setting if your mind doesn't wander the right way? That's why in this solution we will present two different approaches:

 1. A first sub-optimal **divide and conquer** approach which is cumbersome to implement (and slow) BUT can be constructed methodically and will help us build intuition about the problem
 2. The "tricky" **greedy** solution that everyone's talking about. **You can jump to solution 2 if this is the only one you want to read, the 2 parts are (almost) independent**. I just recommend going through the first one to strengthen your intuition about the problem.

----
----

**Solution 1: Divide and conquer**

**Approach**

The general intuition about the problem is clear: to minimize the number of operations, we want to select in each step the largest suitable subarray and increment all its values at once.
At some point tho, we will need to split the subarray. Let's try to visualize a dry-run on the example array `[5,5,4,2,3,4,3,5]`to understand the basic mechanics:

In this example, following our intuition, we started out by selecting the largest subarray (the whole array) and incremented its value until we ran into a road block. That happened **when we encountered the minimum of the target subarray** because we can not keep increasing the values past that point.
So what do we do?

> 💡 *We can simply split the subarray around its minimum. Then we keep going with the two new subarrays on either side*

Let's see that idea in action until the end:

That should work a treat. But there's an issue: each time we split into new subarrays, **we need to know the minima of the new subarrays and their positions**, so we can split them correctly in due time. But how to do that efficiently? We can not afford to do it in $O(n)$ at every step.

Can we find a data structure that can efficiently retrieve the minimum of any subarray ?

> 💡 *Segment trees!*
They are not pleasant to implement, but they do exactly what we need.
(Let me know if there is a simpler data structure for that purpose!)

N.B: I will not explain segment trees here and will assume that you are familiar with them. If not, there are plenty of online resources to learn about them, like [this one](https://cp-algorithms.com/data_structures/segment_tree.html)

**Summary**

And here we have the full concept of our algorithm:
- select the largest available subarray and increment it until we "bump into the minimum" of the target subarray. The number of operations required is the difference between the starting value in our subarray and the minimum of the target subarray
- split the current subarray around the minimum
- pick one of the resulting new subarrays and efficiently extract their minima *via* a segment tree
- repeat until done and keep count of the operations

Importantly, there was no big leap in logic here. This whole thought process can be constructed quite methodically and does not require any trick.
The implementation is quite a pain although most of it is just the segment tree.

**Time complexity**

$O(nlog(n))$ (I think).
Basically, we split the array at most $n$ times. In each step we need to do a segment tree query in $O(log(n))$ which leads to $O(nlog(n))$
the loop over the `minPos` array does not inflate the complexity, because there are at most $n$ `minPos` in the whole array, leading to an amortized $O(1)$ complexity in average for each interval (I think).
the solution is very slow tho (~3000ms), which might mean that I got the complexity wrong or that the prefactors are massive.

-----------

---------
**Solution 2: tricky greedy**

**Visual intuition**

Okay, let's visualize some elementary arrays and fill them up with the optimal strategy that we discussed above. We'll look at 3 simple arrays arrays: a single column, then two columns (with the second one being smaller), and finally a 3-column array (with the last column being larger):

Let's imagine we're building these columns. What do we notice?
- the first column costs as many operations as its height (duh)
- When the next column is smaller than the current one, it doesn't cost any additional operations! We can simply "build it along" by using a subarray that includes it until it's all built up.
- When the ${i+1}^{st}$ column is higher than the $i^{th}$, we obviously can not build it along. Instead we will have to finish it separately, and it will take $h_{i+1} - h_{i}$ additional operations, where $h_i$ is the height of column $i$

Now imagine that you are going up and down the steps of your full array (and that you are a kitten. Please.)

You need at least `target[0]` operations to "build" the first step. But here is the trick:
- if you go down (or same level) for the next step, no additional operation required: all lower steps can simply have been built "on our way up" while incrementing the higher one, thanks to a subarray extending from the high step to the low ones.
- If you go up however! That means that this next step will definitely require additional operations compared to the previous one. The number of additional operations is the height of the "barrier"; **the positive difference between the next step and the previous**!

This is the gist of the solution. You can simply record the first value, and then accumulate all the positive differences (while ignoring the negative ones). Very neat trick for a super simple and efficient solution!

N.B: this was not a fully rigorous proof. There are a few leaps in logic that I have masterfully hidden under the carpet (can you see which ones?). For a great, thorough proof, I simply recommend [the official leetcode solution](https://assets.leetcode.com/users/images/da91e348-46c4-4859-8bc2-b70d9455ce7b_1761682244.0913928.gif) again cause it does that very well.

**Time complexity**

$O(n)$

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-increments-on-subarrays-to-form-a-target-array/solutions/7311914/)_

```python
# class for a node of the segment tree
class TreeNode:
    def __init__(self, val = None, left = None, right = None, positions = None):
        self.left = left
        self.right = right
        #this variable holds the minimum value of the segment
        self.minVal = val
        #this variable holds the positions of the minima
        self.positions = [] if positions is None else positions

# class for the segment tree
class SegmentTree:
    def __init__(self, array):
        self.n = len(array)
        self.root = self.build(array)

    def build(self, array, left=0, right = None):
        if right is None:
            right = self.n - 1

        if left == right:
            return TreeNode(val = array[left], positions=[left])

        node = TreeNode()
        mid = (left + right) // 2
        leftChild = self.build(array, left, mid)
        rightChild = self.build(array, mid + 1, right)
        node.left, node.right = leftChild, rightChild
        if leftChild.minVal < rightChild.minVal:
            node.minVal, node.positions = leftChild.minVal, list(leftChild.positions)
        elif rightChild.minVal < leftChild.minVal:
            node.minVal, node.positions = rightChild.minVal, list(rightChild.positions)
        else:
            #if both children had equal minimum, we join the lists of positions
            node.minVal = leftChild.minVal
            node.positions = leftChild.positions + rightChild.positions
        return node


    def query(self, ltarget, rtarget, l=0, r=None, node=None):
        if r == None:
            r = self.n - 1
        if node == None:
            node = self.root

        if ltarget == l and rtarget == r:
            return node.minVal, node.positions

        mid = (l+r) // 2
        if rtarget <= mid:
            return self.query(ltarget, rtarget, l, mid, node.left)
        elif ltarget > mid:
            return self.query(ltarget, rtarget, mid + 1, r, node.right)
        else:
            lminVal, lpos = self.query(ltarget, mid, l, mid, node.left)
            rminVal, rpos = self.query(mid + 1, rtarget, mid + 1, r, node.right)
            if lminVal < rminVal:
                return lminVal, lpos
            elif rminVal < lminVal:
                return rminVal, rpos
            else:
                return lminVal, lpos + rpos


# main solution
class Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach2:
    def minNumberOperations(self, target: List[int]) -> int:
        n = len(target)
        stree = SegmentTree(target)

        # this stack will hold all the subarrays that we need to visit and their value
        # format of a subarray: (left_bound, right_bound, current_value)
        intervals = [(0, n-1, 0)]

        operations = 0
        while intervals:
            left, right, val = intervals.pop()
            if right < left:
                continue

            # obtaining the minima and their positions from seg tree
            intervalMin, minPos = stree.query(left, right) 
            operations += (intervalMin - val) 
            val = intervalMin
            # splitting the subarray around the minima
            for breakPoint in minPos:
                intervals.append((left, breakPoint - 1, val))  # adding to stack
                left = breakPoint + 1
            if right >= left:
                intervals.append((left, right, val))  # adding last interval to stack

        return operations
```

### 🐍 Python 3: Beats 99% | Explained — [`Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach3.py`](./Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach3.py)

#### 📝 Explanation

**Explanation**

The problem is about finding the minimum number of operations needed to form a target array from an all-zero array. In one operation, you can increment all elements in any subarray by one.

The idea is to count how much each element increases compared to the previous one, every upward change represents new operations required.

**Line 1:** Defines a class named Solution to contain the method for calculating the minimum operations.

        class Solution:

**Line 2:** Defines the method minNumberOperations which takes a list of integers target and returns an integer.

        def minNumberOperations(self, target: List[int]) -> int:

**Line 3:** Initializes two variables - res to store the total number of operations and prev to store the previous element’s value (starting from 0).

        res = prev = 0

**Line 4:** Starts looping through each number x in the target array.

        for x in target:

**Line 5:** Checks if the current number x is greater than the previous number prev. If yes, adds the difference (x - prev) to res since those are new increments required.

        if x > prev:
            res += x - prev

**Line 6:** Updates prev to the current number x for the next iteration.

        prev = x

**Line 7:** Returns the total number of operations stored in res.

        return res

___

**Complexity**

- **Time complexity:** O(n) - The array is traversed once.

- **Space complexity:** O(1) - Only constant extra variables (res, prev) are used.

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-increments-on-subarrays-to-form-a-target-array/solutions/7312095/)_

```python
class Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach3:
    def minNumberOperations(self, target: List[int]) -> int:
        res = prev = 0
        for x in target:
            if x > prev:
                res += x - prev
            prev = x
        return res
```
