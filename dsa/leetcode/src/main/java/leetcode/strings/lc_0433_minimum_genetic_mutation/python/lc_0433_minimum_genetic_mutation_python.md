[← Back to Strings](../../README.md)

# 🧩 #433 — Minimum Genetic Mutation (Python)

## 📖 Problem Statement

A gene string can be represented by an 8-character long string, with choices from `'A'`, `'C'`, `'G'`, and `'T'`.

Suppose we need to investigate a mutation from a gene string `startGene` to a gene string `endGene` where one mutation is defined as one single character changed in the gene string.

  * For example, `"AACCGGTT" --> "AACCGGTA"` is one mutation.



There is also a gene bank `bank` that records all the valid gene mutations. A gene must be in `bank` to make it a valid gene string.

Given the two gene strings `startGene` and `endGene` and the gene bank `bank`, return _the minimum number of mutations needed to mutate from_`startGene` _to_`endGene`. If there is no such a mutation, return `-1`.

Note that the starting point is assumed to be valid, so it might not be included in the bank.

**Example 1:**
    
    
    **Input:** startGene = "AACCGGTT", endGene = "AACCGGTA", bank = ["AACCGGTA"]
    **Output:** 1
    

**Example 2:**
    
    
    **Input:** startGene = "AACCGGTT", endGene = "AAACGGTA", bank = ["AACCGGTA","AACCGCTA","AAACGGTA"]
    **Output:** 2
    

**Constraints:**

  * `0 <= bank.length <= 10`
  * `startGene.length == endGene.length == bank[i].length == 8`
  * `startGene`, `endGene`, and `bank[i]` consist of only the characters `['A', 'C', 'G', 'T']`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0433_MinimumGeneticMutation_Approach1_test.py`](../../../../../../test/python/strings/lc_0433_minimum_genetic_mutation/Solution0433_MinimumGeneticMutation_Approach1_test.py) · [`Solution0433_MinimumGeneticMutation_Approach2_test.py`](../../../../../../test/python/strings/lc_0433_minimum_genetic_mutation/Solution0433_MinimumGeneticMutation_Approach2_test.py)

### 🐍 Python 1: ✅✅Beats 100%🔥C++🔥Python|| 🚀🚀Super Simple and Efficient Solution🚀🚀||🔥Python🔥C++✅✅ — [`Solution0433_MinimumGeneticMutation_Approach1.py`](./Solution0433_MinimumGeneticMutation_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
To solve this problem, we can use either Breadth-First Search (BFS) or Depth-First Search (DFS), but BFS is more convenient for finding the shortest path in an unweighted graph, which is analogous to finding the minimum number of mutations needed.

The intuition behind the solution is to treat each gene string as a node in a graph and each valid mutation as an edge connecting two nodes. We use BFS to explore the graph level by level, starting from the start gene and working towards the end gene. BFS is ideal for this scenario because it finds the shortest path (minimum mutations) from the start to the end node.

Here are the key steps of the BFS approach:

1. Initialize a set from the bank to quickly check if a mutation is valid.
2. Begin with a queue initialized with the start gene and a mutation count of 0.
3. Use a dictionary to define mutation possibilities for each character.
4. Dequeue an element and iterate over its characters, changing one character at a time according to the mutation possibilities.
5. If a new mutation is valid (in the bank), enqueue it with a mutation count incremented by one.
6. If we reach the end gene, return the mutation count.
7. If the queue is exhausted without finding the end gene, return -1.

By using this BFS approach, we explore all possible gene mutations in the shortest number of steps, ensuring the minimum number of mutations needed to achieve the end gene, if possible.

**Approach**

<!-- Describe your approach to solving the problem. -->
The solution uses Breadth-First Search (BFS), which is an algorithm for traversing or searching tree or graph data structures. It explores the neighbor nodes at the present depth prior to moving on to nodes at the next depth level. The implementation includes the following algorithms, data structures, and patterns:

1. Set: A set is initialized from the bank, which provides O(1) complexity for checking the existence of a gene string.
2. Queue (Deque): The deque data structure is used as a queue to implement BFS. Items are appended at one end and popped from the other end, mimicking a queue's First In, First Out (FIFO) behavior
3. Hash Map: A dictionary mp maps each character to the other three characters, indicating the possible mutations from one character. This is used to easily determine the viable mutations at any position of a gene string.
4. Level-by-Level Traversal: The algorithm traverses the graph level by level. It considers all gene strings that can be reached from the current gene string in a single mutation as neighbors and explores them in the BFS manner.
5. Early Stopping: If at any point the end gene is found during the exploration, the function immediately returns the number of mutations (steps) taken to reach this state.
6. Graph Pruning: To avoid revisiting gene strings and thus entering cycles, every time a new valid gene string is found in the bank, it is removed from the set. This ensures that each gene string is visited only once.

The implementation steps are as follows:

 1. Create a set of the gene bank to facilitate quick look-up.
 2. Initialize a deque with a tuple containing the start gene and an initial step count of 0.
 3. Define a mp dictionary representing the mutation map from each character to the other three possible characters.
 4. Start the BFS loop by popping an element from the queue:
 - For each character v in the current gene string t, loop through the possible characters j in mp[v] to generate new strings.
 - Construct a new gene string next by replacing the character at position i with j.
 - If next is found in the set, append it to the queue with the step count incremented and remove it from the set to prevent future visits.
5. Continue the loop until the queue is empty or the end gene is reached.

**Complexity**

- Time complexity: $$O(mn)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(m)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-genetic-mutation/solutions/6435309/)_

```python
class Solution0433_MinimumGeneticMutation_Approach1:
  def minMutation(self, startGene: str, endGene: str, bank: list[str]) -> int:
    bankSet = set(bank)
    if endGene not in bankSet:
      return -1

    kGenes = 'ACGT'
    q = collections.deque([startGene])
    step = 1
    while q:
      for _ in range(len(q)):
        wordList = list(q.popleft())
        for j, cache in enumerate(wordList):
          for c in kGenes:
            wordList[j] = c
            word = ''.join(wordList)
            if word == endGene:
              return step
            if word in bankSet:
              bankSet.remove(word)
              q.append(word)
          wordList[j] = cache
      step += 1
    return -1
