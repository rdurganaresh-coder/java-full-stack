[← Back to Dynamic Programming](../../README.md)

# 🧩 #2376 — Count Special Integers (Python)

## 📖 Problem Statement

We call a positive integer **special** if all of its digits are **distinct**.

Given a **positive** integer `n`, return _the number of special integers that belong to the interval_`[1, n]`.

**Example 1:**
    
    
    **Input:** n = 20
    **Output:** 19
    **Explanation:** All the integers from 1 to 20, except 11, are special. Thus, there are 19 special integers.
    

**Example 2:**
    
    
    **Input:** n = 5
    **Output:** 5
    **Explanation:** All the integers from 1 to 5 are special.
    

**Example 3:**
    
    
    **Input:** n = 135
    **Output:** 110
    **Explanation:** There are 110 integers from 1 to 135 that are special.
    Some of the integers that are not special are: 22, 114, and 131.

**Constraints:**

  * `1 <= n <= 2 * 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2376_CountSpecialIntegers_Approach1_test.py`](../../../../../../test/python/dp/lc_2376_count_special_integers/Solution2376_CountSpecialIntegers_Approach1_test.py) · [`Solution2376_CountSpecialIntegers_Approach2_test.py`](../../../../../../test/python/dp/lc_2376_count_special_integers/Solution2376_CountSpecialIntegers_Approach2_test.py)

### 🐍 Python 1: Simple Digit Dp + Bitmaks for Beginners — [`Solution2376_CountSpecialIntegers_Approach1.py`](./Solution2376_CountSpecialIntegers_Approach1.py)

```python
class Solution2376_CountSpecialIntegers_Approach1:
    def countSpecialNumbers(self, n: int) -> int:
        nums = str(n)
        @cache
        def dp(i, tight, mask, started):

            if i == len(nums):
                return int(started and mask != -1)
            upper = int(nums[i]) if tight else 9
            ans = 0
            if not started:
                ans += dp(i + 1, False, mask, False)

            for d in range(0 if started else 1, upper + 1):
                new_tight = tight and d == int(nums[i])
                if mask == -1 or mask & (1 << d):
                    ans += dp(i + 1, new_tight, -1, True)
                else:
                    ans += dp(i + 1, new_tight, mask | (1 << d), True)
            return ans

        return dp(0, True, 0, False)
```

### 🐍 Python 2: Digit DP with Bit Mask | Classic Structure for all the Digit DP problems — [`Solution2376_CountSpecialIntegers_Approach2.py`](./Solution2376_CountSpecialIntegers_Approach2.py)

#### 📝 Explanation

**Intuition**

 - We have to do something on bits, Range is too large
 So digit dp comes in our mind

**Approach**

- Only difference from Classic digit dp is that how we can track bits of number, so that we can check whether it is repeated or not
- We can do this by bitmask take mask=0 and then check for every (1<<index).
- If (mask & 1<<indx) is alreadt true then this will not count
- For next steps do (mask | (1<<index)) so that we can pass correct mask to next function call.
- Also for leading zeroes case, we can easily check if mask==0 that means no bit is set till now and i==0 that totally means that its leading zero.

**Time Complexity**

- dp[10][2][1024] - index can go upto 10, tight can be 0 or 1 and mask can go upto 1024 in case all 9 bits are set.

_Explanation source: [original post](https://leetcode.com/problems/count-special-integers/solutions/7434110/)_

```python
class Solution2376_CountSpecialIntegers_Approach2:

    def digitDP(self,indx,tight,mask,s,dp):

        if indx>=len(s):
            return 1

        if dp[indx][tight][mask]!=-1:
            return dp[indx][tight][mask]

        limit= int(s[indx]) if tight==1 else 9

        ans=0
        for i in range(0,limit+1):

            if mask==0 and i==0:  # leading zeroes case
                ans+=self.digitDP(indx+1,tight and (i==limit),mask,s,dp)
            else:
                if mask & (1<<i): # when already bit is set
                    continue
                else:
                    ans+=self.digitDP(indx+1,tight and (i==limit),mask | (1<<i),s,dp)

        dp[indx][tight][mask]=ans
        return ans


    def countSpecialNumbers(self, n: int) -> int:


        dp=[[[-1 for _ in range(0,1024)] for _ in range(0,2)] for _ in range(0,10)]
        return self.digitDP(0,1,0,str(n),dp)-1
```
