[← Back to Dynamic Programming](../../README.md)

# 🧩 #2266 — Count Number of Texts (Python)

## 📖 Problem Statement

Alice is texting Bob using her phone. The **mapping** of digits to letters is shown in the figure below.

![](../java/images/lc_2266_count_number_of_texts_img1.png)

In order to **add** a letter, Alice has to **press** the key of the corresponding digit `i` times, where `i` is the position of the letter in the key.

  * For example, to add the letter `'s'`, Alice has to press `'7'` four times. Similarly, to add the letter `'k'`, Alice has to press `'5'` twice.
  * Note that the digits `'0'` and `'1'` do not map to any letters, so Alice **does not** use them.



However, due to an error in transmission, Bob did not receive Alice's text message but received a **string of pressed keys** instead.

  * For example, when Alice sent the message `"bob"`, Bob received the string `"2266622"`.



Given a string `pressedKeys` representing the string received by Bob, return _the**total number of possible text messages** Alice could have sent_.

Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** pressedKeys = "22233"
    **Output:** 8
    **Explanation:**
    The possible text messages Alice could have sent are:
    "aaadd", "abdd", "badd", "cdd", "aaae", "abe", "bae", and "ce".
    Since there are 8 possible messages, we return 8.
    

**Example 2:**
    
    
    **Input:** pressedKeys = "222222222222222222222222222222222222"
    **Output:** 82876089
    **Explanation:**
    There are 2082876103 possible text messages Alice could have sent.
    Since we need to return the answer modulo 10^9 + 7, we return 2082876103 % (10^9 + 7) = 82876089.
    

**Constraints:**

  * `1 <= pressedKeys.length <= 10^5`
  * `pressedKeys` only consists of digits from `'2'` \- `'9'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2266_CountNumberOfTexts_Approach1_test.py`](../../../../../../test/python/dp/lc_2266_count_number_of_texts/Solution2266_CountNumberOfTexts_Approach1_test.py) · [`Solution2266_CountNumberOfTexts_Approach2_test.py`](../../../../../../test/python/dp/lc_2266_count_number_of_texts/Solution2266_CountNumberOfTexts_Approach2_test.py) · [`Solution2266_CountNumberOfTexts_Approach3_test.py`](../../../../../../test/python/dp/lc_2266_count_number_of_texts/Solution2266_CountNumberOfTexts_Approach3_test.py)

### 🐍 Python 1: ⭐O(1) Space - No DP - Simple Intuition || ✅O(n) TC — [`Solution2266_CountNumberOfTexts_Approach1.py`](./Solution2266_CountNumberOfTexts_Approach1.py)

#### 📝 Explanation

**Intuition**

We can select a group of 1, 2 or 3 (or 4 for keys '7' and '9') keys to act as one.

Let `dp` store the total ways upto index `i`.

**Key Observation:**
Irrespective of input array size, we always have to look into these indices of `dp`:
- 1 digit group: `dp[i-1]`
- 2 digit group: `dp[i-2]`
- 3 digit group: `dp[i-3]`
- 4 digit group: `dp[i-4]`

So instead, we can maintain 4 variables (I named them `dp0`,`dp1`,`dp2`,`dp3`), instead of a total array.

Given the max size of `pressedKeys` be 10^5, this saves a lot memory.

**Complexity**

- Time complexity: $$O(n)$$
- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/count-number-of-texts/solutions/7343911/)_

