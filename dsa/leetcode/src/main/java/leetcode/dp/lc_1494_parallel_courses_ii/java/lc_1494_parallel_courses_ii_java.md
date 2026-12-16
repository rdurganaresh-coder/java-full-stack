<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1494 — Parallel Courses II

### *Dynamic Programming · Dynamic Programming, Bit Manipulation, Graph Theory, Bitmask, Directed Acyclic Graph*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1494** | 🔴 Hard | Dynamic Programming, Bit Manipulation, Graph Theory, Bitmask, Directed Acyclic Graph | [`Solution1494_ParallelCoursesIi.java`](./Solution1494_ParallelCoursesIi.java) | [Open Problem](https://leetcode.com/problems/parallel-courses-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n`, which indicates that there are `n` courses labeled from `1` to `n`. You are also given an array `relations` where `relations[i] = [prevCourse_i, nextCourse_i]`, representing a prerequisite relationship between course `prevCourse_i` and course `nextCourse_i`: course `prevCourse_i` has to be taken before course `nextCourse_i`. Also, you are given the integer `k`.

In one semester, you can take **at most** `k` courses as long as you have taken all the prerequisites in the **previous** semesters for the courses you are taking.

Return _the**minimum** number of semesters needed to take all courses_. The testcases will be generated such that it is possible to take every course.

**Example 1:**

![](./images/lc_1494_parallel_courses_ii_img1.png)
    
    
    **Input:** n = 4, relations = [[2,1],[3,1],[1,4]], k = 2
    **Output:** 3
    **Explanation:** The figure above represents the given graph.
    In the first semester, you can take courses 2 and 3.
    In the second semester, you can take course 1.
    In the third semester, you can take course 4.
    

**Example 2:**

![](./images/lc_1494_parallel_courses_ii_img2.png)
    
    
    **Input:** n = 5, relations = [[2,1],[3,1],[4,1],[1,5]], k = 2
    **Output:** 4
    **Explanation:** The figure above represents the given graph.
    In the first semester, you can only take courses 2 and 3 since you cannot take more than two per semester.
    In the second semester, you can take course 4.
    In the third semester, you can take course 1.
    In the fourth semester, you can take course 5.
    

**Constraints:**

  * `1 <= n <= 15`
  * `1 <= k <= n`
  * `0 <= relations.length <= n * (n-1) / 2`
  * `relations[i].length == 2`
  * `1 <= prevCourse_i, nextCourse_i <= n`
  * `prevCourse_i != nextCourse_i`
  * All the pairs `[prevCourse_i, nextCourse_i]` are **unique**.
  * The given graph is a directed acyclic graph.

---

## ☕ Java Solutions

### 💡 Approach 1: Dynamic Programming with Bitmasking [Easy to understand]  — [`Solution1494_ParallelCoursesIi.java`](./Solution1494_ParallelCoursesIi.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

What is a "**state**" in bitmask DP?

A state is just a way of describing "where you are" in the problem.

In bitmask DP, the bitmask is used to encode which courses have already been completed.

Example: n = 4 courses → bitmask of 4 bits.

0000 → no courses done

0101 → courses 0 and 2 done

1111 → all courses done

So the state here = **{subset of completed courses}.**

**Approach**

<!-- Describe your approach to solving the problem. -->

      Key Ideas:
      ----------
      1. State Representation:
         - Use a bitmask (currentMask) to represent which courses have been completed.
           Example for n=4:
             0000 -> no course done
             1010 -> courses {1, 3} done
            1111 -> all courses done (goal state)

      2. Transition:
         - At each state, find all "available courses" (indegree = 0 and not yet taken).
         - From these, we can take up to 'k' courses in the current semester.
         - This leads to new states where these courses are marked done, and their children’s indegree decreases.

      3. Recursion:
        - For each state (bitmask), recursively explore all possible choices of available courses.
        - Each recursive call represents "one more semester".

     4. DP + Memoization:
         - cache[currentMask] stores the minimum semesters needed if the completed set = currentMask.
          - This avoids recomputation for the same subset of completed courses.

    5. Base Case:
        - If all courses are completed (mask == (1 << n) - 1), return 0 (no more semesters needed).

**Complexity**

- **Time complexity:** Luckily every inDegree state is a representation of a mask and won't differ for any existing mask. Breaking down the problem:
        i) Create a mask for every possible state. O(2^n)
        ii) Generate a combination pair for every set of states. O(C(n,k))
        iii) Create a new inDegree array for each possible state. O(n)
    So probable time Complexity: O(2^n * C(n, k) * n)
C(n, k) can be max 6435 (15C7 or 15C8)

<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(2^n + k * C(n, k))
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/parallel-courses-ii/solutions/7125637/)_

```java
import java.util.*;

public class Solution1494_ParallelCoursesIi {
    private List<List<Integer>> graph;
    int []inDegree;
    int []cache;
    private void buildGraph(int n, int [][]relations) {
        for(int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for(int []relation : relations) {
            int from = relation[0] - 1, to = relation[1] - 1;
            inDegree[to] += 1;
            graph.get(from).add(to);
        }
    }

    List<List<Integer>> kCombinations;
    // Generates K combinations for courses
    private void generateKCombinations(int index, List<Integer> courses, int k, List<Integer> buckets) {
        if(k >= courses.size()) { kCombinations.add(new ArrayList<>(courses)); return; }
        if(buckets.size() == k) { kCombinations.add(new ArrayList<>(buckets)); return; }
        
        for(int i = index; i < courses.size(); i += 1) {
            buckets.add(courses.get(i));
            generateKCombinations(i + 1, courses, k, buckets);
            buckets.remove(buckets.size() - 1);
        } 
    }

    private int minNumberOfSemesters(int currentMask, int []inDegree, int n, int k) {
        // Base case: none of the courses are available
        if((currentMask + 1) == (1 << n)) return 0;
        if(cache[currentMask] != -1) return cache[currentMask];
        List<Integer> availableCourses = new ArrayList<>();
        for(int i = 0; i < n; i += 1) {
            // if course is available and inDegree is 0
            if(inDegree[i] == 0 && ((currentMask >> i) & 1) == 0) {  availableCourses.add(i); }
        }
        int minSemesters = Integer.MAX_VALUE;
        kCombinations = new ArrayList<>();
        generateKCombinations(0, availableCourses, k, new ArrayList<>());
        for(List<Integer> combinations : kCombinations) {
            int newMask = currentMask;
            int []newIndegree = new int[n];
            for(int i = 0; i < n; i += 1) { newIndegree[i] = inDegree[i]; }
            for(int combination : combinations) {
                newMask |= (1 << combination);
                for(int child : graph.get(combination)) {
                    newIndegree[child] -= 1;
                }
            }
            minSemesters = Math.min(minSemesters, 1 + minNumberOfSemesters(newMask, newIndegree, n, k));
        }
        return cache[currentMask] = minSemesters;
    }



    public int minNumberOfSemesters(int n, int[][] relations, int k) {
        graph = new ArrayList<>();
        inDegree = new int[n];
        cache = new int[1 << n];
        Arrays.fill(cache, -1);
        buildGraph(n, relations);
        int currentMask = 0; // 0 => all courses are available
        return minNumberOfSemesters(currentMask, inDegree, n, k);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1494_ParallelCoursesIiTest.java`](../../../../../../test/java/leetcode/dp/lc_1494_parallel_courses_ii/java/Solution1494_ParallelCoursesIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
