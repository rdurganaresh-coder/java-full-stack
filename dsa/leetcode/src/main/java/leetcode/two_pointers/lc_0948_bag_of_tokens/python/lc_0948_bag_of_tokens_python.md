[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #948 — Bag of Tokens (Python)

## 📖 Problem Statement

You start with an initial **power** of `power`, an initial **score** of `0`, and a bag of tokens given as an integer array `tokens`, where each `tokens[i]` denotes the value of token __i_.

Your goal is to **maximize** the total **score** by strategically playing these tokens. In one move, you can play an **unplayed** token in one of the two ways (but not both for the same token):

  * **Face-up** : If your current power is **at least** `tokens[i]`, you may play token __i_ , losing `tokens[i]` power and gaining `1` score.
  * **Face-down** : If your current score is **at least** `1`, you may play token __i_ , gaining `tokens[i]` power and losing `1` score.



Return _the**maximum** possible score you can achieve after playing **any** number of tokens_.

**Example 1:**

**Input:** tokens = [100], power = 50

**Output:** 0

**Explanation****:** Since your score is `0` initially, you cannot play the token face-down. You also cannot play it face-up since your power (`50`) is less than `tokens[0]` (`100`).

**Example 2:**

**Input:** tokens = [200,100], power = 150

**Output:** 1

**Explanation:** Play token __1_ (`100`) face-up, reducing your power to `50` and increasing your score to `1`.

There is no need to play token __0_ , since you cannot play it face-up to add to your score. The maximum score achievable is `1`.

**Example 3:**

**Input:** tokens = [100,200,300,400], power = 200

**Output:** 2

**Explanation:** Play the tokens in this order to get a score of `2`:

  1. Play token __0_ (`100`) face-up, reducing power to `100` and increasing score to `1`.
  2. Play token __3_ (`400`) face-down, increasing power to `500` and reducing score to `0`.
  3. Play token __1_ (`200`) face-up, reducing power to `300` and increasing score to `1`.
  4. Play token __2_ (`300`) face-up, reducing power to `0` and increasing score to `2`.



The maximum score achievable is `2`.

**Constraints:**

  * `0 <= tokens.length <= 1000`
  * `0 <= tokens[i], power < 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0948_BagOfTokens_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0948_bag_of_tokens/Solution0948_BagOfTokens_Approach1_test.py) · [`Solution0948_BagOfTokens_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0948_bag_of_tokens/Solution0948_BagOfTokens_Approach2_test.py) · [`Solution0948_BagOfTokens_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_0948_bag_of_tokens/Solution0948_BagOfTokens_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0948_BagOfTokens_Approach1.py`](./Solution0948_BagOfTokens_Approach1.py)

```python
class Solution0948_BagOfTokens_Approach1:
    def bagOfTokensScore(self, tokens: List[int], power: int) -> int:
        low = 0
        high = len(tokens) - 1
        score = 0
        tokens.sort()

        while low <= high:
            # When we have enough power, play lowest token face-up
            if power >= tokens[low]:
                score += 1
                power -= tokens[low]
                low += 1

            # We don't have enough power to play a token face-up
            # If there is at least one token remaining,
            # and we have enough score, play highest token face-down
            elif low < high and score > 0:
                score -= 1
                power += tokens[high]
                high -= 1

            # We don't have enough score, power, or tokens 
            # to play face-up or down and increase our score
            else:
                return score

        return score
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0948_BagOfTokens_Approach2.py`](./Solution0948_BagOfTokens_Approach2.py)

```python
class Solution0948_BagOfTokens_Approach2(object):
     def bagOfTokensScore(self, tokens: List[int], power: int) -> int:
        score = 0
        tokens.sort()
        deque = collections.deque(tokens)

        while deque:
            # When we have enough power, play token face-up
            if power >= deque[0]:
                power -= deque.popleft()
                score += 1

            # We don't have enough power to play a token face-up
            # When there is at least one token remaining,
            # and we have enough score, play token face-down
            elif len(deque) > 2 and score > 0:
                power += deque.pop()
                score -= 1

            # We don't have enough score, power, or tokens 
            # to play face-up or down and increase our score
            else:
                return score

        return score
```

### 🐍 Python 3: Python3.  ||  12 lines, iterative, deque ||  T/S: 71% / 68% — [`Solution0948_BagOfTokens_Approach3.py`](./Solution0948_BagOfTokens_Approach3.py)

#### 📝 Explanation

It pretty much explains itself.

[https://leetcode.com/problems/bag-of-tokens/submissions/1548927867/](https://leetcode.com/problems/bag-of-tokens/submissions/1548927867/)

I could be wrong, but I think that time complexity is *O*(*N* log *N*) and space complexity is *O*(*N*), in which *N* ~ `len(tokens)`.

_Explanation source: [original post](https://leetcode.com/problems/bag-of-tokens/solutions/2564448/)_

```python
class Solution0948_BagOfTokens_Approach3:
    def bagOfTokensScore(self, tokens: List[int], power: int) -> int:

        tokens, ans, score = deque(sorted(tokens)), 0, 0

        while tokens:
            if tokens[0] <= power:
                power-= tokens.popleft()
                score+= 1
                ans = max(ans, score)

            elif score > 0:
                power+= tokens.pop()
                score-= 1

            else:
                return ans

        return ans
```
