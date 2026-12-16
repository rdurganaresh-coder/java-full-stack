[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1953 — Maximum Number of Weeks for Which You Can Work (Python)

## 📖 Problem Statement

There are `n` projects numbered from `0` to `n - 1`. You are given an integer array `milestones` where each `milestones[i]` denotes the number of milestones the `i^th` project has.

You can work on the projects following these two rules:

  * Every week, you will finish **exactly one** milestone of **one** project. You **must** work every week.
  * You **cannot** work on two milestones from the same project for two **consecutive** weeks.



Once all the milestones of all the projects are finished, or if the only milestones that you can work on will cause you to violate the above rules, you will **stop working**. Note that you may not be able to finish every project's milestones due to these constraints.

Return _the**maximum** number of weeks you would be able to work on the projects without violating the rules mentioned above_.

**Example 1:**
    
    
    **Input:** milestones = [1,2,3]
    **Output:** 6
    **Explanation:** One possible scenario is:
    ​​​​- During the 1^st week, you will work on a milestone of project 0.
    - During the 2^nd week, you will work on a milestone of project 2.
    - During the 3^rd week, you will work on a milestone of project 1.
    - During the 4^th week, you will work on a milestone of project 2.
    - During the 5^th week, you will work on a milestone of project 1.
    - During the 6^th week, you will work on a milestone of project 2.
    The total number of weeks is 6.
    

**Example 2:**
    
    
    **Input:** milestones = [5,2,1]
    **Output:** 7
    **Explanation:** One possible scenario is:
    - During the 1^st week, you will work on a milestone of project 0.
    - During the 2^nd week, you will work on a milestone of project 1.
    - During the 3^rd week, you will work on a milestone of project 0.
    - During the 4^th week, you will work on a milestone of project 1.
    - During the 5^th week, you will work on a milestone of project 0.
    - During the 6^th week, you will work on a milestone of project 2.
    - During the 7^th week, you will work on a milestone of project 0.
    The total number of weeks is 7.
    Note that you cannot work on the last milestone of project 0 on 8^th week because it would violate the rules.
    Thus, one milestone in project 0 will remain unfinished.
    

**Constraints:**

  * `n == milestones.length`
  * `1 <= n <= 10^5`
  * `1 <= milestones[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1953_MaximumNumberOfWeeksForWhichYouCanWork_test.py`](../../../../../../test/python/arrays/lc_1953_maximum_number_of_weeks_for_which_you_can_work/Solution1953_MaximumNumberOfWeeksForWhichYouCanWork_test.py)

### 🐍 Python 1: Easiest LeetCode Medium - O(n) — [`Solution1953_MaximumNumberOfWeeksForWhichYouCanWork.py`](./Solution1953_MaximumNumberOfWeeksForWhichYouCanWork.py)

#### 📝 Explanation

**Intuition**

**We only need to think about the maximum milestone value, because we can manage the rest with the help of maximum milestone and other elements**

**Approach**

Thinking about the maximum milestone, either it will be completed or it won't be, because all the smaller milestone will be completed for sure.
For the maximum milestone we can add the $minimum$ of $$max(milestone)$$ and $$sum(milestone) - max(milestone)+1$$ because we can/should always go back to the maximum alternatively hence the $$sum-max+1$$

**Complexity**

- Time complexity: $$O (n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O (1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-weeks-for-which-you-can-work/solutions/6794510/)_

```python
class Solution1953_MaximumNumberOfWeeksForWhichYouCanWork:
    def numberOfWeeks(self, m: List[int]) -> int:
        s=sum(m)-max(m)
        x=min(s+1,max(m))
        return x+s
```
