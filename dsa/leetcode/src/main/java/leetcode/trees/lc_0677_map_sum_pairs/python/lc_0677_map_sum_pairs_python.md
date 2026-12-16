[← Back to Trees & Tries](../../README.md)

# 🧩 #677 — Map Sum Pairs (Python)

## 📖 Problem Statement

Design a map that allows you to do the following:

  * Maps a string key to a given value.
  * Returns the sum of the values that have a key with a prefix equal to a given string.



Implement the `MapSum` class:

  * `MapSum()` Initializes the `MapSum` object.
  * `void insert(String key, int val)` Inserts the `key-val` pair into the map. If the `key` already existed, the original `key-value` pair will be overridden to the new one.
  * `int sum(string prefix)` Returns the sum of all the pairs' value whose `key` starts with the `prefix`.



**Example 1:**
    
    
    **Input**
    ["MapSum", "insert", "sum", "insert", "sum"]
    [[], ["apple", 3], ["ap"], ["app", 2], ["ap"]]
    **Output**
    [null, null, 3, null, 5]
    
    **Explanation**
    MapSum mapSum = new MapSum();
    mapSum.insert("apple", 3);  
    mapSum.sum("ap");           // return 3 (_ap_ ple = 3)
    mapSum.insert("app", 2);    
    mapSum.sum("ap");           // return 5 (_ap_ ple + _ap_ p = 3 + 2 = 5)
    

**Constraints:**

  * `1 <= key.length, prefix.length <= 50`
  * `key` and `prefix` consist of only lowercase English letters.
  * `1 <= val <= 1000`
  * At most `50` calls will be made to `insert` and `sum`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0677_MapSumPairs_Approach1_test.py`](../../../../../../test/python/trees/lc_0677_map_sum_pairs/Solution0677_MapSumPairs_Approach1_test.py) · [`Solution0677_MapSumPairs_Approach2_test.py`](../../../../../../test/python/trees/lc_0677_map_sum_pairs/Solution0677_MapSumPairs_Approach2_test.py) · [`Solution0677_MapSumPairs_Approach3_test.py`](../../../../../../test/python/trees/lc_0677_map_sum_pairs/Solution0677_MapSumPairs_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0677_MapSumPairs_Approach1.py`](./Solution0677_MapSumPairs_Approach1.py)

```python
class MapSum(object):
    def __init__(self):
        self.map = {}

    def insert(self, key, val):
        self.map[key] = val

    def sum(self, prefix):
        return sum(val for key, val in self.map.items()
                   if key.startswith(prefix))
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0677_MapSumPairs_Approach2.py`](./Solution0677_MapSumPairs_Approach2.py)

```python
class MapSum(object):
    def __init__(self):
        self.map = {}
        self.score = collections.Counter()

    def insert(self, key, val):
        delta = val - self.map.get(key, 0)
        self.map[key] = val
        for i in xrange(len(key) + 1):
            prefix = key[:i]
            self.score[prefix] += delta

    def sum(self, prefix):
        return self.score[prefix]
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0677_MapSumPairs_Approach3.py`](./Solution0677_MapSumPairs_Approach3.py)

```python
class TrieNode(object):
    __slots__ = 'children', 'score'
    def __init__(self):
        self.children = {}
        self.score = 0

class MapSum(object):
    def __init__(self):
        self.map = {}
        self.root = TrieNode()

    def insert(self, key, val):
        delta = val - self.map.get(key, 0)
        self.map[key] = val
        cur = self.root
        cur.score += delta
        for char in key:
            cur = cur.children.setdefault(char, TrieNode())
            cur.score += delta

    def sum(self, prefix):
        cur = self.root
        for char in prefix:
            if char not in cur.children:
                return 0
            cur = cur.children[char]
        return cur.score
```
