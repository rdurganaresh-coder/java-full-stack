[← Back to Binary Search](../../README.md)

# 🧩 #3449 — Maximize the Minimum Game Score (Python)

## 📖 Problem Statement

You are given an array `points` of size `n` and an integer `m`. There is another array `gameScore` of size `n`, where `gameScore[i]` represents the score achieved at the `i^th` game. Initially, `gameScore[i] == 0` for all `i`.

You start at index -1, which is outside the array (before the first position at index 0). You can make **at most** `m` moves. In each move, you can either:

  * Increase the index by 1 and add `points[i]` to `gameScore[i]`.
  * Decrease the index by 1 and add `points[i]` to `gameScore[i]`.



**Note** that the index must always remain within the bounds of the array after the first move.

Return the **maximum possible minimum** value in `gameScore` after **at most** `m` moves.

**Example 1:**

**Input:** points = [2,4], m = 3

**Output:** 4

**Explanation:**

Initially, index `i = -1` and `gameScore = [0, 0]`.

Move | Index | gameScore  
---|---|---  
Increase `i` | 0 | `[2, 0]`  
Increase `i` | 1 | `[2, 4]`  
Decrease `i` | 0 | `[4, 4]`  
  
The minimum value in `gameScore` is 4, and this is the maximum possible minimum among all configurations. Hence, 4 is the output.

**Example 2:**

**Input:** points = [1,2,3], m = 5

**Output:** 2

**Explanation:**

Initially, index `i = -1` and `gameScore = [0, 0, 0]`.

Move | Index | gameScore  
---|---|---  
Increase `i` | 0 | `[1, 0, 0]`  
Increase `i` | 1 | `[1, 2, 0]`  
Decrease `i` | 0 | `[2, 2, 0]`  
Increase `i` | 1 | `[2, 4, 0]`  
Increase `i` | 2 | `[2, 4, 3]`  
  
The minimum value in `gameScore` is 2, and this is the maximum possible minimum among all configurations. Hence, 2 is the output.

**Constraints:**

  * `2 <= n == points.length <= 5 * 10^4`
  * `1 <= points[i] <= 10^6`
  * `1 <= m <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3449_MaximizeTheMinimumGameScore_Approach1_test.py`](../../../../../../test/python/binary_search/lc_3449_maximize_the_minimum_game_score/Solution3449_MaximizeTheMinimumGameScore_Approach1_test.py) · [`Solution3449_MaximizeTheMinimumGameScore_Approach2_test.py`](../../../../../../test/python/binary_search/lc_3449_maximize_the_minimum_game_score/Solution3449_MaximizeTheMinimumGameScore_Approach2_test.py) · [`Solution3449_MaximizeTheMinimumGameScore_Approach3_test.py`](../../../../../../test/python/binary_search/lc_3449_maximize_the_minimum_game_score/Solution3449_MaximizeTheMinimumGameScore_Approach3_test.py)

### 🐍 Python 1: [Python] Binary Search — [`Solution3449_MaximizeTheMinimumGameScore_Approach1.py`](./Solution3449_MaximizeTheMinimumGameScore_Approach1.py)

#### 📝 Explanation

Binary search for the answer.  You have some `req[]` representing how many times you need to visit each cell `i`.  Notice you need to visit every cell at least once.

Now consider at some time you are standing to the left of index `i`.  You want to visit cell `i` `req[i]` times, so you enter (1) and then go to i+1 and back another `req[i] - 1` times.  After this, the next cell is visited `req[i] - 1` times (if it doesn't exist, it doesn't affect the answer.)  So `req[i + 1]` is decremented by `req[i] - 1`.  We can show that this greedy approach works as walking away doesn't help.

_Explanation source: [original post](https://leetcode.com/problems/maximize-the-minimum-game-score/solutions/6396437/)_

```python
class Solution3449_MaximizeTheMinimumGameScore_Approach1:
    def maxScore(self, A: List[int], M: int) -> int:
        N = len(A)

        def possible(bound):
            req = [(bound + x - 1) // x for x in A]
            steps = 0
            for i, x in enumerate(req):
                if x:
                    steps += 2 * x - 1
                    if i + 1 < N:
                        req[i + 1] = max(0, req[i + 1] - (req[i] - 1))
                elif i < N - 1:
                    steps += 1
            return steps <= M

        lo, hi = 0, int(10**6 * M / N) + 1
        while lo < hi:
            mi = lo + hi + 1 >> 1
            if possible(mi):
                lo = mi
            else:
                hi = mi - 1
        return lo
```

### 🐍 Python 2: Python - Binary search — [`Solution3449_MaximizeTheMinimumGameScore_Approach2.py`](./Solution3449_MaximizeTheMinimumGameScore_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Guess and check

**Approach**

<!-- Describe your approach to solving the problem. -->
How do we know if a guess is possible? Try to set every score >= to your guess. In order to increase your score, you must move to the next index and back. You could also move to the previous index and back but that's wasteful if you already settled the previous index.

**Complexity**

- Time complexity:
- O(nlog(m * min(points))) ~ (O(nlog(n))) ish
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximize-the-minimum-game-score/solutions/6396090/)_

