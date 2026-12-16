[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2337 — Move Pieces to Obtain a String (Python)

## 📖 Problem Statement

You are given two strings `start` and `target`, both of length `n`. Each string consists **only** of the characters `'L'`, `'R'`, and `'_'` where:

  * The characters `'L'` and `'R'` represent pieces, where a piece `'L'` can move to the **left** only if there is a **blank** space directly to its left, and a piece `'R'` can move to the **right** only if there is a **blank** space directly to its right.
  * The character `'_'` represents a blank space that can be occupied by **any** of the `'L'` or `'R'` pieces.



Return `true` _if it is possible to obtain the string_ `target` _by moving the pieces of the string_`start` _**any** number of times_. Otherwise, return `false`.

**Example 1:**
    
    
    **Input:** start = "_L__R__R_", target = "L______RR"
    **Output:** true
    **Explanation:** We can obtain the string target from start by doing the following moves:
    - Move the first piece one step to the left, start becomes equal to "**L** ___R__R_".
    - Move the last piece one step to the right, start becomes equal to "L___R___**R** ".
    - Move the second piece three steps to the right, start becomes equal to "L______**R** R".
    Since it is possible to get the string target from start, we return true.
    

**Example 2:**
    
    
    **Input:** start = "R_L_", target = "__LR"
    **Output:** false
    **Explanation:** The 'R' piece in the string start can move one step to the right to obtain "_**R** L_".
    After that, no pieces can move anymore, so it is impossible to obtain the string target from start.
    

**Example 3:**
    
    
    **Input:** start = "_R", target = "R_"
    **Output:** false
    **Explanation:** The piece in the string start can move only to the right, so it is impossible to obtain the string target from start.

**Constraints:**

  * `n == start.length == target.length`
  * `1 <= n <= 10^5`
  * `start` and `target` consist of the characters `'L'`, `'R'`, and `'_'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2337_MovePiecesToObtainAString_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_2337_move_pieces_to_obtain_a_string/Solution2337_MovePiecesToObtainAString_Approach1_test.py) · [`Solution2337_MovePiecesToObtainAString_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_2337_move_pieces_to_obtain_a_string/Solution2337_MovePiecesToObtainAString_Approach2_test.py) · [`Solution2337_MovePiecesToObtainAString_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_2337_move_pieces_to_obtain_a_string/Solution2337_MovePiecesToObtainAString_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2337_MovePiecesToObtainAString_Approach1.py`](./Solution2337_MovePiecesToObtainAString_Approach1.py)

```python
class Solution2337_MovePiecesToObtainAString_Approach1:
    def canChange(self, start: str, target: str) -> bool:
        # To keep track of visited states to avoid cycles
        visited_states = set()

        # Queue for current state
        state_queue = []
        # Start with the initial state
        state_queue.append(start)

        while state_queue:
            current_state = state_queue.pop(0)

            # If we reach the target state, return true
            if current_state == target:
                return True

            for position in range(1, len(current_state)):
                # Try moving 'L' to the left
                if (
                    current_state[position] == "L"
                    and current_state[position - 1] == "_"
                ):
                    current_state = list(current_state)
                    current_state[position], current_state[position - 1] = (
                        current_state[position - 1],
                        current_state[position],
                    )
                    current_state = "".join(current_state)
                    if current_state not in visited_states:
                        # Add the new state to the queue
                        state_queue.append(current_state)
                        # Mark the new state as visited
                        visited_states.add(current_state)
                    # Restore the state
                    current_state = list(current_state)
                    current_state[position], current_state[position - 1] = (
                        current_state[position - 1],
                        current_state[position],
                    )
                    current_state = "".join(current_state)

                # Try moving 'R' to the right
                if (
                    position < len(current_state) - 1
                    and current_state[position] == "R"
                    and current_state[position + 1] == "_"
                ):
                    current_state = list(current_state)
                    current_state[position], current_state[position + 1] = (
                        current_state[position + 1],
                        current_state[position],
                    )
                    current_state = "".join(current_state)
                    if current_state not in visited_states:
                        # Add the new state to the queue
                        state_queue.append(current_state)
                        # Mark the new state as visited
                        visited_states.add(current_state)
                    # Restore the state
                    current_state = list(current_state)
                    current_state[position], current_state[position + 1] = (
                        current_state[position + 1],
                        current_state[position],
                    )
                    current_state = "".join(current_state)

        # If no valid transformation sequence is found, return false
        return False
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2337_MovePiecesToObtainAString_Approach2.py`](./Solution2337_MovePiecesToObtainAString_Approach2.py)

```python
class Solution2337_MovePiecesToObtainAString_Approach2:
    def canChange(self, start: str, target: str) -> bool:
        # Queue to store characters and indices from both strings
        start_queue = []
        target_queue = []

        # Record non-underscore characters and their indices
        for i in range(len(start)):
            if start[i] != "_":
                start_queue.append((start[i], i))
            if target[i] != "_":
                target_queue.append((target[i], i))

        # If number of pieces don't match, return false
        if len(start_queue) != len(target_queue):
            return False

        # Compare each piece's type and position
        while not len(start_queue) == 0:
            start_char, start_index = start_queue.pop(0)
            target_char, target_index = target_queue.pop(0)

            # Check character match and movement rules
            if (
                start_char != target_char
                or (start_char == "L" and start_index < target_index)
                or (start_char == "R" and start_index > target_index)
            ):
                return False

        return True
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2337_MovePiecesToObtainAString_Approach3.py`](./Solution2337_MovePiecesToObtainAString_Approach3.py)

```python
class Solution2337_MovePiecesToObtainAString_Approach3:
    def canChange(self, start: str, target: str) -> bool:
        start_length = len(start)
        # pointers for start string and target string
        start_index, target_index = (0, 0)

        while start_index < start_length or target_index < start_length:
            # skip underscores in start
            while start_index < start_length and start[start_index] == "_":
                start_index += 1

            # skip underscores in target
            while target_index < start_length and target[target_index] == "_":
                target_index += 1

            # if one string exhausted, both strings should be exhausted
            if start_index == start_length or target_index == start_length:
                return (
                    start_index == start_length and target_index == start_length
                )

            # check if the pieces match and follow movement rules
            if (
                start[start_index] != target[target_index]
                or (start[start_index] == "L" and start_index < target_index)
                or (start[start_index] == "R" and start_index > target_index)
            ):
                return False

            start_index += 1
            target_index += 1

        # if all conditions satisfied, return true
        return True
```
