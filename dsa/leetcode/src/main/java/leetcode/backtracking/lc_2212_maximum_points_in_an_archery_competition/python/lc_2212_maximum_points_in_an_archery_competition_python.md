[← Back to Backtracking](../../README.md)

# 🧩 #2212 — Maximum Points in an Archery Competition (Python)

## 📖 Problem Statement

Alice and Bob are opponents in an archery competition. The competition has set the following rules:

  1. Alice first shoots `numArrows` arrows and then Bob shoots `numArrows` arrows.
  2. The points are then calculated as follows: 
     1. The target has integer scoring sections ranging from `0` to `11` **inclusive**.
     2. For **each** section of the target with score `k` (in between `0` to `11`), say Alice and Bob have shot `a_k` and `b_k` arrows on that section respectively. If `a_k >= b_k`, then Alice takes `k` points. If `a_k < b_k`, then Bob takes `k` points.
     3. However, if `a_k == b_k == 0`, then **nobody** takes `k` points.


  * For example, if Alice and Bob both shot `2` arrows on the section with score `11`, then Alice takes `11` points. On the other hand, if Alice shot `0` arrows on the section with score `11` and Bob shot `2` arrows on that same section, then Bob takes `11` points.




You are given the integer `numArrows` and an integer array `aliceArrows` of size `12`, which represents the number of arrows Alice shot on each scoring section from `0` to `11`. Now, Bob wants to **maximize** the total number of points he can obtain.

Return _the array_`bobArrows` _which represents the number of arrows Bob shot on**each** scoring section from _`0` _to_`11`. The sum of the values in `bobArrows` should equal `numArrows`.

If there are multiple ways for Bob to earn the maximum total points, return **any** one of them.

**Example 1:**

![](../java/images/lc_2212_maximum_points_in_an_archery_competition_img1.jpg)
    
    
    **Input:** numArrows = 9, aliceArrows = [1,1,0,1,0,0,2,1,0,1,2,0]
    **Output:** [0,0,0,0,1,1,0,0,1,2,3,1]
    **Explanation:** The table above shows how the competition is scored. 
    Bob earns a total point of 4 + 5 + 8 + 9 + 10 + 11 = 47.
    It can be shown that Bob cannot obtain a score higher than 47 points.
    

**Example 2:**

![](../java/images/lc_2212_maximum_points_in_an_archery_competition_img2.jpg)
    
    
    **Input:** numArrows = 3, aliceArrows = [0,0,1,0,0,0,0,0,0,0,0,2]
    **Output:** [0,0,0,0,0,0,0,0,1,1,1,0]
    **Explanation:** The table above shows how the competition is scored.
    Bob earns a total point of 8 + 9 + 10 = 27.
    It can be shown that Bob cannot obtain a score higher than 27 points.
    

