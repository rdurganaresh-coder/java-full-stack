[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2260 — Minimum Consecutive Cards to Pick Up (Python)

## 📖 Problem Statement

You are given an integer array `cards` where `cards[i]` represents the **value** of the `i^th` card. A pair of cards are **matching** if the cards have the **same** value.

Return _the**minimum** number of **consecutive** cards you have to pick up to have a pair of **matching** cards among the picked cards._ If it is impossible to have matching cards, return `-1`.

**Example 1:**
    
    
    **Input:** cards = [3,4,2,3,4,7]
    **Output:** 4
    **Explanation:** We can pick up the cards [3,4,2,3] which contain a matching pair of cards with value 3. Note that picking up the cards [4,2,3,4] is also optimal.
    

**Example 2:**
    
    
    **Input:** cards = [1,0,5,3]
    **Output:** -1
    **Explanation:** There is no way to pick up a set of consecutive cards that contain a pair of matching cards.
    

**Constraints:**

  * `1 <= cards.length <= 10^5`
  * `0 <= cards[i] <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2260_MinimumConsecutiveCardsToPickUp_test.py`](../../../../../../test/python/two_pointers/lc_2260_minimum_consecutive_cards_to_pick_up/Solution2260_MinimumConsecutiveCardsToPickUp_test.py)

### 🐍 Python 1: Simple Python Solution (HashMap) — [`Solution2260_MinimumConsecutiveCardsToPickUp.py`](./Solution2260_MinimumConsecutiveCardsToPickUp.py)

#### 📝 Explanation

**Intuition**

Very simple - this problem reduces to finding the minimum distance between two equal elements in the array.

**Approach**

We scan the array once while remembering the most recent index where each value appeared.

For each index i:

- If we have seen cards[i] before at index j, then the subarray length containing both copies is i - j + 1.
- We update: res = min(res, i - j + 1)

Update the last seen index of cards[i] to i.

A hashmap stores:
value → most recent index.

Why always overwrite the index?
Because using the closest previous occurrence always yields the smallest future distance.

Example:

cards = [1, 3, 4, 3, 3, 5]

- First 3 at index 1 → store 3:1
- Next 3 at index 3 → window = 3 - 1 + 1 = 3, update 3:3
- Next 3 at index 4 → window = 4 - 3 + 1 = 2 (better answer)

If we didn’t update the index, we would miss the optimal window.

**Complexity**

- Time complexity:
O(n), because of one pass through the array.

- Space complexity:
O(n), because our hashmap could store all n elements in our array if no matching elements are found.

_Explanation source: [original post](https://leetcode.com/problems/minimum-consecutive-cards-to-pick-up/solutions/7457166/)_

```python
class Solution2260_MinimumConsecutiveCardsToPickUp:
    def minimumCardPickup(self, cards: List[int]) -> int:
        m = defaultdict(int)
        res = float("inf")

        for r in range(len(cards)):
            if cards[r] in m:
                res = min(res, r - m[cards[r]] + 1)

            m[cards[r]] = r

        return res if res != float("inf") else -1
```