```python
class Solution2266_CountNumberOfTexts_Approach1:
    def countTexts(self, pressedKeys: str) -> int:
        n = len(pressedKeys)
        lastNum, lastIndex = -1, -1
        MOD = 10**9+7

        dp0,dp1,dp2,dp3 = 0,0,0,0
        ans, ways = 1, 1

        for i in range(n):
            dig = int(pressedKeys[i])

            if lastNum != dig:
                lastNum = dig
                lastIndex = i
                dp0,dp1,dp2,dp3 = 1,0,0,0
                ans = (ans * (ways % MOD)) % MOD
                ways = 0

            # consider 1 digit
            ways = dp0

            diff = i - lastIndex
            if diff > 0:
                # consider 2 digit
                ways = (ways + dp1) % MOD                       
                # consider 3 digit
                if diff >= 2: 
                    ways = (ways + dp2) % MOD
                # consider 4 digit         
                if (dig == 7 or dig == 9) and diff >= 3: 
                    ways = (ways + dp3) % MOD         

            dp3,dp2,dp1,dp0 = dp2,dp1,dp0,ways


        ans = (ans * (ways % MOD)) % MOD
        return ans
```

### 🐍 Python 2: Knapsack-Like Recursion -- Beginner Friendly 🔥 — [`Solution2266_CountNumberOfTexts_Approach2.py`](./Solution2266_CountNumberOfTexts_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
There are a family of problems that all use that 'pick/don't pick' template. House robber is the most famous. We can think of this problem in the same way, where we either continue the letter-chain ('take' the number), or start a fresh letter ('skip' the number). The only 'gotcha' is handling the limit of presses (since we can only press at most 3/4 times).

For the knapsack to work, we therefore need to track the current index we're at, and the number of consecutive presses. Since the latter is at most 4, and the former is at most $N$, we can get the solution in $O(N)$, if we memoise.

**Approach**

<!-- Describe your approach to solving the problem. -->
DP is pretty much always better, but I always prefer a recursive solution, since I find it a lot more intuitive and readable.

As I said above, we can model this problem as a knapsack 'take/skip' problem, and just keep track of the number of consecutive letters we've taken.

If the current number is the same as the next, then we can take it (so long as we're within the limit of consecutive characters). We can also always skip it (i.e., start a new letter).

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(N)$ - we check every index once, for up to 4 consecutive numbers, giving $O(4*N)=O(N)$

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(N)$$ - we cache all of the above values

_Explanation source: [original post](https://leetcode.com/problems/count-number-of-texts/solutions/6925297/)_

```python
class Solution2266_CountNumberOfTexts_Approach2:
    def countTexts(self, A: str) -> int:
        MOD = 10 ** 9 + 7

        # index (idx) and consecutive count (csc)
        @cache
        def dfs(idx, csc):
            # an empty string would have 1 solution
            if idx == len(A):
                return 1
            # start a new letter by resetting the count
            ans = dfs(idx+1, 1)

            # make sure more numbers are left (and they match)
            if idx + 1 < len(A) and A[idx + 1] == A[idx]:
                csc_cap = 4 if A[idx] in "79" else 3
                # check that we haven't taken more than 3/4 in a row
                if csc < csc_cap:
                    ans += dfs(idx+1, csc + 1)

            return ans % MOD

        return dfs(0, 1) % MOD
```

### 🐍 Python 3: python solution — [`Solution2266_CountNumberOfTexts_Approach3.py`](./Solution2266_CountNumberOfTexts_Approach3.py)

```python
class Solution2266_CountNumberOfTexts_Approach3:
    def countTexts(self, pressed: str) -> int:
        mod = 10**9 + 7

        keys = defaultdict(int)
        for i in range(2, 10):
            keys[str(i)] = 3
        keys['7'] = keys['9'] = 4

        def F(length: int, opts: int) -> int:
            from functools import lru_cache
            @lru_cache(None)
            def dfs(i: int) -> int:
                if i > length:
                    return 0
                if i == length:
                    return 1
                res = 0
                for j in range(1, opts + 1):
                    res += dfs(i + j)
                    res %= mod
                return res
            return dfs(0)

        res = 1
        pressed += '#'
        length = 1
        for i in range(1, len(pressed)):
            c = pressed[i]
            if c != pressed[i - 1]:
                res *= F(length, keys[pressed[i - 1]])
                res %= mod
                length = 1
            else:
                length += 1

        return res
```
