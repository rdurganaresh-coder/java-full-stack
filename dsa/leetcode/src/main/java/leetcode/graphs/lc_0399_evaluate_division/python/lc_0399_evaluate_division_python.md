[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #399 — Evaluate Division (Python)

## 📖 Problem Statement

You are given an array of variable pairs `equations` and an array of real numbers `values`, where `equations[i] = [A_i, B_i]` and `values[i]` represent the equation `A_i / B_i = values[i]`. Each `A_i` or `B_i` is a string that represents a single variable.

You are also given some `queries`, where `queries[j] = [C_j, D_j]` represents the `j^th` query where you must find the answer for `C_j / D_j = ?`.

Return _the answers to all queries_. If a single answer cannot be determined, return `-1.0`.

**Note:** The input is always valid. You may assume that evaluating the queries will not result in division by zero and that there is no contradiction.

**Note:** The variables that do not occur in the list of equations are undefined, so the answer cannot be determined for them.

**Example 1:**
    
    
    **Input:** equations = [["a","b"],["b","c"]], values = [2.0,3.0], queries = [["a","c"],["b","a"],["a","e"],["a","a"],["x","x"]]
    **Output:** [6.00000,0.50000,-1.00000,1.00000,-1.00000]
    **Explanation:** 
    Given: _a / b = 2.0_ , _b / c = 3.0_
    queries are: _a / c = ?_ , _b / a = ?_ , _a / e = ?_ , _a / a = ?_ , _x / x = ?_
    return: [6.0, 0.5, -1.0, 1.0, -1.0 ]
    note: x is undefined => -1.0

**Example 2:**
    
    
    **Input:** equations = [["a","b"],["b","c"],["bc","cd"]], values = [1.5,2.5,5.0], queries = [["a","c"],["c","b"],["bc","cd"],["cd","bc"]]
    **Output:** [3.75000,0.40000,5.00000,0.20000]
    

**Example 3:**
    
    
    **Input:** equations = [["a","b"]], values = [0.5], queries = [["a","b"],["b","a"],["a","c"],["x","y"]]
    **Output:** [0.50000,2.00000,-1.00000,-1.00000]
    

**Constraints:**

  * `1 <= equations.length <= 20`
  * `equations[i].length == 2`
  * `1 <= A_i.length, B_i.length <= 5`
  * `values.length == equations.length`
  * `0.0 < values[i] <= 20.0`
  * `1 <= queries.length <= 20`
  * `queries[i].length == 2`
  * `1 <= C_j.length, D_j.length <= 5`
  * `A_i, B_i, C_j, D_j` consist of lower case English letters and digits.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0399_EvaluateDivision_test.py`](../../../../../../test/python/graphs/lc_0399_evaluate_division/Solution0399_EvaluateDivision_test.py)

### 🐍 Python 1: Python Elegant & Short | Floyd–Warshall — [`Solution0399_EvaluateDivision.py`](./Solution0399_EvaluateDivision.py)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(n^3)$$
- Space complexity: $$O(n^2)$$

_Explanation source: [original post](https://leetcode.com/problems/evaluate-division/solutions/3544428/)_

```python
class Solution0399_EvaluateDivision:
    def calcEquation(self, equations: list[list[str]], values: list[float], queries: list[list[str]]) -> list[float]:
        graph = defaultdict(dict)

        for (u, v), val in zip(equations, values):
            graph[u][u] = graph[v][v] = 1
            graph[u][v] = val
            graph[v][u] = 1 / val

        for k in graph:
            for i in graph[k]:
                for j in graph[k]:
                    graph[i][j] = graph[i][k] * graph[k][j] if i != j else 1

        answers = []

        for u, v in queries:
            answers.append(graph[u].get(v, -1))

        return answers
```
