[← Back to Dynamic Programming](../../README.md)

# 🧩 #3352 — Count K-Reducible Numbers Less Than N (Python)

## 📖 Problem Statement

You are given a **binary** string `s` representing a number `n` in its binary form.

You are also given an integer `k`.

An integer `x` is called **k-reducible** if performing the following operation **at most** `k` times reduces it to 1:

  * Replace `x` with the **count** of set bits in its binary representation.



For example, the binary representation of 6 is `"110"`. Applying the operation once reduces it to 2 (since `"110"` has two set bits). Applying the operation again to 2 (binary `"10"`) reduces it to 1 (since `"10"` has one set bit).

Return an integer denoting the number of positive integers **less** than `n` that are **k-reducible**.

Since the answer may be too large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** s = "111", k = 1

**Output:** 3

**Explanation:**

`n = 7`. The 1-reducible integers less than 7 are 1, 2, and 4.

**Example 2:**

**Input:** s = "1000", k = 2

**Output:** 6

**Explanation:**

`n = 8`. The 2-reducible integers less than 8 are 1, 2, 3, 4, 5, and 6.

**Example 3:**

**Input:** s = "1", k = 3

**Output:** 0

**Explanation:**

There are no positive integers less than `n = 1`, so the answer is 0.

**Constraints:**

  * `1 <= s.length <= 800`
  * `s` has no leading zeros.
  * `s` consists only of the characters `'0'` and `'1'`.
  * `1 <= k <= 5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3352_CountKReducibleNumbersLessThanN_Approach1_test.py`](../../../../../../test/python/dp/lc_3352_count_k_reducible_numbers_less_than_n/Solution3352_CountKReducibleNumbersLessThanN_Approach1_test.py) · [`Solution3352_CountKReducibleNumbersLessThanN_Approach2_test.py`](../../../../../../test/python/dp/lc_3352_count_k_reducible_numbers_less_than_n/Solution3352_CountKReducibleNumbersLessThanN_Approach2_test.py) · [`Solution3352_CountKReducibleNumbersLessThanN_Approach3_test.py`](../../../../../../test/python/dp/lc_3352_count_k_reducible_numbers_less_than_n/Solution3352_CountKReducibleNumbersLessThanN_Approach3_test.py)

### 🐍 Python 1: Simple using digit dp and normal dp  (Beats 60%) very intutive solution  — [`Solution3352_CountKReducibleNumbersLessThanN_Approach1.py`](./Solution3352_CountKReducibleNumbersLessThanN_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/count-k-reducible-numbers-less-than-n/solutions/8311330/)_

```python
#67  6-$
class Solution3352_CountKReducibleNumbersLessThanN_Approach1:
    #valid[i][j] says if we can reduce i to 1 in j moves 
    #here i is the count of 1 bits (NOTE)
    valid=[[False]*(6) for _ in range(801)]
    for i in range(6):
        valid[1][i]=True 
    for i in range(801):
        for j in range(1,6):
            valid[i][j]=valid[(bin(i).count('1'))][j-1]
    def countKReducibleNumbers(self, s: str, k: int) -> int:

        # for row in self.valid:
        #     print(*row)
        @cache
        def dp(s,idx,tight,cnt):
            if idx==len(s):
                if tight:
                    #stricly less than s 
                    return 0
                if self.valid[cnt][k-1]:
                    #we use k-1 as we already reduced for #actual binary representation to cnt
                    #example 10111 to -> 100 already used #1 
                    # print(num)
                    return 1 
                return 0
            max_val=1
            if tight :
                max_val=int(s[idx])
            ans=0
            # print(1)
            for i in range(max_val+1):
                if i==max_val and tight:
                    # Num=num[:]
                    # Num.append(i)
                    if i==1:    
                        ans=(ans+dp(s,idx+1,True,cnt+1))%(10**9+7)
                    else:
                        ans=(ans+dp(s,idx+1,True,cnt))%(10**9+7)
                else:
                    if i==1:
                        # Num=num[:]
                        # Num.append(i)
                        ans=(ans+dp(s,idx+1,False,cnt+1))%(10**9+7)
                    else:
                        # Num=num[:]
                        # Num.append(i)
                        ans=(ans+dp(s,idx+1,False,cnt))%(10**9+7)
            return ans
        a=[]
        ans=dp(s,0,True,0)
        dp.cache_clear()
        return ans
```

### 🐍 Python 2: No combinatorics | take no take DP | detailed explanation + commented code | Python — [`Solution3352_CountKReducibleNumbersLessThanN_Approach2.py`](./Solution3352_CountKReducibleNumbersLessThanN_Approach2.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
This is a take(1) no take(0) dp problem.

We skip the first iteration of reduction and start from second, since 800 is much more computable than 2^80. So k-=1.

First precompute #steps for each number of set bits in [1,800] to reduce to 1

Its easier to digit DP on numbers<=s than <s, so s-=1.

