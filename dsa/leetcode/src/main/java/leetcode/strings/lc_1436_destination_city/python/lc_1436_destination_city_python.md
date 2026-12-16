[← Back to Strings](../../README.md)

# 🧩 #1436 — Destination City (Python)

## 📖 Problem Statement

You are given the array `paths`, where `paths[i] = [cityA_i, cityB_i]` means there exists a direct path going from `cityA_i` to `cityB_i`. _Return the destination city, that is, the city without any path outgoing to another city._

It is guaranteed that the graph of paths forms a line without any loop, therefore, there will be exactly one destination city.

**Example 1:**
    
    
    **Input:** paths = [["London","New York"],["New York","Lima"],["Lima","Sao Paulo"]]
    **Output:** "Sao Paulo" 
    **Explanation:** Starting at "London" city you will reach "Sao Paulo" city which is the destination city. Your trip consist of: "London" -> "New York" -> "Lima" -> "Sao Paulo".
    

**Example 2:**
    
    
    **Input:** paths = [["B","C"],["D","B"],["C","A"]]
    **Output:** "A"
    **Explanation:** All possible trips are: 
    "D" -> "B" -> "C" -> "A". 
    "B" -> "C" -> "A". 
    "C" -> "A". 
    "A". 
    Clearly the destination city is "A".
    

**Example 3:**
    
    
    **Input:** paths = [["A","Z"]]
    **Output:** "Z"
    

**Constraints:**

  * `1 <= paths.length <= 100`
  * `paths[i].length == 2`
  * `1 <= cityA_i.length, cityB_i.length <= 10`
  * `cityA_i != cityB_i`
  * All strings consist of lowercase and uppercase English letters and the space character.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1436_DestinationCity_Approach1_test.py`](../../../../../../test/python/strings/lc_1436_destination_city/Solution1436_DestinationCity_Approach1_test.py) · [`Solution1436_DestinationCity_Approach2_test.py`](../../../../../../test/python/strings/lc_1436_destination_city/Solution1436_DestinationCity_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1436_DestinationCity_Approach1.py`](./Solution1436_DestinationCity_Approach1.py)

```python
class Solution1436_DestinationCity_Approach1:
    def destCity(self, paths: List[List[str]]) -> str:
        for i in range(len(paths)):
            candidate = paths[i][1]
            good = True

            for j in range(len(paths)):
                if paths[j][0] == candidate:
                    good = False
                    break

            if good:
                return candidate

        return ""
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1436_DestinationCity_Approach2.py`](./Solution1436_DestinationCity_Approach2.py)

```python
class Solution1436_DestinationCity_Approach2:
    def destCity(self, paths: List[List[str]]) -> str:
        has_outgoing = set()
        for i in range(len(paths)):
            has_outgoing.add(paths[i][0])

        for i in range(len(paths)):
            candidate = paths[i][1]
            if candidate not in has_outgoing:
                return candidate

        return ""
```