```python
class Solution3449_MaximizeTheMinimumGameScore_Approach2:
    def maxScore(self, points: List[int], m: int) -> int:

        def possible(count, m):
            score = points[0]
            m -= 1
            # print(count)
            for i in range(len(points)):
                nextScore = 0
                if score < count:
                    diff = count - score
                    moves = math.ceil(diff / points[i])
                    if m - (2 * moves) < 0:
                        return False
                    m -= 2 * moves
                    if i + 1 < len(points):
                        nextScore += points[i + 1] * moves
                    # print(scores, count, m)

                if i + 1 < len(points):
                    if m <= 0 and nextScore < count:
                        return False
                    m -= 1
                    nextScore += points[i + 1]
                score = nextScore
            return True


        if m < len(points):
            return 0
        low = 0
        high = min(points) * m
        # print(low, high)
        while low < high:
            middle = (low + high + 1) // 2
            if possible(middle, m):
                low = middle
            else:
                high = middle - 1
        return low
```

### 🐍 Python 3: Easy Python Solution || Simple Explanation Given || — [`Solution3449_MaximizeTheMinimumGameScore_Approach3.py`](./Solution3449_MaximizeTheMinimumGameScore_Approach3.py)

#### 📝 Explanation

**Intuition**

The code uses binary search to find the highest minimum game score achievable with at most m moves.

For each candidate score, the helper function simulates moving through the points array, "boosting" the score when needed by spending extra moves.

It returns the maximum candidate score for which the simulation confirms that every game index can reach that score under the move constraints.<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

**Approach in 7 Steps** 🚀**

1️⃣ **Initialize Variables** 📌 – Define "low = 0" and "high = min(points) * m", setting the binary search range for the maximum achievable minimum score.

2️⃣ **Binary Search Begins** 🔍 – Use a binary search loop to find the highest possible score that can be maintained across the array.

3️⃣ **Simulate the Game** 🎮 – For each mid-score candidate, the "possible()" function checks whether the score can be achieved with at most "m" moves.

4️⃣ **Iterate Through Points** 🔄 – Traverse "points[]", trying to maintain the candidate score while tracking how many moves are needed.

5️⃣ **Boost Scores If Needed** ⚡ – If the score at an index is too low, calculate the number of moves needed to boost it and adjust remaining moves accordingly.

6️⃣ **Early Termination Check** 🚨 – If at any point the remaining moves are insufficient, return "False" to indicate the candidate score is unachievable.

7️⃣ **Update Search Range & Return Answer** ✅ – If the score is possible, increase "low"; otherwise, decrease "high". The final "low" value is the answer.

This **efficiently finds the highest achievable minimum score using binary search + simulation**! 🚀🔥<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
 O(n log m) (Binary search + simulation)<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
O(1) (Constant extra space)<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximize-the-minimum-game-score/solutions/6396140/)_

```python
class Solution3449_MaximizeTheMinimumGameScore_Approach3:
    def maxScore(self, points: List[int], m: int) -> int:
        n = len(points)
        pts = points  # local alias to reduce attribute lookup overhead
        if m < n:
            return 0

        def possible(count, moves):
            score = pts[0]
            moves -= 1  # first move used to get to index 0
            # Iterate over each index
            for i in range(n):
                nextScore = 0
                # If current score is too low, perform extra oscillations.
                if score < count:
                    diff = count - score
                    # Replace math.ceil(diff / pts[i]) with integer math.
                    required_moves = (diff + pts[i] - 1) // pts[i]
                    if moves < 2 * required_moves:
                        return False
                    moves -= 2 * required_moves
                    if i + 1 < n:
                        nextScore += pts[i + 1] * required_moves
                if i + 1 < n:
                    # If no moves remain and nextScore is too low, fail early.
                    if moves <= 0 and nextScore < count:
                        return False
                    moves -= 1  # cost for moving forward
                    nextScore += pts[i + 1]
                score = nextScore
            return True

        low, high = 0, min(pts) * m
        while low < high:
            mid = (low + high + 1) // 2
            if possible(mid, m):
                low = mid
            else:
                high = mid - 1
        return low
```
