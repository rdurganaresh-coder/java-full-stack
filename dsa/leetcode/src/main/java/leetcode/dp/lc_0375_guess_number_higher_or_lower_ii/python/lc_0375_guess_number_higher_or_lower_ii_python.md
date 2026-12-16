[← Back to Dynamic Programming](../../README.md)

# 🧩 #375 — Guess Number Higher or Lower II (Python)

## 📖 Problem Statement

We are playing the Guessing Game. The game will work as follows:

  1. I pick a number between `1` and `n`.
  2. You guess a number.
  3. If you guess the right number, **you win the game**.
  4. If you guess the wrong number, then I will tell you whether the number I picked is **higher or lower** , and you will continue guessing.
  5. Every time you guess a wrong number `x`, you will pay `x` dollars. If you run out of money, **you lose the game**.



Given a particular `n`, return  _the minimum amount of money you need to**guarantee a win regardless of what number I pick**_.

**Example 1:**

![](../java/images/lc_0375_guess_number_higher_or_lower_ii_img1.png)
    
    
    **Input:** n = 10
    **Output:** 16
    **Explanation:** The winning strategy is as follows:
    - The range is [1,10]. Guess 7.
        - If this is my number, your total is $0. Otherwise, you pay $7.
        - If my number is higher, the range is [8,10]. Guess 9.
            - If this is my number, your total is $7. Otherwise, you pay $9.
            - If my number is higher, it must be 10. Guess 10. Your total is $7 + $9 = $16.
            - If my number is lower, it must be 8. Guess 8. Your total is $7 + $9 = $16.
        - If my number is lower, the range is [1,6]. Guess 3.
            - If this is my number, your total is $7. Otherwise, you pay $3.
            - If my number is higher, the range is [4,6]. Guess 5.
                - If this is my number, your total is $7 + $3 = $10. Otherwise, you pay $5.
                - If my number is higher, it must be 6. Guess 6. Your total is $7 + $3 + $5 = $15.
                - If my number is lower, it must be 4. Guess 4. Your total is $7 + $3 + $5 = $15.
            - If my number is lower, the range is [1,2]. Guess 1.
                - If this is my number, your total is $7 + $3 = $10. Otherwise, you pay $1.
                - If my number is higher, it must be 2. Guess 2. Your total is $7 + $3 + $1 = $11.
    The worst case in all these scenarios is that you pay $16. Hence, you only need $16 to guarantee a win.
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** 0
    **Explanation:** There is only one possible number, so you can guess 1 and not have to pay anything.
    

**Example 3:**
    
    
    **Input:** n = 2
    **Output:** 1
    **Explanation:** There are two possible numbers, 1 and 2.
    - Guess 1.
        - If this is my number, your total is $0. Otherwise, you pay $1.
        - If my number is higher, it must be 2. Guess 2. Your total is $1.
    The worst case is that you pay $1.
    

**Constraints:**

  * `1 <= n <= 200`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0375_GuessNumberHigherOrLowerIi_test.py`](../../../../../../test/python/dp/lc_0375_guess_number_higher_or_lower_ii/Solution0375_GuessNumberHigherOrLowerIi_test.py)

### 🐍 Python 1: Python3 || dp, binSearch w/ explanation || T/S: 89% / 41% — [`Solution0375_GuessNumberHigherOrLowerIi.py`](./Solution0375_GuessNumberHigherOrLowerIi.py)

#### 📝 Explanation

For an interval `[l,r]`, we choose a num, which if incorrect still allows us to know whether the secret is in either `[l,num-1]` or `[num+1,r]`. So, the worst-case (w-c) cost is num + max(w-c cost in`[l,num-1]`, w-c cost in `[num+1,r])`. We do this by recursion and binary search, starting with`[1,n]`.

[https://leetcode.com/problems/guess-number-higher-or-lower-ii/submissions/1270630830/](https://leetcode.com/problems/guess-number-higher-or-lower-ii/submissions/1270630830/)

I could be wrong, but I think that time complexity is ~*O*(*N*^2)~  *O*(*N*^3) and space complexity is *O*(*N*^2), in which *N* ~ `n`.

_Explanation source: [original post](https://leetcode.com/problems/guess-number-higher-or-lower-ii/solutions/3004954/)_

```python
class Solution0375_GuessNumberHigherOrLowerIi:
    def getMoneyAmount(self, n):

        @lru_cache(None)              # <-- we cache function results to avoid recomputing them
        def dp(l = 1, r = n)-> int:
            if r-l < 1: return 0      # <-- base case for the recursion; one number in [l,r]       
            ans = 1000                # <-- the answer for n = 200 is 952

            for choice in range((l+r)//2,r):
                ans = min(ans,choice+max(dp(l,choice-1),dp(choice+1,r)))

            return ans

        return dp()
```
