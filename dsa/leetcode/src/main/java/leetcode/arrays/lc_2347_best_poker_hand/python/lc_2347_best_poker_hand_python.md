[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2347 — Best Poker Hand (Python)

## 📖 Problem Statement

You are given an integer array `ranks` and a character array `suits`. You have `5` cards where the `i^th` card has a rank of `ranks[i]` and a suit of `suits[i]`.

The following are the types of **poker hands** you can make from best to worst:

  1. `"Flush"`: Five cards of the same suit.
  2. `"Three of a Kind"`: Three cards of the same rank.
  3. `"Pair"`: Two cards of the same rank.
  4. `"High Card"`: Any single card.



Return _a string representing the**best** type of **poker hand** you can make with the given cards._

**Note** that the return values are **case-sensitive**.

**Example 1:**
    
    
    **Input:** ranks = [13,2,3,1,9], suits = ["a","a","a","a","a"]
    **Output:** "Flush"
    **Explanation:** The hand with all the cards consists of 5 cards with the same suit, so we have a "Flush".
    

**Example 2:**
    
    
    **Input:** ranks = [4,4,2,4,4], suits = ["d","a","a","b","c"]
    **Output:** "Three of a Kind"
    **Explanation:** The hand with the first, second, and fourth card consists of 3 cards with the same rank, so we have a "Three of a Kind".
    Note that we could also make a "Pair" hand but "Three of a Kind" is a better hand.
    Also note that other cards could be used to make the "Three of a Kind" hand.

**Example 3:**
    
    
    **Input:** ranks = [10,10,2,12,9], suits = ["a","b","c","a","d"]
    **Output:** "Pair"
    **Explanation:** The hand with the first and second card consists of 2 cards with the same rank, so we have a "Pair".
    Note that we cannot make a "Flush" or a "Three of a Kind".
    

**Constraints:**

  * `ranks.length == suits.length == 5`
  * `1 <= ranks[i] <= 13`
  * `'a' <= suits[i] <= 'd'`
  * No two cards have the same rank and suit.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2347_BestPokerHand_Approach1_test.py`](../../../../../../test/python/arrays/lc_2347_best_poker_hand/Solution2347_BestPokerHand_Approach1_test.py) · [`Solution2347_BestPokerHand_Approach2_test.py`](../../../../../../test/python/arrays/lc_2347_best_poker_hand/Solution2347_BestPokerHand_Approach2_test.py)

### 🐍 Python 1: 🌟 Beats 100.00% || Simplest Solution For Beginners 💯🔥 — [`Solution2347_BestPokerHand_Approach1.py`](./Solution2347_BestPokerHand_Approach1.py)

#### 📝 Explanation

**Approach**

1. "Flush": Five cards of the same suit.
2. "Three of a Kind": Three cards of the same rank.
3. "Pair": Two cards of the same rank.
4. "High Card": Any single card.

**Step 1**

If Five elements in suits are same return Flush so i used set for that with len()

**Step 2**

I used Counter() for get the value in ranks with it's frequency in dictionary

Then i sorted with sorted() everyone should learn this it is useful in many situations sorting dictionary with values in ascending and descending order

**Step 3**

If value greater than 2 then i will return "Three of a Kind"
if value greater than 1 then i will return "Pair"
if value equals to 1 then i will return "High Card

_Explanation source: [original post](https://leetcode.com/problems/best-poker-hand/solutions/6414543/)_

```python
class Solution2347_BestPokerHand_Approach1:
    def bestHand(self, ranks: List[int], suits: List[str]) -> str:
        if len(set(suits)) == 1:
            return "Flush"
        count = Counter(ranks)
        count = dict(sorted(count.items(), key = lambda x: x[1], reverse = True))
        print(count)
        for k, v in count.items():
            if v > 2:
                return "Three of a Kind"
            if v > 1:
                return "Pair"
            if v == 1:
                return "High Card"
```

### 🐍 Python 2: Optimal Solution (Beats 100%) [Python] — [`Solution2347_BestPokerHand_Approach2.py`](./Solution2347_BestPokerHand_Approach2.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Make frequency counter hashmaps for the `ranks` and `suits`
2. If there's only 1 type, you can find that early by the length of `type_count`
3. Loop across `rank_count`
    * If the count is greater than or equal to 3, the best is **Three of a Kind**
    * If the count is 2 and you haven't seen a Three of a Kind yet, the best is a **Pair**

If you haven't seen the best 3 options, there's only 1 remaining.

**Complexity**

- Time complexity: $O(1)$

Both `ranks` and `suits` are of length 5
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $O(1)$

Maximum length of 5 for each counter hashmap
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/best-poker-hand/solutions/7240924/)_

```python
class Solution2347_BestPokerHand_Approach2:
    def bestHand(self, ranks: List[int], suits: List[str]) -> str:

        type_count = Counter(suits)
        rank_count = Counter(ranks)

        if len(type_count) == 1:
            return "Flush"

        best = "High Card"
        for count in rank_count.values():
            if count >= 3:
                best = "Three of a Kind"
            elif count == 2 and best != "Three of a Kind":
                best = "Pair"

        return best
```
