[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #822 — Card Flipping Game (Python)

## 📖 Problem Statement

You are given two **0-indexed** integer arrays `fronts` and `backs` of length `n`, where the `i^th` card has the positive integer `fronts[i]` printed on the front and `backs[i]` printed on the back. Initially, each card is placed on a table such that the front number is facing up and the other is facing down. You may flip over any number of cards (possibly zero).

After flipping the cards, an integer is considered **good** if it is facing down on some card and **not** facing up on any card.

Return _the minimum possible good integer after flipping the cards_. If there are no good integers, return `0`.

**Example 1:**
    
    
    **Input:** fronts = [1,2,4,4,7], backs = [1,3,4,1,3]
    **Output:** 2
    **Explanation:**
    If we flip the second card, the face up numbers are [1,3,4,4,7] and the face down are [1,2,4,1,3].
    2 is the minimum good integer as it appears facing down but not facing up.
    It can be shown that 2 is the minimum possible good integer obtainable after flipping some cards.
    

**Example 2:**
    
    
    **Input:** fronts = [1], backs = [1]
    **Output:** 0
    **Explanation:**
    There are no good integers no matter how we flip the cards, so we return 0.
    

**Constraints:**

  * `n == fronts.length == backs.length`
  * `1 <= n <= 1000`
  * `1 <= fronts[i], backs[i] <= 2000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0822_CardFlippingGame_Approach1_test.py`](../../../../../../test/python/arrays/lc_0822_card_flipping_game/Solution0822_CardFlippingGame_Approach1_test.py) · [`Solution0822_CardFlippingGame_Approach2_test.py`](../../../../../../test/python/arrays/lc_0822_card_flipping_game/Solution0822_CardFlippingGame_Approach2_test.py)

### 🐍 Python 1: O(N) time, O(N) space — [`Solution0822_CardFlippingGame_Approach1.py`](./Solution0822_CardFlippingGame_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/card-flipping-game/solutions/8412191/)_

```python
class Solution0822_CardFlippingGame_Approach1:
    def flipgame(self, fronts: List[int], backs: List[int]) -> int:
        ans = 2001
        cant = set()
        for i in range(len(fronts)):
            if fronts[i] == backs[i]:
                cant.add(fronts[i])

        for i in range(len(fronts)):
            if fronts[i] not in cant:
                ans = min(ans,fronts[i])
            if backs[i] not in cant:
                ans = min(ans,backs[i])
        return ans if ans!=2001 else 0









        up = set()
        down = set()
        for i in range(len(fronts)):
            up.add(fronts[i])
            down.add(backs[i])
        minn  = 2001
        for i in up.union(down):
            if i in up and i in down: continue
            minn = min(minn, i)
        return minn if minn!=2001 else 0
```

### 🐍 Python 2: Save — [`Solution0822_CardFlippingGame_Approach2.py`](./Solution0822_CardFlippingGame_Approach2.py)

#### 📝 Explanation

**Intuition**

The solution came when you realize that you can make any number a good number as long as you flip you cards correctly, making any sequential flipping or flipping before checking obsololete as you will risk missing potential good elements

The only scenario where you cannot make a number a good number is when the number in the back and it the front is the same

**Approach**

Find all the cards that falls into the impossible scenario
The remaining card should all be good numbers as long as you flipped it correctly
**Complexity**

- Time complexity:

- Space complexity:

_Explanation source: [original post](https://leetcode.com/problems/card-flipping-game/solutions/7449490/)_

```python
class Solution0822_CardFlippingGame_Approach2:
    def flipgame(self, fronts: List[int], backs: List[int]) -> int:
        invalid = set()
        for i in range(len(fronts)):
            if fronts[i] == backs[i]:
                invalid.add(fronts[i])
        check = []
        k = fronts + backs
        for j in k:
            if j not in invalid:
                check.append(j)
        if len(check) == 0:
            return 0
        return min(check)
```
