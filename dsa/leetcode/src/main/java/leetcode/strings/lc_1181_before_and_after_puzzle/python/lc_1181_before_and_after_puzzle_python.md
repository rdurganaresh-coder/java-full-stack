[← Back to Strings](../../README.md)

# 🧩 #1181 — Before and After Puzzle (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/before-and-after-puzzle/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution1181_BeforeAndAfterPuzzle_test.py`](../../../../../../test/python/strings/lc_1181_before_and_after_puzzle/Solution1181_BeforeAndAfterPuzzle_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1181_BeforeAndAfterPuzzle.py`](./Solution1181_BeforeAndAfterPuzzle.py)

```python
class Solution1181_BeforeAndAfterPuzzle:
    def beforeAndAfterPuzzles(self, phrases: List[str]) -> List[str]:
        n = len(phrases)
        sp = []
        for phrase in phrases:
            words = phrase.split(" ")
            sp.append((words[0], words[-1]))

        m = set()
        for i in range(n):
            for j in range(n):
                if i == j:
                    continue
                if sp[i][0] == sp[j][1]:
                    combined = phrases[j] + phrases[i][len(sp[i][0]) :]
                    m.add(combined)

        ret = sorted(list(m))
        return ret
```
