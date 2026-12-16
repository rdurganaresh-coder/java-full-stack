<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1424 — Diagonal Traverse II

### *Heaps & Priority Queues · Array, Sorting, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1424** | 🟡 Medium | Array, Sorting, Heap (Priority Queue) | [`Solution1424_DiagonalTraverseIi_Approach1.java`](./Solution1424_DiagonalTraverseIi_Approach1.java) · [`Solution1424_DiagonalTraverseIi_Approach2.java`](./Solution1424_DiagonalTraverseIi_Approach2.java) · [`Solution1424_DiagonalTraverseIi_Approach3.java`](./Solution1424_DiagonalTraverseIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/diagonal-traverse-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a 2D integer array `nums`, return _all elements of_`nums` _in diagonal order as shown in the below images_.

**Example 1:**

![](./images/lc_1424_diagonal_traverse_ii_img1.png)
    
    
    **Input:** nums = [[1,2,3],[4,5,6],[7,8,9]]
    **Output:** [1,4,2,7,5,3,8,6,9]
    

**Example 2:**

![](./images/lc_1424_diagonal_traverse_ii_img2.png)
    
    
    **Input:** nums = [[1,2,3,4,5],[6,7],[8],[9,10,11],[12,13,14,15,16]]
    **Output:** [1,6,2,8,7,3,9,4,12,10,5,13,11,14,15,16]
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i].length <= 10^5`
  * `1 <= sum(nums[i].length) <= 10^5`
  * `1 <= nums[i][j] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1424_DiagonalTraverseIi_Approach1.java`](./Solution1424_DiagonalTraverseIi_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach**

<!-- Describe your approach to solving the problem. -->
$$Initialization:$$
- Initialize a variable `count` to keep track of the total number of elements in the result array.
- Create an ArrayList of ArrayLists called `lists` to store the elements diagonally.

$$Traversing the Matrix Diagonally:$$
- Use two nested loops to traverse each element in the matrix `(nums)`.
- For each element at position `(i, j)`, calculate the diagonal index `idx` by adding `i` and `j`.
- If the size of lists is less than `idx + 1`, it means we are encountering a new diagonal, so add a new ArrayList to lists.
- Add the current element to the corresponding diagonal ArrayList in `lists`.
- Increment the `count` to keep track of the total number of elements.

$$Flattening Diagonal Lists to Result Array:$$
- Create an array `res` of size `count` to store the final result.
- Initialize an index `idx` to keep track of the position in the result array.

$$Flatten Diagonals in Reverse Order:$$
- Iterate over each diagonal ArrayList in `lists`.
- For each diagonal, iterate in reverse order and add the elements to the result array `(res)`.
- Increment the index `idx` for each added element.

$$Return Result Array:$$
- Return the final result array `res`.

**Complexity**

- Time complexity: `O(n)`
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: `O(n)`
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**If you like the solution please UPVOTE !!**

_Explanation source: [original post](https://leetcode.com/problems/diagonal-traverse-ii/solutions/4315204/)_

```java
import java.util.*;

public class Solution1424_DiagonalTraverseIi_Approach1 {
    public int[] findDiagonalOrder(List<List<Integer>> nums) {
        Map<Integer, List<Integer>> groups = new HashMap();
        int n = 0;
        for (int row = nums.size() - 1; row >= 0; row--) {
            for (int col = 0; col < nums.get(row).size(); col++) {
                int diagonal = row + col;
                if (!groups.containsKey(diagonal)) {
                    groups.put(diagonal, new ArrayList<Integer>());
                }
                
                groups.get(diagonal).add(nums.get(row).get(col));
                n++;
            }
        }
        
        int[] ans = new int[n];
        int i = 0;
        int curr = 0;
        
        while (groups.containsKey(curr)) {
            for (int num : groups.get(curr)) {
                ans[i] = num;
                i++;
            }
            
            curr++;
        }
        
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1424_DiagonalTraverseIi_Approach2.java`](./Solution1424_DiagonalTraverseIi_Approach2.java)

```java
import java.util.*;

public class Solution1424_DiagonalTraverseIi_Approach2 {
    public int[] findDiagonalOrder(List<List<Integer>> nums) {
        Queue<Pair<Integer, Integer>> queue = new LinkedList();
        queue.offer(new Pair(0, 0));
        List<Integer> ans = new ArrayList();
        
        while (!queue.isEmpty()) {
            Pair<Integer, Integer> p = queue.poll();
            int row = p.getKey();
            int col = p.getValue();
            ans.add(nums.get(row).get(col));
            
            if (col == 0 && row + 1 < nums.size()) {
                queue.offer(new Pair(row + 1, col));
            }
            
            if (col + 1 < nums.get(row).size()) {
                queue.offer(new Pair(row, col + 1));
            }
        }
        
        // Java needs conversion
        int[] result = new int[ans.size()];
        int i = 0;
        for (int num : ans) {
            result[i] = num;
            i++;
        }
        
        return result;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution1424_DiagonalTraverseIi_Approach3.java`](./Solution1424_DiagonalTraverseIi_Approach3.java)

```java
import java.util.*;

public class Solution1424_DiagonalTraverseIi_Approach3 {
    public int[] findDiagonalOrder(List<List<Integer>> nums) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        int n = 0;
        for(int i = nums.size()-1; i >= 0; i--){
            for(int j = 0; j < nums.get(i).size(); j++){
                n++;
                if(!map.containsKey(i+j)){
                    map.put(i+j, new ArrayList<>());
                }
                map.get(i+j).add(nums.get(i).get(j));
            }
        }
        int[] res = new int[n];
        int idx = 0;
        int curr = 0;
        while(map.containsKey(curr)){
            for(int num: map.get(curr)){
                res[idx] = num;
                idx++;
            }
            curr++;
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1424_DiagonalTraverseIi_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_1424_diagonal_traverse_ii/java/Solution1424_DiagonalTraverseIi_Approach1Test.java)
- [`Solution1424_DiagonalTraverseIi_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_1424_diagonal_traverse_ii/java/Solution1424_DiagonalTraverseIi_Approach2Test.java)
- [`Solution1424_DiagonalTraverseIi_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_1424_diagonal_traverse_ii/java/Solution1424_DiagonalTraverseIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
