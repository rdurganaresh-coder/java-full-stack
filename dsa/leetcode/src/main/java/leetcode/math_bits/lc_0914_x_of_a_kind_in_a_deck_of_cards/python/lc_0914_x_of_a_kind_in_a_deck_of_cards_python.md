[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #914 — X of a Kind in a Deck of Cards (Python)

## 📖 Problem Statement

You are given an integer array `deck` where `deck[i]` represents the number written on the `i^th` card.

Partition the cards into **one or more groups** such that:

  * Each group has **exactly** `x` cards where `x > 1`, and
  * All the cards in one group have the same integer written on them.



Return `true` _if such partition is possible, or_`false` _otherwise_.

**Example 1:**
    
    
    **Input:** deck = [1,2,3,4,4,3,2,1]
    **Output:** true
    **Explanation** : Possible partition [1,1],[2,2],[3,3],[4,4].
    

**Example 2:**
    
    
    **Input:** deck = [1,1,1,2,2,2,3,3]
    **Output:** false
    **Explanation** : No possible partition.
    

**Constraints:**

  * `1 <= deck.length <= 10^4`
  * `0 <= deck[i] < 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0914_XOfAKindInADeckOfCards_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0914_x_of_a_kind_in_a_deck_of_cards/Solution0914_XOfAKindInADeckOfCards_Approach1_test.py) · [`Solution0914_XOfAKindInADeckOfCards_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0914_x_of_a_kind_in_a_deck_of_cards/Solution0914_XOfAKindInADeckOfCards_Approach2_test.py) · [`Solution0914_XOfAKindInADeckOfCards_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0914_x_of_a_kind_in_a_deck_of_cards/Solution0914_XOfAKindInADeckOfCards_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0914_XOfAKindInADeckOfCards_Approach1.py`](./Solution0914_XOfAKindInADeckOfCards_Approach1.py)

```python
class Solution0914_XOfAKindInADeckOfCards_Approach1(object):
    def hasGroupsSizeX(self, deck):
        count = collections.Counter(deck)
        N = len(deck)
        for X in xrange(2, N+1):
            if N % X == 0:
                if all(v % X == 0 for v in count.values()):
                    return True
        return False
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0914_XOfAKindInADeckOfCards_Approach2.py`](./Solution0914_XOfAKindInADeckOfCards_Approach2.py)

```python
class Solution0914_XOfAKindInADeckOfCards_Approach2(object):
    def hasGroupsSizeX(self, deck):
        from fractions import gcd
        vals = collections.Counter(deck).values()
        return reduce(gcd, vals) >= 2
```

### 🐍 Python 3: Simple Python Solution - Beats 100% — [`Solution0914_XOfAKindInADeckOfCards_Approach3.py`](./Solution0914_XOfAKindInADeckOfCards_Approach3.py)

```python
class Solution0914_XOfAKindInADeckOfCards_Approach3:
    def hasGroupsSizeX(self, deck: list[int]) -> bool:
        from math import gcd
        from functools import reduce
        deckCnt = []
        for card in set(deck):
            deckCnt.append(deck.count(card))
        return reduce(gcd,deckCnt) > 1
```
