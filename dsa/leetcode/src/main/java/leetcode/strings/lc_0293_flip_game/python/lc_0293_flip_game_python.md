[← Back to Strings](../../README.md)

# 🧩 #293 — Flip Game (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/flip-game/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution0293_FlipGame_test.py`](../../../../../../test/python/strings/lc_0293_flip_game/Solution0293_FlipGame_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0293_FlipGame.py`](./Solution0293_FlipGame.py)

```python
class Solution0293_FlipGame:
    def generatePossibleNextMoves(self, currentState: str) -> List[str]:
        # List to store all possible next states after making one move.
        next_possible_states = []

        # Iterate through the 'currentState' string characters from left to right.
        for index in range(len(currentState) - 1):
            # If two adjacent characters of the 'currentState' string are '+', 
            # replace them with '-' and store the new state string.
            if currentState[index] == '+' and currentState[index + 1] == '+':
                next_state = currentState[:index] + "--" + currentState[index + 2:]
                next_possible_states.append(next_state)

        # Return 'next_possible_states' list.
        return next_possible_states
```