```

### 🐍 Python 2: 🏆Leetcode 433 - Minimum Genetic Mutation — [`Solution0433_MinimumGeneticMutation_Approach2.py`](./Solution0433_MinimumGeneticMutation_Approach2.py)

#### 📝 Explanation

**Minimum Genetic Mutation | BFS + Level Order Traversal**

**Intuition**

We need to find the **minimum number of single-character mutations** required to transform `startGene` into `endGene`, where every intermediate gene must exist in the given `bank`.

Since each mutation changes exactly one character and has an equal cost of one operation, we can model this problem as an **unweighted graph**.

- Each valid gene represents a node.
- An edge exists between two genes if they differ by exactly one character.
- Each edge represents one mutation.
- Our goal is to find the shortest path from `startGene` to `endGene`.

**Breadth-First Search (BFS)** is suitable because it explores nodes level by level, ensuring that the first time we reach `endGene`, we have found the minimum number of mutations.

**Approach**

**1. Initialize BFS**

We initialize a queue containing `startGene`, a `visited` set to prevent revisiting genes, and a `mutations` counter starting at `0`.

The starting gene is marked as visited immediately to prevent it from being added to the queue again.

**2. Process BFS level by level**

We continue BFS while the queue contains genes.

Here, `length` stores the number of genes belonging to the current BFS level.

Each level represents genes reachable using the same number of mutations.

Processing exactly `length` genes ensures that newly discovered genes are processed in the next level rather than the current one.

**3. Check whether the target is reached**

For each gene removed from the queue:

Since BFS explores genes in increasing order of mutations, the first occurrence of `endGene` guarantees the minimum mutation count.

**4. Generate all possible single-character mutations**

Each gene contains exactly 8 characters, and each character can be one of:

We iterate through all 8 positions:

For each position, we try replacing the existing character with every possible character:

If the replacement character is identical to the current character, we skip it:

This ensures that every generated candidate differs from the current gene by exactly one character.

**5. Construct the mutated gene**

Since Python strings are immutable, we first convert the current gene into a list:

We then use `"".join(next_gene)` to reconstruct the mutated gene as a string.

**6. Validate the mutation and track visited genes**

A generated mutation is valid only when:

1. It exists in `bank`.
2. It has not already been visited.

Marking genes as visited when they are enqueued prevents duplicate processing and unnecessary exploration.

**7. Increment mutations after each BFS level**

After processing every gene in the current level:

This ensures that the mutation count increases once per BFS level rather than once per processed gene.

If the queue becomes empty without reaching `endGene`, no valid mutation sequence exists, so we return `-1`.

---

**Complexity**

Let:

- `B` = Number of genes in `bank`.
- `L = 8` = Length of each gene.
- `K = 4` = Number of possible characters.

**Time Complexity**

Each valid gene is added to the BFS queue at most once because of the `visited` set.

Therefore, BFS processes at most `B + 1` genes, including `startGene`.

For every processed gene:

- We iterate over `L` character positions.
- For each position, we try `K` possible characters.
- Constructing and joining a mutated gene takes `O(L)` time.
- Checking membership in `bank` takes `O(B × L)` time in the worst case because `bank` is a list and comparing two genes can take `O(L)` time.

Therefore, the worst-case time complexity is:

\[
O((B+1)\cdot L\cdot K\cdot (L+B\cdot L))
\]

Since `L = 8` and `K = 4` are constants:

\[
\boxed{O((B+1)^2)}
\]

For a nonempty bank, this is commonly expressed as **O(B²)**.

The quadratic dependence comes from using a list for `bank` membership checks. Converting `bank` into a set would reduce average-case membership lookup time.

**Space Complexity**

The `visited` set and BFS queue can each contain at most `B + 1` genes.

Each gene has a fixed length of 8 characters.

Therefore:

\[
\boxed{O(B+1)}
\]

This simplifies to **O(B)** for a nonempty bank.

---

**Key Takeaways**

- **BFS is optimal for finding the minimum number of mutations** because every mutation has an equal cost.
- **Each BFS level represents one mutation**, regardless of how many genes are processed at that level.
- **`length = len(queue)` separates the current BFS level from the next**, preventing newly discovered genes from being processed prematurely.
- **The `visited` set prevents cycles and duplicate processing**, ensuring each valid gene is explored at most once.
- **Every generated mutation must exist in `bank`** before being considered a valid transition.
- **The first time BFS reaches `endGene`, the minimum mutation count is guaranteed.**

_Explanation source: [original post](https://leetcode.com/problems/minimum-genetic-mutation/solutions/8588327/)_

```python
from collections import deque

class Solution0433_MinimumGeneticMutation_Approach2:
    def minMutation(self, startGene: str, endGene: str, bank: list[str]) -> int:

        queue = deque([startGene])
        visited = set()
        visited.add(startGene)
        mutations = 0

        while queue:

            length = len(queue)

            for i in range(length):

                curr_gene = queue.popleft()

                if curr_gene == endGene:

                    return mutations

                for j in range(8):

                    for char in ["A","C","G","T"]:

                        if curr_gene[j]==char:

                            continue

                        next_gene = list(curr_gene)
                        next_gene[j]=char

                        if (("".join(next_gene)) in bank) and (("".join(next_gene))) not in visited:

                            visited.add(("".join(next_gene)))
                            queue.append(("".join(next_gene)))

            mutations+=1

        return -1
```
