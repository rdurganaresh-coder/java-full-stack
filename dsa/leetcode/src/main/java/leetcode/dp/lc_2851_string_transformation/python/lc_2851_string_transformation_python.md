[← Back to Dynamic Programming](../../README.md)

# 🧩 #2851 — String Transformation (Python)

## 📖 Problem Statement

You are given two strings `s` and `t` of equal length `n`. You can perform the following operation on the string `s`:

  * Remove a **suffix** of `s` of length `l` where `0 < l < n` and append it at the start of `s`.  
For example, let `s = 'abcd'` then in one operation you can remove the suffix `'cd'` and append it in front of `s` making `s = 'cdab'`.



You are also given an integer `k`. Return _the number of ways in which_`s` _can be transformed into_`t` _in**exactly** _`k` _operations._

Since the answer can be large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** s = "abcd", t = "cdab", k = 2
    **Output:** 2
    **Explanation:** 
    First way:
    In first operation, choose suffix from index = 3, so resulting s = "dabc".
    In second operation, choose suffix from index = 3, so resulting s = "cdab".
    
    Second way:
    In first operation, choose suffix from index = 1, so resulting s = "bcda".
    In second operation, choose suffix from index = 1, so resulting s = "cdab".
    

**Example 2:**
    
    
    **Input:** s = "ababab", t = "ababab", k = 1
    **Output:** 2
    **Explanation:** 
    First way:
    Choose suffix from index = 2, so resulting s = "ababab".
    
    Second way:
    Choose suffix from index = 4, so resulting s = "ababab".
    

**Constraints:**

  * `2 <= s.length <= 5 * 10^5`
  * `1 <= k <= 10^15`
  * `s.length == t.length`
  * `s` and `t` consist of only lowercase English alphabets.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2851_StringTransformation_test.py`](../../../../../../test/python/dp/lc_2851_string_transformation/Solution2851_StringTransformation_test.py)

### 🐍 Python 1: Complete guide covering all topics with links from where to study || Brute Force->optimal — [`Solution2851_StringTransformation.py`](./Solution2851_StringTransformation.py)

#### 📝 Explanation

`Hey folks don't give up.`
**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We only have to return the number of ways in which s can be transformed into t in exactly k operations. Whenever such type of string question comes don't think of actually transforming the string.
Without transforming the string think how we can get to our answer.Don't think of time complexity right now.

Read the complete article.
**Approach**

<!-- Describe your approach to solving the problem. -->
If k=0 then if s is equal to t then answer is 1 else its 0.(This is sort of base condition.)
Let good string be desired string and bad string be undesired string.
Let good count be the count of indexes from where if I rotate the string I get good string. (Each operation is just a rotation.)
Let bad count be the count of indexes from where if I rotate the string I get bad string.

Now to reach a good string i can come from another good string or from a bad string.
Now to reach a bad string i can come from another bad string or from a good string.

After each move my string must be rotated.

**EXAMPLES:**
s=`"abcd"`, then these are the corresponding Rotated States:
- 0 -> abcd
- 1 -> dabc
- 2 -> cdab
- 3 -> bcda

**Good String**

1. If previous string was good then there are (good-1) ways to reach new good string. But Why? the reason is simple i cannot stay at same rotated state. And if i rotate my string then i can only change to other good states. I will explain it with example too.⬇️⬇️
2. If previous string was bad then there are good ways to reach new good string.

**Bad String**

1. If previous string was bad then there are (bad-1) ways to reach new bad string.
2. If previous string was good then there are bad ways to reach new bad string.

**Example**
- s = "ababab", t = "ababab"
- n = length of s = 6

- good string = t
- bad string = string those are not t like "bababa"

- here good count = 3
 (as rotation from index 0,2,4 gives me good string that is t.)

- bad count = remaining index = n - good = 3

In short if we have data of previous state that is [good ways, bad ways] and we calculate [new good ways, new bad ways]

But what about the first state as there is no previous state for it.
Lets analyze, for first state that is k=0 (no operation performed)
my dp=[same, 1-same]. And same= (s == t). that is if (s==t) then same=1, else its zero.

**If s == t**
-
- dp= [1, 0]
- as there is only one way to get good string without performing any operation

**If s != t**
-
- dp= [0, 1]
- as there is no way to get good string without performing any operation

`Hey folks don't give up.`

**String Matching**

If s is rotation of t then only we can convert s to t else my answer is *zero*. And this can be find by finding occurence of t in s+s.
To understand it better you can solve https://leetcode.com/problems/rotate-string/
And we can also find indexes too. Any string matching algorithm like kmp,z algorith, rolling hash(rabin karp) can be used. We have just apply it once. It gives me count of occurence. And this is my good count.
https://www.geeksforgeeks.org/kmp-algorithm-for-pattern-searching/
I am using kmp here you can use other algorithms too.

**Dynamic Programming**

I have already explained the dp approach. And in constant space and linear time we can find total good ways after exactly K moves.

**Approach 1 Code**

Gives ***TLE*** but `important to understand`

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(k)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$

**Why TLE**

So the main problem here is K is too large. `1 <= k <= 10^15`
And the good part is we have solved it in constant space.
So this is a standard problem where we have dp of linear time constant space we can solve it in d³log(n).
Here comes Matrix Exponentiation in play.

`Hey folks don't give up.`

**Matrix Exponentiation**

I recommend you to watch some good tutorial for this topic.

I highky recommend you to go through this article once https://zobayer.blogspot.com/2010/11/matrix-exponentiation.html

I believe you have gone through the tutorial and article.

From the above image let mat = matrix, prev= previous state, new = new state

first_state=[[same],[1-same]], And to quickly get result after n operation we will use matrix exponentaion.
new state / desired state = matⁿ * first_state
Don't get confused by n it just denote the number of operation.
And this caclutation only takes 2³log(n) time.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n + log(k))$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/string-transformation/solutions/6265876/)_

```python
class Solution2851_StringTransformation:
    def numberOfWays(self, s: str, t: str, k: int) -> int:
        n=len(t)
        x=s+s[:n-1]
        MOD=10**9+7

        def kmp():
            count=0
            lps=[0]*n
            i,j=1,0
            while i < n:
                if t[i] == t[j]:
                    j+=1
                    lps[i]=j
                    i+=1
                elif j > 0:
                    j=lps[j-1]
                else:
                    i+=1

            i,j=0,0
            while i < len(x):
                if x[i] == t[j]:
                    j+=1
                    i+=1
                elif j > 0:
                    j=lps[j-1]
                else:
                    i+=1
                if j == n:
                    count+=1
                    j=lps[j-1]
            return count

        good=kmp()
        bad,same=n-good,int(s == t)

        if good == 0:
            return 0

        dp=[same,1-same] # [good ways, bad ways]
        # after each move i have to rotate cant stay on same rotation
        for _ in range(k):
            newdp=[0,0]
            newdp[0]=(dp[0]*(good-1) + dp[1]*(good))%MOD
            # good to other goods  +  bad to good
            newdp[1]=(dp[0]*(bad) + dp[1]*(bad-1)) %MOD
            # good to bad  +  bad to other bads
            dp=newdp

        return dp[0]
```
