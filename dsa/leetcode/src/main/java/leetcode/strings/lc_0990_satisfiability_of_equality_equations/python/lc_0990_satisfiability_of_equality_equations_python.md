[← Back to Strings](../../README.md)

# 🧩 #990 — Satisfiability of Equality Equations (Python)

## 📖 Problem Statement

You are given an array of strings `equations` that represent relationships between variables where each string `equations[i]` is of length `4` and takes one of two different forms: `"x_i==y_i"` or `"x_i!=y_i"`.Here, `x_i` and `y_i` are lowercase letters (not necessarily different) that represent one-letter variable names.

Return `true` _if it is possible to assign integers to variable names so as to satisfy all the given equations, or_`false` _otherwise_.

**Example 1:**
    
    
    **Input:** equations = ["a==b","b!=a"]
    **Output:** false
    **Explanation:** If we assign say, a = 1 and b = 1, then the first equation is satisfied, but not the second.
    There is no way to assign the variables to satisfy both equations.
    

**Example 2:**
    
    
    **Input:** equations = ["b==a","a==b"]
    **Output:** true
    **Explanation:** We could assign a = 1 and b = 1 to satisfy both equations.
    

**Constraints:**

  * `1 <= equations.length <= 500`
  * `equations[i].length == 4`
  * `equations[i][0]` is a lowercase letter.
  * `equations[i][1]` is either `'='` or `'!'`.
  * `equations[i][2]` is `'='`.
  * `equations[i][3]` is a lowercase letter.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0990_SatisfiabilityOfEqualityEquations_test.py`](../../../../../../test/python/strings/lc_0990_satisfiability_of_equality_equations/Solution0990_SatisfiabilityOfEqualityEquations_test.py)

### 🐍 Python 1: DSU for Satisfiability of Equality Equations | Beats 100% — [`Solution0990_SatisfiabilityOfEqualityEquations.py`](./Solution0990_SatisfiabilityOfEqualityEquations.py)

#### 📝 Explanation

**Intuition**

🤷‍♀️ Think of Disjoint Set Union (DSU) as a way to manage "friend groups." If $A == B$, they join the same group. If $B == C$, then $A$ and $C$ are automatically in that same group via $B$. DSU allows you to quickly merge these groups (Union) and instantly check if two people belong to the same group (Find).

🔑 Key Technical Details
$Path$ $Compression$: The line parent[x] = find(parent[x]) flattens the tree, ensuring future lookups are nearly instantaneous.

$Union$ $by$ $Rank$: This ensures the "shorter" tree is always attached to the "taller" tree, keeping the structure balanced and preventing long, inefficient chains.

**Approach**

The problem is essentially a connectivity problem in a graph where characters are nodes and == represents an edge.

1. Group the Equals:
Iterate through all equations with ==. For each pair, use the union function to connect them into the same component.

2. Verify the Inequalities:
terate through all equations with !=. For each pair, use the find function to check their "roots."

    🔹 If find(a) === find(b), it means they were previously forced into the same group by equality rules. This creates a contradiction.
    🔹 Return false immediately.

3. Conclusion:
If you process all inequalities without a conflict, return true.

**Complexity**

- Time complexity: $O(N \cdot \alpha(26))$
📢 $O(N \cdot \alpha(26))$We iterate through the $N$ equations twice. The DSU operations (with path compression and union by rank) take nearly constant time, represented by the inverse Ackermann function $\alpha$. Since the alphabet size is fixed at 26, this is effectively $O(N)$).

- Space complexity: $O(1)$

_Explanation source: [original post](https://leetcode.com/problems/satisfiability-of-equality-equations/solutions/8025305/)_

```python
class Solution0990_SatisfiabilityOfEqualityEquations:
    def __init__(self):
        self.parent = []
        self.rank = []

    def find(self, i: int) -> int:
        if self.parent[i] != i:
            self.parent[i] = self.find(self.parent[i])
        return self.parent[i]

    def Union(self, x: int, y: int) -> None:
        p_x = self.find(x)
        p_y = self.find(y)

        if p_x != p_y:
            if self.rank[p_x] > self.rank[p_y]:
                self.parent[p_y] = p_x
            elif self.rank[p_x] < self.rank[p_y]:
                self.parent[p_x] = p_y
            else:
                self.parent[p_x] = p_y
                self.rank[p_y] += 1

    def equationsPossible(self, equations: List[str]) -> bool:
        self.parent = list(range(26))
        self.rank = [1] * 26

        for s in equations:
            if s[1] == "=":
                self.Union(ord(s[0]) - ord("a"), ord(s[3]) - ord("a"))

        for s in equations:
            if s[1] == "!":
                if self.find(ord(s[0]) - ord("a")) == self.find(ord(s[3]) - ord("a")):
                    return False
        return True
```
