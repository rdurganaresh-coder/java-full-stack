[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #506 — Relative Ranks (Python)

## 📖 Problem Statement

You are given an integer array `score` of size `n`, where `score[i]` is the score of the `i^th` athlete in a competition. All the scores are guaranteed to be **unique**.

The athletes are **placed** based on their scores, where the `1^st` place athlete has the highest score, the `2^nd` place athlete has the `2^nd` highest score, and so on. The placement of each athlete determines their rank:

  * The `1^st` place athlete's rank is `"Gold Medal"`.
  * The `2^nd` place athlete's rank is `"Silver Medal"`.
  * The `3^rd` place athlete's rank is `"Bronze Medal"`.
  * For the `4^th` place to the `n^th` place athlete, their rank is their placement number (i.e., the `x^th` place athlete's rank is `"x"`).



Return an array `answer` of size `n` where `answer[i]` is the **rank** of the `i^th` athlete.

**Example 1:**
    
    
    **Input:** score = [5,4,3,2,1]
    **Output:** ["Gold Medal","Silver Medal","Bronze Medal","4","5"]
    **Explanation:** The placements are [1^st, 2^nd, 3^rd, 4^th, 5^th].

**Example 2:**
    
    
    **Input:** score = [10,3,8,9,4]
    **Output:** ["Gold Medal","5","Bronze Medal","Silver Medal","4"]
    **Explanation:** The placements are [1^st, 5^th, 3^rd, 2^nd, 4^th].
    
    

**Constraints:**

  * `n == score.length`
  * `1 <= n <= 10^4`
  * `0 <= score[i] <= 10^6`
  * All the values in `score` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0506_RelativeRanks_Approach1_test.py`](../../../../../../test/python/heaps/lc_0506_relative_ranks/Solution0506_RelativeRanks_Approach1_test.py) · [`Solution0506_RelativeRanks_Approach2_test.py`](../../../../../../test/python/heaps/lc_0506_relative_ranks/Solution0506_RelativeRanks_Approach2_test.py) · [`Solution0506_RelativeRanks_Approach3_test.py`](../../../../../../test/python/heaps/lc_0506_relative_ranks/Solution0506_RelativeRanks_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0506_RelativeRanks_Approach1.py`](./Solution0506_RelativeRanks_Approach1.py)

```python
class Solution0506_RelativeRanks_Approach1:
    def findRelativeRanks(self, score: List[int]) -> List[str]:
        N = len(score)
        score_copy = score.copy()

        # Save the index of each athlete
        score_to_index = defaultdict(int)
        for i in range(N):
            score_to_index[score_copy[i]] = i

        # Sort score copy in descending order
        score_copy.sort(reverse = True)

        # Assign ranks to athletes
        rank = [" "] * N
        for i in range(N):
            if i == 0:
                rank[score_to_index[score_copy[i]]] = "Gold Medal"
            elif i == 1:
                rank[score_to_index[score_copy[i]]] = "Silver Medal"
            elif i == 2:
                rank[score_to_index[score_copy[i]]] = "Bronze Medal"
            else:
                rank[score_to_index[score_copy[i]]] = str(i + 1)

        return rank
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0506_RelativeRanks_Approach2.py`](./Solution0506_RelativeRanks_Approach2.py)

```python
class Solution0506_RelativeRanks_Approach2:
    def findRelativeRanks(self, score: List[int]) -> List[str]:
        N = len(score)

        # Create a heap of pairs (score, index)
        heap = []
        for index, score in enumerate(score):
            heapq.heappush(heap, (-score, index))

        # Assign ranks to athletes
        rank = [0] * N
        place = 1
        while heap:
            original_index = heapq.heappop(heap)[1]
            if place == 1:
                rank[original_index] = "Gold Medal"
            elif place == 2:
                rank[original_index] = "Silver Medal"
            elif place == 3:
                rank[original_index] = "Bronze Medal"
            else:
                rank[original_index] = str(place)
            place +=1

        return rank
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0506_RelativeRanks_Approach3.py`](./Solution0506_RelativeRanks_Approach3.py)

```python
class Solution0506_RelativeRanks_Approach3:
    def find_max(self, score):
        max_score = 0
        for s in score:
            if s > max_score :
                max_score = s
        return max_score

    def findRelativeRanks(self, score):
        N = len(score)

        # Add the original index of each score to the array
        # Where the score is the key
        M = self.find_max(score)
        score_to_index = [0] * (M + 1)
        for i in range(N):
            score_to_index[score[i]] = i + 1

        MEDALS = ["Gold Medal", "Silver Medal", "Bronze Medal"]

        # Assign ranks to athletes
        rank = [None] * N
        place = 1
        for i in range(M, -1, -1):
            if score_to_index[i] != 0:
                original_index = score_to_index[i] - 1
                if place < 4:
                    rank[original_index] = MEDALS[place - 1]
                else:
                    rank[original_index] = str(place)
                place += 1
        return rank
```
