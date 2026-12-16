[← Back to Dynamic Programming](../../README.md)

# 🧩 #837 — New 21 Game (Python)

## 📖 Problem Statement

Alice plays the following game, loosely based on the card game **"21"**.

Alice starts with `0` points and draws numbers while she has less than `k` points. During each draw, she gains an integer number of points randomly from the range `[1, maxPts]`, where `maxPts` is an integer. Each draw is independent and the outcomes have equal probabilities.

Alice stops drawing numbers when she gets `k` **or more points**.

Return the probability that Alice has `n` or fewer points.

Answers within `10^-5` of the actual answer are considered accepted.

**Example 1:**
    
    
    **Input:** n = 10, k = 1, maxPts = 10
    **Output:** 1.00000
    **Explanation:** Alice gets a single card, then stops.
    

**Example 2:**
    
    
    **Input:** n = 6, k = 1, maxPts = 10
    **Output:** 0.60000
    **Explanation:** Alice gets a single card, then stops.
    In 6 out of 10 possibilities, she is at or below 6 points.
    

**Example 3:**
    
    
    **Input:** n = 21, k = 17, maxPts = 10
    **Output:** 0.73278
    

**Constraints:**

  * `0 <= k <= n <= 10^4`
  * `1 <= maxPts <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0837_New21Game_Approach1_test.py`](../../../../../../test/python/dp/lc_0837_new_21_game/Solution0837_New21Game_Approach1_test.py) · [`Solution0837_New21Game_Approach2_test.py`](../../../../../../test/python/dp/lc_0837_new_21_game/Solution0837_New21Game_Approach2_test.py) · [`Solution0837_New21Game_Approach3_test.py`](../../../../../../test/python/dp/lc_0837_new_21_game/Solution0837_New21Game_Approach3_test.py)

### 🐍 Python 1: New 21 Game | 100% Beat | Most Efficient | Java | C++ | Python | C | C# | Go | JavaScript | TyScript — [`Solution0837_New21Game_Approach1.py`](./Solution0837_New21Game_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- The problem is about calculating the probability that Alice ends up with a score of at most N when she keeps drawing numbers between 1 and maxPts until her score reaches at least K. At first glance, this looks similar to dynamic programming on probabilities because the outcome of each draw depends on the results of previous draws. The key idea is that the probability of reaching a score i can be derived from the probabilities of reaching earlier scores within a sliding window of size maxPts.
- Instead of recalculating probabilities for each range repeatedly, we maintain a running sum of the last maxPts probabilities, which allows us to update efficiently. This way, we can build probabilities step by step and finally add up the ones that represent valid outcomes (scores between K and N).
**Approach**

<!-- Describe your approach to solving the problem. -->
- We use dynamic programming with a sliding window to efficiently calculate probabilities. Let dp[i] represent the probability of reaching exactly i points. Initially, dp[0] = 1 since Alice always starts with 0 points. For every next score i, its probability comes from all possible scores that could have led to it in one draw, i.e., dp[i] = (dp[i-1] + dp[i-2] + ... + dp[i-maxPts]) / maxPts. Directly computing this sum would be too slow, so we maintain a running total called windowSum, which keeps track of the last maxPts probabilities.

At each step:

- We compute prob = windowSum / maxPts as the probability for i.

- If i < K, Alice can still draw more, so we add this probability into windowSum.

- If i >= K, Alice stops drawing, so we add this probability to the final result.

- To maintain the window size, if i >= maxPts, we remove the oldest probability from windowSum.

By repeating this process up to N, we efficiently compute the result without recalculating large sums repeatedly.
**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(maxPts)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/new-21-game/solutions/7090539/)_

```python
class Solution0837_New21Game_Approach1:
    def new21Game(self, n: int, k: int, maxPts: int) -> float:
        if k == 0 or n >= k - 1 + maxPts:
            return 1.0

        dp = [0.0] * maxPts
        dp[0] = 1.0

        window_sum = 1.0
        result = 0.0

        for i in range(1, n + 1):
            prob = window_sum / maxPts

            if i < k:
                window_sum += prob
            else:
                result += prob

            if i >= maxPts:
                window_sum -= dp[i % maxPts]

            dp[i % maxPts] = prob

        return result
```

### 🐍 Python 2: Sliding window of fixed size+DP||beats 100% — [`Solution0837_New21Game_Approach2.py`](./Solution0837_New21Game_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
DP+ sliding window of fixed window size maxPts.
Since the window size is fixed, it can use a single loop.
The key equation which comes from the conditional probability
$$
dp[r]=\frac{1}{maxPts}\sum_{j=l+1}^{r-1}dp[j]\times(if\ j<k) \quad
$$
where $ l=r-maxPts\geq 0$, dp[r]=0 if r<0 & dp[0]=1
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Deal with the edge cases `k==0`, `n>=k+maxPts-1` to return 1
2. declare vector `dp(n+1, 0)` & set `dp[0]=1` where `dp[i]` denotes the prob of obtaining point `i`
3. let `wsum=1` denote the window sum & `prob` denote the probablity
4. Proceed the sliding window with pointers `l=0, r=1` moving `r` as follows

5. return `prob`
6. a variant for dp by using C-array is added.
7. add a python code
**Example**

For better understanding of this problem. It is useful to know:
When n = 21, k = 17, and maxPts = 10, use the dynamic programming approach to calculate the value of dp[21]
dp[0] = 1, indicating that Alice's initial score is 0.
dp[1] = 1/maxPts = 1/10 = 0.1, because when the current score is 1, there is only one possible way to draw a number, which is to gain 1 point.
Initialize other dp[i] (2 <= i <= 21) to 0.
Start calculating the values of dp[i]:
For i = 2:
dp[2] = (dp[1] + dp[0]) / maxPts = (0.1 + 1) / 10 = 0.11.
For i = 3:
dp[3] = (dp[2] + dp[1] + dp[0]) / maxPts = (0.11 + 0.1 + 1) / 10 = 0.221.
.......

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(n)$
**Code||both C++ 0ms**

_Explanation source: [original post](https://leetcode.com/problems/new-21-game/solutions/7090638/)_

```python
class Solution0837_New21Game_Approach2:
    def new21Game(self, n: int, k: int, maxPts: int) -> float:
        if k==0 or n>=k+maxPts-1: return 1.0
        dp=[0.0]*(n+1)
        dp[0]=1
        wsum, prob, l=1.0, 0.0, 0
        for r in range(1, n+1):
            dp[r]=wsum/maxPts
            if r<k:
                wsum+=dp[r]
            else:
                prob+=dp[r]
            if r>=maxPts:
                wsum-=dp[l]
                l+=1
        return prob
```

### 🐍 Python 3: Youtube Video Solution Attached Solution Of The Day — [`Solution0837_New21Game_Approach3.py`](./Solution0837_New21Game_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/new-21-game/solutions/7090747/)_

```python
class Solution0837_New21Game_Approach3:
    def new21Game(self, n: int, k: int, maxPts: int) -> float:
        if k == 0 or n >= k - 1 + maxPts:
            return 1.0
        dp = [0.0] * (n + 1)
        dp[0] = 1.0
        window_sum, probability = 1.0, 0.0
        for i in range(1, n + 1):
            dp[i] = window_sum / maxPts
            if i < k:
                window_sum += dp[i]
            else:
                probability += dp[i]
            if i >= maxPts:
                window_sum -= dp[i - maxPts]
        return probability
```
