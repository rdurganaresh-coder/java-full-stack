[← Back to Binary Search](../../README.md)

# 🧩 #2141 — Maximum Running Time of N Computers (Python)

## 📖 Problem Statement

You have `n` computers. You are given the integer `n` and a **0-indexed** integer array `batteries` where the `i^th` battery can **run** a computer for `batteries[i]` minutes. You are interested in running **all** `n` computers **simultaneously** using the given batteries.

Initially, you can insert **at most one battery** into each computer. After that and at any integer time moment, you can remove a battery from a computer and insert another battery **any number of times**. The inserted battery can be a totally new battery or a battery from another computer. You may assume that the removing and inserting processes take no time.

Note that the batteries cannot be recharged.

Return _the**maximum** number of minutes you can run all the _`n` _computers simultaneously._

**Example 1:**

![](../java/images/lc_2141_maximum_running_time_of_n_computers_img1.png)
    
    
    **Input:** n = 2, batteries = [3,3,3]
    **Output:** 4
    **Explanation:** 
    Initially, insert battery 0 into the first computer and battery 1 into the second computer.
    After two minutes, remove battery 1 from the second computer and insert battery 2 instead. Note that battery 1 can still run for one minute.
    At the end of the third minute, battery 0 is drained, and you need to remove it from the first computer and insert battery 1 instead.
    By the end of the fourth minute, battery 1 is also drained, and the first computer is no longer running.
    We can run the two computers simultaneously for at most 4 minutes, so we return 4.
    
    

**Example 2:**

![](../java/images/lc_2141_maximum_running_time_of_n_computers_img2.png)
    
    
    **Input:** n = 2, batteries = [1,1,1,1]
    **Output:** 2
    **Explanation:** 
    Initially, insert battery 0 into the first computer and battery 2 into the second computer. 
    After one minute, battery 0 and battery 2 are drained so you need to remove them and insert battery 1 into the first computer and battery 3 into the second computer. 
    After another minute, battery 1 and battery 3 are also drained so the first and second computers are no longer running.
    We can run the two computers simultaneously for at most 2 minutes, so we return 2.
    

**Constraints:**

  * `1 <= n <= batteries.length <= 10^5`
  * `1 <= batteries[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2141_MaximumRunningTimeOfNComputers_Approach1_test.py`](../../../../../../test/python/binary_search/lc_2141_maximum_running_time_of_n_computers/Solution2141_MaximumRunningTimeOfNComputers_Approach1_test.py) · [`Solution2141_MaximumRunningTimeOfNComputers_Approach2_test.py`](../../../../../../test/python/binary_search/lc_2141_maximum_running_time_of_n_computers/Solution2141_MaximumRunningTimeOfNComputers_Approach2_test.py) · [`Solution2141_MaximumRunningTimeOfNComputers_Approach3_test.py`](../../../../../../test/python/binary_search/lc_2141_maximum_running_time_of_n_computers/Solution2141_MaximumRunningTimeOfNComputers_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2141_MaximumRunningTimeOfNComputers_Approach1.py`](./Solution2141_MaximumRunningTimeOfNComputers_Approach1.py)

```python
class Solution2141_MaximumRunningTimeOfNComputers_Approach1:
    def maxRunTime(self, n: int, batteries: List[int]) -> int:
        # Get the sum of all extra batteries.
        batteries.sort()   
        extra = sum(batteries[:-n])

        # live stands for the n largest batteries we chose for n computers.

        live = batteries[-n:]

        # We increase the total running time using 'extra' by increasing 
        # the running time of the computer with the smallest battery.
        for i in range(n - 1):
            # If the target running time is between live[i] and live[i + 1].
            if extra // (i + 1) < live[i + 1] - live[i]:
                return live[i] + extra // (i + 1)

            # Reduce 'extra' by the total power used.
            extra -= (i + 1) * (live[i + 1] - live[i])

        # If there is power left, we can increase the running time 
        # of all computers.
        return live[-1] + extra // n
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2141_MaximumRunningTimeOfNComputers_Approach2.py`](./Solution2141_MaximumRunningTimeOfNComputers_Approach2.py)

```python
class Solution2141_MaximumRunningTimeOfNComputers_Approach2:
    def maxRunTime(self, n: int, batteries: List[int]) -> int:
        left, right = 1, sum(batteries) // n

        while left < right:
            target = right - (right - left) // 2

            extra = 0
            for power in batteries:
                extra += min(power, target)

            if extra // n >= target:
                left = target
            else:
                right = target - 1

        return left
```

### 🐍 Python 3: Binary search is good|11ms Beats 97.45% — [`Solution2141_MaximumRunningTimeOfNComputers_Approach3.py`](./Solution2141_MaximumRunningTimeOfNComputers_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Done very long ago, the old code revised.
Binary search can solve many problems; this question can be solved also by binary search & much easier to undertand than other approaches.

The binary search used here is a 3-pointer method `l, r, ans` which can avoid the wrong setting in 2-pointer binary searching method.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. initial setting:
    - l=min(batteries)
    - r=sum(batteries)/n
    - ans=0
2. while loop:

3. return `ans`
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(m\log(sum/n))$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code|C++ 11ms Beats 97.45%**

_Explanation source: [original post](https://leetcode.com/problems/maximum-running-time-of-n-computers/solutions/7384467/)_

```python
class Solution2141_MaximumRunningTimeOfNComputers_Approach3:
    def maxRunTime(self, n: int, batteries: List[int]) -> int:
        l, r, ans=min(batteries), sum(batteries)//n, 0
        while l<=r:
            mid=(l+r)>>1
            reserve=0
            for x in batteries: reserve+=min(x, mid)
            if reserve>=mid*n:
                ans=mid
                l=mid+1
            else:
                r=mid-1
        return ans
```
