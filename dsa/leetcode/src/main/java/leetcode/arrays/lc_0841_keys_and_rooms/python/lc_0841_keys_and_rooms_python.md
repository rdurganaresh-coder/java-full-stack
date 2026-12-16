[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #841 — Keys and Rooms (Python)

## 📖 Problem Statement

There are `n` rooms labeled from `0` to `n - 1` and all the rooms are locked except for room `0`. Your goal is to visit all the rooms. However, you cannot enter a locked room without having its key.

When you visit a room, you may find a set of **distinct keys** in it. Each key has a number on it, denoting which room it unlocks, and you can take all of them with you to unlock the other rooms.

Given an array `rooms` where `rooms[i]` is the set of keys that you can obtain if you visited room `i`, return `true` _if you can visit**all** the rooms, or_ `false` _otherwise_.

**Example 1:**
    
    
    **Input:** rooms = [[1],[2],[3],[]]
    **Output:** true
    **Explanation:** 
    We visit room 0 and pick up key 1.
    We then visit room 1 and pick up key 2.
    We then visit room 2 and pick up key 3.
    We then visit room 3.
    Since we were able to visit every room, we return true.
    

**Example 2:**
    
    
    **Input:** rooms = [[1,3],[3,0,1],[2],[0]]
    **Output:** false
    **Explanation:** We can not enter room number 2 since the only key that unlocks it is in that room.
    

**Constraints:**

  * `n == rooms.length`
  * `2 <= n <= 1000`
  * `0 <= rooms[i].length <= 1000`
  * `1 <= sum(rooms[i].length) <= 3000`
  * `0 <= rooms[i][j] < n`
  * All the values of `rooms[i]` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0841_KeysAndRooms_test.py`](../../../../../../test/python/arrays/lc_0841_keys_and_rooms/Solution0841_KeysAndRooms_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0841_KeysAndRooms.py`](./Solution0841_KeysAndRooms.py)

```python
class Solution0841_KeysAndRooms(object):
    def canVisitAllRooms(self, rooms):
        seen = [False] * len(rooms)
        seen[0] = True
        stack = [0]
        #At the beginning, we have a todo list "stack" of keys to use.
        #'seen' represents at some point we have entered this room.
        while stack:  #While we have keys...
            node = stack.pop() # get the next key 'node'
            for nei in rooms[node]: # For every key in room # 'node'...
                if not seen[nei]: # ... that hasn't been used yet
                    seen[nei] = True # mark that we've entered the room
                    stack.append(nei) # add the key to the todo list
        return all(seen) # Return true iff we've visited every room
```
