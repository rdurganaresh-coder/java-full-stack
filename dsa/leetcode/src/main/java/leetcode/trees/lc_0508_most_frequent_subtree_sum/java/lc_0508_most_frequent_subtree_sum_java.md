<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #508 — Most Frequent Subtree Sum

### *Trees & Tries · Hash Table, Tree, Depth-First Search, Binary Tree, DP on Trees*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#508** | 🟡 Medium | Hash Table, Tree, Depth-First Search, Binary Tree, DP on Trees | [`Solution0508_MostFrequentSubtreeSum_Approach1.java`](./Solution0508_MostFrequentSubtreeSum_Approach1.java) · [`Solution0508_MostFrequentSubtreeSum_Approach2.java`](./Solution0508_MostFrequentSubtreeSum_Approach2.java) | [Open Problem](https://leetcode.com/problems/most-frequent-subtree-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, return the most frequent **subtree sum**. If there is a tie, return all the values with the highest frequency in any order.

The **subtree sum** of a node is defined as the sum of all the node values formed by the subtree rooted at that node (including the node itself).

**Example 1:**

![](./images/lc_0508_most_frequent_subtree_sum_img1.jpg)
    
    
    **Input:** root = [5,2,-3]
    **Output:** [2,-3,4]
    

**Example 2:**

![](./images/lc_0508_most_frequent_subtree_sum_img2.jpg)
    
    
    **Input:** root = [5,2,-5]
    **Output:** [2]
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^4]`.
  * `-10^5 <= Node.val <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0508_MostFrequentSubtreeSum_Approach1.java`](./Solution0508_MostFrequentSubtreeSum_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Runtime: 3 ms, faster than 96.41% of Java online submissions for Most Frequent Subtree Sum.
Memory Usage: 39 MB, less than 95.83% of Java online submissions for Most Frequent Subtree Sum.**

_Explanation source: [original post](https://leetcode.com/problems/most-frequent-subtree-sum/solutions/1339198/)_

```java
import java.util.*;

public class Solution0508_MostFrequentSubtreeSum_Approach1 {
    private HashMap<Integer, Integer> sumFreq = new HashMap<Integer, Integer>();
    private Integer maxFreq = 0;
    
    private int findTreeSum(TreeNode root) {
        if (root == null) {
            return 0;
        }
        // Current root's tree's sum.
        return root.val + findTreeSum(root.left) + findTreeSum(root.right);
    }
    
    private void preOrderTraversal(TreeNode root) {
        if (root == null) {
            return;
        }
        
        // Find current node's tree's sum.
        int currSum = findTreeSum(root);
        sumFreq.put(currSum, sumFreq.getOrDefault(currSum, 0) + 1);
        maxFreq = Math.max(maxFreq, sumFreq.get(currSum));
        
        // Iterate on left and right subtrees and find their sums.
        preOrderTraversal(root.left);
        preOrderTraversal(root.right);
    }
    
    public int[] findFrequentTreeSum(TreeNode root) {
        // Traverse on all nodes one by one, and find it's tree's sum.
        preOrderTraversal(root);
        
        List<Integer> ansList = new ArrayList<Integer>(); 
        for (Map.Entry<Integer, Integer> mapElement : sumFreq.entrySet()) {
            Integer sum = mapElement.getKey();
            Integer freq = mapElement.getValue();
            
            if (freq == maxFreq) {
                ansList.add(sum);
            }
        }
        
        int maxFreqSums[] = new int[ansList.size()];
        for (int i = 0; i < ansList.size(); i++) {
            maxFreqSums[i] =  ansList.get(i).intValue();
        }
        
        return maxFreqSums;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0508_MostFrequentSubtreeSum_Approach2.java`](./Solution0508_MostFrequentSubtreeSum_Approach2.java)

```java
import java.util.*;

public class Solution0508_MostFrequentSubtreeSum_Approach2 {
    private HashMap<Integer, Integer> sumFreq = new HashMap<Integer, Integer>();
    private Integer maxFreq = 0;
    
    private int subtreeSum(TreeNode root) {
        if (root == null) {
            return 0;
        }
        
        // Get left and right subtree's sum.
        int leftSubtreeSum = subtreeSum(root.left);
        int rightSubtreeSum = subtreeSum(root.right);

        // Use child's tree's sums to get current root's tree's sum
        int currSum = root.val + leftSubtreeSum + rightSubtreeSum;
        
        sumFreq.put(currSum, sumFreq.getOrDefault(currSum, 0) + 1);
        maxFreq = Math.max(maxFreq, sumFreq.get(currSum));
        return currSum;
    }
    
    public int[] findFrequentTreeSum(TreeNode root) {
        // Traverse on all nodes one by one, and find it's tree's sum.
        subtreeSum(root);
        
        List<Integer> ansList = new ArrayList<Integer>(); 
        for (Map.Entry<Integer, Integer> mapElement : sumFreq.entrySet()) {
            Integer sum = mapElement.getKey();
            Integer freq = mapElement.getValue();
            
            if (freq == maxFreq) {
                ansList.add(sum);
            }
        }
        
        int maxFreqSums[] = new int[ansList.size()];
        for (int i = 0; i < ansList.size(); i++) {
            maxFreqSums[i] =  ansList.get(i).intValue();
        }
        
        return maxFreqSums;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0508_MostFrequentSubtreeSum_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0508_most_frequent_subtree_sum/java/Solution0508_MostFrequentSubtreeSum_Approach1Test.java)
- [`Solution0508_MostFrequentSubtreeSum_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0508_most_frequent_subtree_sum/java/Solution0508_MostFrequentSubtreeSum_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