Let s* be a number<=s that can be reduced to 1 within k steps (steps[#1s of s*]<=k)

Now generate s* bit by bit, by comparing with s.
We can decide s*[i] based on $$mustSmaller$$
$$mustSmaller$$ tells if the prefix(More significant bits) already decide s>s*.
$$!mustSmaller$$ means that the entire prefix of s and s* are equal(since we never consider s<s* cases).

        mustSmaller: s[:i]>s*[:i]
            the prefixes already decided the current s*<s,
            no matter s*[i] is 1 or 0
            therefore choose whatever onwards

        !mustSmaller: s[:i]==s*[:i] (currently draw)
            if s[i]==1:
                choose s*[i]==0 -> mustsmaller onwards
                choose s*[i]==1 -> keep draw
            else:
                can only choose s*[i]==0 -> keep draw

**Complexity**

- Time complexity:
O(MAX) precomputation + O(N^2) topdown dp
MAX = 800, N = len(s)

_Explanation source: [original post](https://leetcode.com/problems/count-k-reducible-numbers-less-than-n/solutions/6034869/)_

```python
steps = [0 for _ in range(805)]  #steps for i to be reduced to 1
def countBits(a):
    res=0
    while a>0:
        if a&1:
            res+=1
        a>>=1
    return res

for i in range(1,805):  #O(4*805), terminates <5 steps for each number
    cur = i
    res=0
    while cur>1:
        cur = countBits(cur)
        res+=1
    steps[i]=res

class Solution3352_CountKReducibleNumbersLessThanN_Approach2:
    def sub1(self,arr): #for s-=1 only
        for i in range(len(arr)-1,-1,-1):
            if arr[i]==1:
                arr[i]=0
                break
            else:
                arr[i]=1
        return arr

    def countKReducibleNumbers(self, s: str, k: int) -> int:
        k-=1
        MOD = 10**9 + 7
        s = [1 if a=="1" else 0 for a in s]
        s = self.sub1(s) #transform <=s into <s
        N = len(s)

        """
        i:              current index of s[i] and s*[i]
        placed:         #1s placed in s*[:i]
        mustSmaller:    True if s[:i]>s*[:i]
        """
        @cache
        def dfs(i,placed,mustSmaller):  
            if i==N:
                return 1 if steps[placed]<=k else 0

            res=0
            if mustSmaller: #s[:i]>s*[:i], can choose whatever
                res+=dfs(i+1, placed,True)
                res%=MOD
                res+=dfs(i+1, placed+1,True)
                res%=MOD
                return res

            #currently draw, s[:i]==s*[:i]
            if s[i]==1:
                res+= dfs(i+1, placed,True)  #s*[i]=0, mustSmaller afterwards
                res%=MOD
                res+= dfs(i+1, placed+1,False)  #s*[i]=1, extend draw
                res%=MOD
            else:
                res+= dfs(i+1, placed,False)  #s*[i]==0, extend draw
                res%=MOD
            return res


        ans = dfs(0,0,False)            
        return ans
```

### 🐍 Python 3: Simple digit DP solution — [`Solution3352_CountKReducibleNumbersLessThanN_Approach3.py`](./Solution3352_CountKReducibleNumbersLessThanN_Approach3.py)

#### 📝 Explanation

**Intuition**

* if a number is at max $2^{800}$ there can be at max 800 ones in the number
* now for a number with 5 bits we can compute ops(5) = ops(2) as 5 is having 2 set-bits so after 5 the next step is 2
* so we can precompute the ops for number till 800 as there can be max 800 1s

**Approach**

* now for a binary string to check for the numbers less than that we generally can scan through bits from left to right and if there is a 1 we can just fix it as 0 then for all the remaining bits in the suffix they can take any value so `2^suffix_length` compbinations
* for the total number we can just add the values for all the prefix fixations
* now for k-reducible once we have fixed the current bit to 0 then we can have as many 1s in the suffix as possible but at max we can have suffix number of ones so we can run a loop from 0 to suffix length + the ones in the prefix as cnt then for each the contribution shall be `(suffix_lenght C cnt)` that is the number of such combinations where we put cnt number of 1s in the suffix. but before adding the contribution we need to check `if ops[cnt]<=k `then only we add it to contribution as `if ops[cnt]<=k: ans+=(suffix_lenght C cnt)`
**Complexity**

- Time complexity:
$$O(n^2)$$

- Space complexity:
$$O(800) \equiv constant$$

_Explanation source: [original post](https://leetcode.com/problems/count-k-reducible-numbers-less-than-n/solutions/7612689/)_

```python
class Solution3352_CountKReducibleNumbersLessThanN_Approach3:
    def countKReducibleNumbers(self, s: str, k: int) -> int:
        mod = int(1e9+7)
        N = len(s)
        print(N)
        dp = {}
        dp[1] = 0
        for i in range(2,801):
            dp[i] = dp[i.bit_count()]+1
        prefix = 0
        ans = 0
        for i in range(N):
            if s[i]=='1':
                # we make this one zero
                for suffix in range(N-i): # we browse through the suffix length as thats the max 1s we can accomodate
                    if prefix+suffix>0 and dp[prefix+suffix]+1<=k:
                        ans+= comb(N-i-1,suffix)%mod
                prefix+=1
        return ans%mod
```
