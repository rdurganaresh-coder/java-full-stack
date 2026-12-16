<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #433 — Minimum Genetic Mutation

### *Strings · Hash Table, String, Breadth-First Search, Bidirectional Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#433** | 🟡 Medium | Hash Table, String, Breadth-First Search, Bidirectional Search | [`Solution0433_MinimumGeneticMutation_Approach1.java`](./Solution0433_MinimumGeneticMutation_Approach1.java) · [`Solution0433_MinimumGeneticMutation_Approach2.java`](./Solution0433_MinimumGeneticMutation_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-genetic-mutation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: JAVA easy to understand approach: beats 100% of other submissions' runtime. — [`Solution0433_MinimumGeneticMutation_Approach1.java`](./Solution0433_MinimumGeneticMutation_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->
A map that holds the Strings and the number of mutations until I get them. (-1) means haven't gotten there yet.
a basic "BFS" traversal (using queue) over the bank (with the restrictions of the problem). Meaning that for each String in the bank I check if the number Of Differences between the current and the bank's String is equal to one AND also that I haven't visited it yet -> enter this String into the queue and updates map to be equal to the current number of mutations + 1.
if haven't found solution and queue is empty return -1.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(n^2)
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(n)

_Explanation source: [original post](https://leetcode.com/problems/minimum-genetic-mutation/solutions/6266917/)_

```java
import java.util.*;

public class Solution0433_MinimumGeneticMutation_Approach1 {
    public int minMutation(String startGene, String endGene, String[] bank) {
        Map<String, Integer> map = new HashMap<>();
        for(String s : bank){
            map.put(s, -1);
        }
        map.put(startGene, 0);
        Queue<String> queue = new LinkedList<>();
        queue.offer(startGene);
        while(!queue.isEmpty()){
            String curr = queue.poll();
            int numOfMutations = map.get(curr);
            if(curr.equals(endGene)){
                return numOfMutations;
            }

            for(String s : bank){
                if(map.get(s) == -1 && numOfDifferences(curr, s) == 1){
                    map.put(s, numOfMutations +1);
                    queue.offer(s);
                }
            }
        }
        return -1;
    }

    public static int numOfDifferences(String s1, String s2){
        char[] chars1 = s1.toCharArray();
        char[] chars2 = s2.toCharArray();
        int numOfDifferences = 0;
        for(int i = 0; i < s1.length(); i++){
            if (chars1[i] != chars2[i])
                numOfDifferences++;
        }
        return numOfDifferences;
    }
}
```

### 💡 Approach 2: 🧬 If You Know BFS, You Already Know This Problem | Here's Why — [`Solution0433_MinimumGeneticMutation_Approach2.java`](./Solution0433_MinimumGeneticMutation_Approach2.java)

#### 📝 Explanation

**💡 Intuition**

Okay so here's the thing, this problem *looks* like some fancy biology stuff, but it's literally just Word Ladder wearing a lab coat. Once you see that, it's game over.

Here's what's actually happening:
- You start with one gene string
- You want to reach another gene string
- You can only change **one character at a time**
- And every step you take? It has to be a valid gene sitting in the bank. No made-up mutations allowed.

> Now think about it, we need the **shortest** path from A to B, and every step costs the same (one mutation). What algorithm do we reach for when we hear "shortest path in an unweighted graph"?

**BFS. Every. Single. Time.**

**Why does BFS work here?**

Picture each valid gene as a node. Two genes are neighbors if they differ by just one character. We're basically exploring a graph where:
- Nodes = valid genes
- Edges = one-character difference

BFS goes level by level. Level 1 = all genes one mutation away. Level 2 = two mutations away. And so on.

So the moment we hit `endGene`, we know we took the shortest route. No need to check other paths. First arrival = minimum mutations. Done.

---

**🎯 Approach**

1. **Early Exit**: If `endGene` isn't in bank → impossible, return `-1`

2. **BFS Setup**:
   - Queue holds genes to explore
   - Use the bank as a visited set (remove genes as we use them)

3. **For each gene, try ALL possible mutations**:
   - 8 positions × 4 possible characters = 32 potential neighbors
   - Only keep mutations that exist in the bank

4. **Level-by-level BFS**:
   - Each level = one mutation step
   - First time we see `endGene` = minimum mutations found!

**Visual Walkthrough**

---

**📊 Complexity Analysis**

- **Time Complexity:** $$O(B \times 8 \times 4) = O(B)$$
  B = bank size. Each gene: check 8 positions × 4 chars. Since gene length (8) and charset (4) are constants!

- **Space Complexity:** $$O(B)$$
  HashSet for bank + Queue can hold at most B genes

---

**🖥️ Code**

---

**🔑 Key Insights**

| Concept | Why It Matters |
|---------|----------------|
| **BFS = Shortest Path** | Guarantees minimum mutations (level = distance) |
| **Bank as Visited Set** | Elegant trick - remove used genes to avoid cycles |
| **Early Exit** | If `endGene` not in bank, don't waste time! |
| **Generate Neighbors** | 8 positions × 4 chars = all possible next states |

---

**🎓 Similar Problems to Practice**

- [127. Word Ladder](https://leetcode.com/problems/word-ladder/) - Same pattern, 26 chars instead of 4
- [752. Open the Lock](https://leetcode.com/problems/open-the-lock/) - BFS with state transitions
- [863. All Nodes Distance K](https://leetcode.com/problems/all-nodes-distance-k-in-binary-tree/) - BFS for shortest distance

_Explanation source: [original post](https://leetcode.com/problems/minimum-genetic-mutation/solutions/7431617/)_

```java
import java.util.*;

public class Solution0433_MinimumGeneticMutation_Approach2 {
    public int minMutation(String startGene, String endGene, String[] bank) {
        // 📌 STEP 1: Build gene bank set for O(1) lookup
        Set<String> geneBank = new HashSet<>(Arrays.asList(bank));
        
        // Early exit: if target doesn't exist, impossible!
        if (!geneBank.contains(endGene)) {
            return -1;
        }

        char[] mutations = {'A', 'C', 'G', 'T'};
        int mutationCount = 0;
        
        // 📌 STEP 2: BFS Setup
        Queue<String> queue = new LinkedList<>();
        queue.add(startGene);
        
        // 📌 STEP 3: Level-by-level BFS
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            
            for (int i = 0; i < levelSize; i++) {
                String gene = queue.poll();
                
                // Found the target!
                if (gene.equals(endGene)) {
                    return mutationCount;
                }

                // 📌 STEP 4: Try all possible single-char mutations
                StringBuilder currGene = new StringBuilder(gene);
                for (int index = 0; index < 8; index++) {
                    char original = currGene.charAt(index);
                    
                    for (char mutation : mutations) {
                        currGene.setCharAt(index, mutation);
                        String nextGene = currGene.toString();
                        
                        // Valid mutation found in bank?
                        if (geneBank.contains(nextGene)) {
                            queue.add(nextGene);
                            geneBank.remove(nextGene); // Mark as visited
                        }
                    }
                    currGene.setCharAt(index, original); // Restore
                }
            }
            mutationCount++; // Completed one level = one mutation
        }

        return -1; // No path found
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0433_MinimumGeneticMutation_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0433_minimum_genetic_mutation/java/Solution0433_MinimumGeneticMutation_Approach1Test.java)
- [`Solution0433_MinimumGeneticMutation_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0433_minimum_genetic_mutation/java/Solution0433_MinimumGeneticMutation_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
