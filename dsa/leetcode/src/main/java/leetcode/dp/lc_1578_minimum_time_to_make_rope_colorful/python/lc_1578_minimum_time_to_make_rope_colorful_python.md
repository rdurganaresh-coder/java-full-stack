[← Back to Dynamic Programming](../../README.md)

# 🧩 #1578 — Minimum Time to Make Rope Colorful (Python)

## 📖 Problem Statement

Alice has `n` balloons arranged on a rope. You are given a **0-indexed** string `colors` where `colors[i]` is the color of the `i^th` balloon.

Alice wants the rope to be **colorful**. She does not want **two consecutive balloons** to be of the same color, so she asks Bob for help. Bob can remove some balloons from the rope to make it **colorful**. You are given a **0-indexed** integer array `neededTime` where `neededTime[i]` is the time (in seconds) that Bob needs to remove the `i^th` balloon from the rope.

Return _the**minimum time** Bob needs to make the rope **colorful**_.

**Example 1:**

![](../java/images/lc_1578_minimum_time_to_make_rope_colorful_img1.jpg)
    
    
    **Input:** colors = "abaac", neededTime = [1,2,3,4,5]
    **Output:** 3
    **Explanation:** In the above image, 'a' is blue, 'b' is red, and 'c' is green.
    Bob can remove the blue balloon at index 2. This takes 3 seconds.
    There are no longer two consecutive balloons of the same color. Total time = 3.

**Example 2:**

![](../java/images/lc_1578_minimum_time_to_make_rope_colorful_img2.jpg)
    
    
    **Input:** colors = "abc", neededTime = [1,2,3]
    **Output:** 0
    **Explanation:** The rope is already colorful. Bob does not need to remove any balloons from the rope.
    

**Example 3:**

![](../java/images/lc_1578_minimum_time_to_make_rope_colorful_img3.jpg)
    
    
    **Input:** colors = "aabaa", neededTime = [1,2,3,4,1]
    **Output:** 2
    **Explanation:** Bob will remove the balloons at indices 0 and 4. Each balloons takes 1 second to remove.
    There are no longer two consecutive balloons of the same color. Total time = 1 + 1 = 2.
    

**Constraints:**

  * `n == colors.length == neededTime.length`
  * `1 <= n <= 10^5`
  * `1 <= neededTime[i] <= 10^4`
  * `colors` contains only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1578_MinimumTimeToMakeRopeColorful_test.py`](../../../../../../test/python/dp/lc_1578_minimum_time_to_make_rope_colorful/Solution1578_MinimumTimeToMakeRopeColorful_test.py)

### 🐍 Python 1: 2 pointers->branchless|C,C++,Py3,Java|beas 100% — [`Solution1578_MinimumTimeToMakeRopeColorful.py`](./Solution1578_MinimumTimeToMakeRopeColorful.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Done long ago. Revise the old codes.
Use 2 pointers & Greedy to solve!
Implemented languagues: C++, C, Python, Java.
Thanks to @Kostiantyn Lazukin mentioning his branchless version, I also make one.
**Approach**

<!-- Describe your approach to solving the problem. -->

Consider the consecutive balloons `color[r:l]` with the same color.
Then
`removes += sum(neededTime[l:r])-max(neededTime[l:r])`

Python code is also implemented.

A slight different C++ version without using accumulate, max_element is implemented . Add  C, Java codes.

The branchless code use the trick `z=x & -sameColor`; when `sameColor==true` `z=x` otherwise `z=0`

Let's consider the testcase

The procees is as follows (add some output to 2nd C++ code)

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$
**Codes using  2 pointers with accumulate + max_element**

**code without accumulate, max_element|C++, C 0ms**

**Single loop branchless C++|0ms**

_Explanation source: [original post](https://leetcode.com/problems/minimum-time-to-make-rope-colorful/solutions/7322071/)_

```python
class Solution1578_MinimumTimeToMakeRopeColorful:
    def minCost(self, colors: str, neededTime: List[int]) -> int:
        n=len(colors)
        l=0
        removes=0
        for r in range(n):
            if (colors[r]!=colors[l]):
                sameColors=neededTime[l:r]
                removes+=sum(sameColors)-max(sameColors)
                l=r
        removes+=sum(neededTime[l:])-max(neededTime[l:])
        return removes
```
