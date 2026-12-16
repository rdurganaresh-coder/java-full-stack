<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1305 — All Elements in Two Binary Search Trees

### *Trees & Tries · Tree, Depth-First Search, Binary Search Tree, Sorting, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1305** | 🟡 Medium | Tree, Depth-First Search, Binary Search Tree, Sorting, Binary Tree | [`Solution1305_AllElementsInTwoBinarySearchTrees.java`](./Solution1305_AllElementsInTwoBinarySearchTrees.java) | [Open Problem](https://leetcode.com/problems/all-elements-in-two-binary-search-trees/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two binary search trees `root1` and `root2`, return _a list containing all the integers from both trees sorted in**ascending** order_.

**Example 1:**

![](./images/lc_1305_all_elements_in_two_binary_search_trees_img1.png)
    
    
    **Input:** root1 = [2,1,4], root2 = [1,0,3]
    **Output:** [0,1,1,2,3,4]
    

**Example 2:**

![](./images/lc_1305_all_elements_in_two_binary_search_trees_img2.png)
    
    
    **Input:** root1 = [1,null,8], root2 = [8,1]
    **Output:** [1,1,8,8]
    

**Constraints:**

  * The number of nodes in each tree is in the range `[0, 5000]`.
  * `-10^5 <= Node.val <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1305_AllElementsInTwoBinarySearchTrees.java`](./Solution1305_AllElementsInTwoBinarySearchTrees.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Let\'s try to this problem Understand with an example :-

* The 1st way is get the values in an array and **sort that array.**
So, as per given example how we get the value in array is by traversing. So, we will use **InOrder traversal** to traverse the tree and get the values, so after traversing both **root1 tree & root2 tree**. In our array we will have : **[4,7,9,8, 10, 12, 2,3,4,5,6]**
But the problem in this is it\'s Time Complexity which we will get some where around - **BigO( M + N + (M + N)log(M + N))** = **BigO((M + N)log(M + N))**

* The 2nd way to solve this problem is we will traverse **InOrderly** and store the value of **root1 tree in different array** & **root2 tree value in another array**. So, by doing that in our 2 arrays we will have something like : **arr1 = [4,7,9,8,10,12] & arr2 = [2,3,4,5,6]**. Now what we have to do is, compare there values and **merge them in another array**. We will get our `answer`
In this Algorithm Time Complexity will be **BigO((M + N) + (M + N)) = BigO(M + N)**
So, you can do it in that way as well.

`But to solve the problem we will use more optimize way instead of using Arrays, we will use Stack`

So, First we will create `2 stacks`, one is for **root1** & another is for **root2**. We will traverse **Inorderly** and fill the stack
* If  we traverse first on **root1 tree on it\'s left**. So in our stack1 we will have **[10, 7, 4]** and after that the current pointer has reach null
* Similarly, we will traverse on **root2 tree on it\'s left**. So in our stack2 we will have **[5, 3, 2]** and after that the current pointer has reach null
* Now, we will stop and compare there top values which one is smaller so, **2 is smaller then 4**, we will put **2 in our answer list i.e. [2]** and **pop it from stack2**
* Again we compare **3 with 4 as 3 is smaller**, put **3 in our answer list i.e. [2,3]** and **pop it from stack2**
* Now we put **4 from root2** into our stack2 i.e **[5,4]** and compare with **stack2 top value with stack1** they both are similar. So, let\'s say now we **pop 4 from stack1** and **put in our answer list i.e. [2,3,4]**
* Now we will compare **7 from stack1 with 4 from stack2** as 4 is smaller, add it into our **answer list i.e. [2,3,4,4]** and **pop 4 from stack2**
* Next comparison will be b/w **7 & 5. 5 is smaller** add it into our **answer list i.e. [2,3,4,4,5]** and **pop 5 from stack2**
* Next we will insert **6 in our stack2** and compare **6 with 7**. So, **6 is smaller** add it into our **answer list i.e. [2,3,4,4,5,6]** and **pop 6 from stack2**
* So, `6 left is null and right is null as well. It\'s done`
* In our **stack1 we have [10, 7]** we will **pop 7 from stack1** & add it into our **answer list i.e. [2,3,4,4,5,7]**
* Now going to **7 right, put 9 in stack and 8 as well**. as we reach **leaf node we stop** and compare **stack1 top value with stack2**. As, **stack2 is already empty** no need to compare.
* Just simply **add 8** in our **answer list i.e. [2,3,4,4,5,7,8]** and **pop 8 from stack1**
* Moving to **9**, it\'s right is null simply add it into our **answer list i.e. [2,3,4,4,5,7,8,9]** and **pop 9 from stack1**
* Next is **10**, in our **stack just pop it** & add it into our **answer list i.e. [2,3,4,4,5,7,8,9,10]** Now we push it\'s right into stack1
* **I.e. 12** as 12 is **leaf node**. We will **stop and pop 12 add** it into our **answer list i.e. [2,3,4,4,5,7,8,9,10,12]**
* We are done and our `final result is :- [2,3,4,4,5,7,8,9,10,12]`

So, here in the given time a stack is holding at Max 3 elements which is proportional to depth of the tree
**Time Complexity is BigO(M + N) and Space complexity is BigO(H1 + H2)**
This is just a slight optimisation and making algorithm a bit more elegant.

*I hope you got the point.* **Let\'s code it:**

*code each line explained :* `Similar for C++, Java, Python` **{Only Synatx Difference}** approach same
* Step - 1

* Step - 2

* Final Step

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/all-elements-in-two-binary-search-trees/solutions/1720210/)_

```java
import java.util.*;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
public class Solution1305_AllElementsInTwoBinarySearchTrees {
    public List<Integer> getAllElements(TreeNode root1, TreeNode root2) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1305_AllElementsInTwoBinarySearchTreesTest.java`](../../../../../../test/java/leetcode/trees/lc_1305_all_elements_in_two_binary_search_trees/java/Solution1305_AllElementsInTwoBinarySearchTreesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