**Constraints:**

  * `1 <= numArrows <= 10^5`
  * `aliceArrows.length == bobArrows.length == 12`
  * `0 <= aliceArrows[i], bobArrows[i] <= numArrows`
  * `sum(aliceArrows[i]) == numArrows`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2212_MaximumPointsInAnArcheryCompetition_Approach1_test.py`](../../../../../../test/python/backtracking/lc_2212_maximum_points_in_an_archery_competition/Solution2212_MaximumPointsInAnArcheryCompetition_Approach1_test.py) · [`Solution2212_MaximumPointsInAnArcheryCompetition_Approach2_test.py`](../../../../../../test/python/backtracking/lc_2212_maximum_points_in_an_archery_competition/Solution2212_MaximumPointsInAnArcheryCompetition_Approach2_test.py)

### 🐍 Python 1: maximum-points-in-an-archery-competition.py -Python3🐍 — [`Solution2212_MaximumPointsInAnArcheryCompetition_Approach1.py`](./Solution2212_MaximumPointsInAnArcheryCompetition_Approach1.py)

#### 📝 Explanation

**Intuition**

Bob wants to maximize his total score by choosing which scoring sections to win. To win section `i`, Bob needs to shoot `aliceArrows[i] + 1` arrows and gains `i` points.

Since there are only a small number of scoring sections, we can use **recursion / backtracking** to explore every possible combination:
- Skip the current section.
- Win the current section if Bob has enough arrows.

At the end of the recursion, any remaining arrows can be placed in section `0`, since this does not increase the score but ensures that all arrows are used.

**Approach**

1. Initialize `maxScore` to keep track of Bob's highest score and `res` to store the corresponding arrow distribution.
2. Define a recursive function `recur(i, numArrows, score, path)`:
   - `i` represents the current scoring section.
   - `numArrows` represents the remaining arrows.
   - `score` represents Bob's current score.
   - `path` stores Bob's current arrow distribution.
3. For every section, consider two choices:
   - **Not pick:** Skip the current section and move to the next one.
   - **Pick:** If Bob has enough arrows, shoot `aliceArrows[i] + 1` arrows and add `i` to the score.
4. When all sections have been processed:
   - If the current score is better than `maxScore`, update the answer.
   - Add any remaining arrows to section `0`, ensuring all arrows are used.
5. Return the arrow distribution that produces the maximum score.

**Complexity**

- **Time complexity:** `O(2^n)`
  - Each of the `n` scoring sections has two possible choices: pick or skip.
  - Therefore, the recursion explores up to `2^n` combinations.

- **Space complexity:** `O(n^2)`
  - The recursion depth is `O(n)`, while creating `path + [value]` at every recursion level involves copying the current path, resulting in `O(n^2)` total auxiliary space in the worst case.

_Explanation source: [original post](https://leetcode.com/problems/maximum-points-in-an-archery-competition/solutions/8422754/)_

```python
class Solution2212_MaximumPointsInAnArcheryCompetition_Approach1:
    def maximumBobPoints(
        self,
        numArrows: int,
        aliceArrows: List[int]
    ) -> List[int]:

        maxScore = 0
        res = [0] * len(aliceArrows)

        def recur(i, numArrows, score, path):
            nonlocal maxScore, res

            # All scoring sections have been processed
            if i >= len(aliceArrows):
                if score > maxScore:
                    if numArrows > 0:
                        path[0] += numArrows

                    res = path
                    maxScore = score

                return score

            # Option 1: Skip this section
            notPick = recur(
                i + 1,
                numArrows,
                score,
                path + [0]
            )

            pick = 0

            # Option 2: Win this section
            arrows_needed = aliceArrows[i] + 1

            if numArrows - arrows_needed >= 0:
                pick = recur(
                    i + 1,
                    numArrows - arrows_needed,
                    score + i,
                    path + [arrows_needed]
                )

            return max(pick, notPick)

        recur(0, numArrows, 0, [])

        return res
```

### 🐍 Python 2: Dynamic Programming Top-Down — [`Solution2212_MaximumPointsInAnArcheryCompetition_Approach2.py`](./Solution2212_MaximumPointsInAnArcheryCompetition_Approach2.py)

```python
class Solution2212_MaximumPointsInAnArcheryCompetition_Approach2:
    def maximumBobPoints(self, numArrows: int, aliceArrows: List[int]) -> List[int]:

        maxScore = 0
        maxArrows = []

        @cache
        def dfs(index, budget):
            if index == 12:
                return 0

            if budget == 0:
                return 0

            arrows = aliceArrows[index] + 1

            take = 0 if budget < arrows else ((1 << index) | dfs(index+1, budget - arrows))
            skip = dfs(index+1, budget)

            tscore, sscore = 0, 0

            for i in range(11, index - 1, -1):
                if ((1 << i) & take) != 0:
                    tscore += i
                if ((1 << i) & skip) != 0:
                    sscore += i

            if sscore >= tscore:
                return skip

            return take

        mxScore = dfs(0, numArrows)
        output = [0] * 12

        for i in range(12):
            if ((1 << i) & mxScore) != 0:
                output[i] = aliceArrows[i] + 1
                numArrows -= output[i]

        output[0] += numArrows

        return output
```
