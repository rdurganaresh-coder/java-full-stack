[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2350 — Shortest Impossible Sequence of Rolls (Python)

## 📖 Problem Statement

You are given an integer array `rolls` of length `n` and an integer `k`. You roll a `k` sided dice numbered from `1` to `k`, `n` times, where the result of the `i^th` roll is `rolls[i]`.

Return _the length of the**shortest** sequence of rolls so that there's no such subsequence in _`rolls`.

A **sequence of rolls** of length `len` is the result of rolling a `k` sided dice `len` times.

**Example 1:**
    
    
    **Input:** rolls = [4,2,1,2,3,3,2,4,1], k = 4
    **Output:** 3
    **Explanation:** Every sequence of rolls of length 1, [1], [2], [3], [4], can be taken from rolls.
    Every sequence of rolls of length 2, [1, 1], [1, 2], ..., [4, 4], can be taken from rolls.
    The sequence [1, 4, 2] cannot be taken from rolls, so we return 3.
    Note that there are other sequences that cannot be taken from rolls.

**Example 2:**
    
    
    **Input:** rolls = [1,1,2,2], k = 2
    **Output:** 2
    **Explanation:** Every sequence of rolls of length 1, [1], [2], can be taken from rolls.
    The sequence [2, 1] cannot be taken from rolls, so we return 2.
    Note that there are other sequences that cannot be taken from rolls but [2, 1] is the shortest.
    

**Example 3:**
    
    
    **Input:** rolls = [1,1,3,2,2,2,3,3], k = 4
    **Output:** 1
    **Explanation:** The sequence [4] cannot be taken from rolls, so we return 1.
    Note that there are other sequences that cannot be taken from rolls but [4] is the shortest.
    

**Constraints:**

  * `n == rolls.length`
  * `1 <= n <= 10^5`
  * `1 <= rolls[i] <= k <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2350_ShortestImpossibleSequenceOfRolls_Approach1_test.py`](../../../../../../test/python/arrays/lc_2350_shortest_impossible_sequence_of_rolls/Solution2350_ShortestImpossibleSequenceOfRolls_Approach1_test.py) · [`Solution2350_ShortestImpossibleSequenceOfRolls_Approach2_test.py`](../../../../../../test/python/arrays/lc_2350_shortest_impossible_sequence_of_rolls/Solution2350_ShortestImpossibleSequenceOfRolls_Approach2_test.py) · [`Solution2350_ShortestImpossibleSequenceOfRolls_Approach3_test.py`](../../../../../../test/python/arrays/lc_2350_shortest_impossible_sequence_of_rolls/Solution2350_ShortestImpossibleSequenceOfRolls_Approach3_test.py)

### 🐍 Python 1: Simple Python Solution - Beats 100% — [`Solution2350_ShortestImpossibleSequenceOfRolls_Approach1.py`](./Solution2350_ShortestImpossibleSequenceOfRolls_Approach1.py)

```python
class Solution2350_ShortestImpossibleSequenceOfRolls_Approach1:
    def shortestSequence(self, rolls: list[int], k: int) -> int:
        seen = [False] * (k + 1)
        cnt, passes = 0, 0
        for roll in rolls:
            if not seen[roll]:
                seen[roll] = True
                cnt += 1
                if cnt == k:
                    passes += 1
                    seen = [False] * (k + 1)
                    cnt = 0
        return passes + 1
```

### 🐍 Python 2: Rust/Py linear solution  — [`Solution2350_ShortestImpossibleSequenceOfRolls_Approach2.py`](./Solution2350_ShortestImpossibleSequenceOfRolls_Approach2.py)

#### 📝 Explanation

**Intuition**

Problem looks very convoluted, until you find one insight. Lets take a look at an array for `k = 3`.

You have not even seen the whole array but lets take a look the most "irritating" sequence of length 1. By irritating I mean that it creates the highest probability that we will not be able to create a sequence of higher length.

If you select sequence:
 - `1` (it is at position 0), then for the second element in a sequence you can select numbers from position 1.
 - `2` (it is at position 7), then for the second element in a sequence you can select numbers from position 8.
 - `3` (it is at position 1), then for the second element in a sequence you can select numbers from position 2.

Of course if for one subsequence of size `k` you can start looking for next values from position `p1` and from another from position `p2` where `p1 < p2` then from position `p2` you have lower or equal chances to find all values to generate all subsequences of size `k + 1`. Why? Because from `p1` you will have all the same elements (in same order) as you will have from `p2` and some other elements.

So the most irritating sequence of size one will be `{2}`. Now you do the same thing starting from position `7`.

So you iterate over all values in array and check until you saw all possible values from 1 to k. Once you found them, you reset and start again (increasing the result.)

-------------

By the way you can use the same approach to find which sequence can't be found. You need to add all values where you reset and at the end find any value which was not seen so far in your cnt.

So you have the most irritating sequence is `2, 3, 1` and currently you have seen only 3 after it. So 2 and 1 are missing. So any both sequences of `2, 3, 1, 1` and `2, 3, 1, 2` will be missing.

**Complexity**

- Time complexity: $O(n)$
- Space complexity: $O(k)$

_Explanation source: [original post](https://leetcode.com/problems/shortest-impossible-sequence-of-rolls/solutions/6761567/)_

```python
class Solution2350_ShortestImpossibleSequenceOfRolls_Approach2:
  def shortestSequence(self, rolls: List[int], k: int) -> int:
    res, cnt, num = 1, [False] * (k + 1), 0
    for v in rolls:
      if cnt[v] == False:
        cnt[v], num = True, num + 1
        if num == k:
          num, res, cnt = 0, res + 1, [0] * (k + 1)

    return res
```

### 🐍 Python 3: Enumeration / Greedy / Hash Table — [`Solution2350_ShortestImpossibleSequenceOfRolls_Approach3.py`](./Solution2350_ShortestImpossibleSequenceOfRolls_Approach3.py)

#### 📝 Explanation

**Approach**

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/shortest-impossible-sequence-of-rolls/solutions/7218818/)_

```python
class Solution2350_ShortestImpossibleSequenceOfRolls_Approach3:
    def shortestSequence(self, rolls: List[int], k: int) -> int:
        roll_set = set()

        shortestSequence = 0
        for roll in rolls:
            if roll not in roll_set:
                roll_set.add(roll) 

            elif len(roll_set) == k:
                roll_set = {roll}
                shortestSequence += 1

        if len(roll_set) == k:
            shortestSequence += 1

        return shortestSequence + 1
```
