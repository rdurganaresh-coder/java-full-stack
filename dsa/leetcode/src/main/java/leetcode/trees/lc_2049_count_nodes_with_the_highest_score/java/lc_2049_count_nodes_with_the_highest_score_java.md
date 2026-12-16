<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2049 — Count Nodes With the Highest Score

### *Trees & Tries · Array, Tree, Depth-First Search, Binary Tree, DP on Trees*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2049** | 🟡 Medium | Array, Tree, Depth-First Search, Binary Tree, DP on Trees | [`Solution2049_CountNodesWithTheHighestScore_Approach1.java`](./Solution2049_CountNodesWithTheHighestScore_Approach1.java) · [`Solution2049_CountNodesWithTheHighestScore_Approach2.java`](./Solution2049_CountNodesWithTheHighestScore_Approach2.java) | [Open Problem](https://leetcode.com/problems/count-nodes-with-the-highest-score/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a **binary** tree rooted at `0` consisting of `n` nodes. The nodes are labeled from `0` to `n - 1`. You are given a **0-indexed** integer array `parents` representing the tree, where `parents[i]` is the parent of node `i`. Since node `0` is the root, `parents[0] == -1`.

Each node has a **score**. To find the score of a node, consider if the node and the edges connected to it were **removed**. The tree would become one or more **non-empty** subtrees. The **size** of a subtree is the number of the nodes in it. The **score** of the node is the **product of the sizes** of all those subtrees.

Return _the**number** of nodes that have the **highest score**_.

**Example 1:**

![example-1](./images/lc_2049_count_nodes_with_the_highest_score_img1.png)
    
    
    **Input:** parents = [-1,2,0,2,0]
    **Output:** 3
    **Explanation:**
    - The score of node 0 is: 3 * 1 = 3
    - The score of node 1 is: 4 = 4
    - The score of node 2 is: 1 * 1 * 2 = 2
    - The score of node 3 is: 4 = 4
    - The score of node 4 is: 4 = 4
    The highest score is 4, and three nodes (node 1, node 3, and node 4) have the highest score.
    

**Example 2:**

![example-2](./images/lc_2049_count_nodes_with_the_highest_score_img2.png)
    
    
    **Input:** parents = [-1,2,0]
    **Output:** 2
    **Explanation:**
    - The score of node 0 is: 2 = 2
    - The score of node 1 is: 2 = 2
    - The score of node 2 is: 1 * 1 = 1
    The highest score is 2, and two nodes (node 0 and node 1) have the highest score.
    

**Constraints:**

  * `n == parents.length`
  * `2 <= n <= 10^5`
  * `parents[0] == -1`
  * `0 <= parents[i] <= n - 1` for `i != 0`
  * `parents` represents a valid binary tree.

---

## ☕ Java Solutions

### 💡 Approach 1: Simple Beginner Friendly Optimized Recursive Solution — [`Solution2049_CountNodesWithTheHighestScore_Approach1.java`](./Solution2049_CountNodesWithTheHighestScore_Approach1.java)

#### 📝 Explanation

**Intuition**

This problem is certainly tricky but not very tough that we can't think of a simple straighforward solution. We are provided an Array of parents of each node called parents. We can try to create the Binary Tree by mapping each node to its parent according to parents array. Then we can traverse the tree using classical DFS(Post-Order Traversal) and score after each node removed = count of its left and right subtree sizes * remaining nodes when this whole subtree is removed.

**Approach**

**Step 1 : Creating the Tree**
Create a TreeNode array of same length as parents length say tree. Traverse the array once and initialize each node. Again traverse the array starting from index 1 because index 0 is given to be -1 means it is the root. For the ith node its parent is parent[i], hence check if tree[parents[i]].left == null or not. If its left child exists then map the current node to parent's right otherwise to left : tree[parents[i]].right = tree[i] otherwise tree[parents[i]].left = tree[i].

**Step 2 : Calculating the Scores**
We need to be careful of the constraints hence we take a long array to store the scores. We know the size of tree = length of parents array. We traverse the tree using Post-Order Traversal(DFS) : we create a function that returns int (count) , it is almost same as normal counting function that counts the size of tree. We calculate leftCount and rightCount recursively, currentCount = leftCount + rightCount + 1. Score of current node = leftCount * rightCount * (size - currCount). We need to be careful that if the node is leaf or it's one of subtrees is null then leftCount or rightCount will be 0 then it will make whole product as 0 , also for root node size - currCount = 0 . Therefore we check if each of them is 0 or not if 0 we replace with 1 otherwise we use the actual value. Then finally we typecaste it to long and store in score array. Then we return currCount as done in counting nodes.

**Step 3 : Counting the nodes**
Now we have the scores array we simply find out its largest element using findMax function (Simply iterate using for loop), then use a count variable and iterate again to get the count of largest element and return it as the answer.

**Complexity**

- Time complexity:
O(n) : Single Post-Order traversal + creating tree(linear iteration) + counting max(linear iteration) -> Overall Linear Time

- Space complexity:
O(n) : We create a Binary Tree of n nodes + use an array of length n to store scores

_Explanation source: [original post](https://leetcode.com/problems/count-nodes-with-the-highest-score/solutions/7453591/)_

```java
import java.util.*;

public class Solution2049_CountNodesWithTheHighestScore_Approach1 {
    public int countHighestScoreNodes(int[] parents) {
        TreeNode root = create(parents); // create the Tree
        long[] score = new long[parents.length];// array to store the score
        scores(root, score, parents.length);// count scores

        long max = findMax(score);// find maximum score
        int count = 0;
        for(long n : score){// count the occurances of maximum score
            if(n==max){
                count++;
            }
        }
        return count;
    }
   // Creating the binary tree
    private TreeNode create(int[] arr){
        TreeNode[] tree = new TreeNode[arr.length];
        for(int i=0; i<arr.length; i++){
            tree[i] = new TreeNode(i);
        }
        for(int i=1; i<arr.length; i++){
            if(tree[arr[i]].left==null){
                tree[arr[i]].left = tree[i];
            } else {
                tree[arr[i]].right = tree[i];
            }
        }
        return tree[0];
    }
   // Compute scores using DFS
    private int scores(TreeNode root, long[] arr, int size){
        if(root==null){// base case
            return 0;
        }
        int leftCount = scores(root.left, arr, size);
        int rightCount = scores(root.right, arr, size);
        int currCount = leftCount + rightCount + 1;
        arr[root.val] = 1L * (leftCount!=0?leftCount:1) * (rightCount!=0?rightCount:1) * (size - currCount!=0?size - currCount:1); // formula to calculate score
        return currCount;
    }
    // calculate maximum score
    private long findMax(long[] arr){
        long max = -1;
        for(long n : arr){
            max = Math.max(max, n);
        }
        return max;
    }
}
```

### 💡 Approach 2: From brute force to optimized code — [`Solution2049_CountNodesWithTheHighestScore_Approach2.java`](./Solution2049_CountNodesWithTheHighestScore_Approach2.java)

#### 📝 Explanation

**Intuition**

Brute force then optimised

**Approach**

Creating tree then diffrent cases for each nodes

**Brute force Code**

**Optimised Code**

_Explanation source: [original post](https://leetcode.com/problems/count-nodes-with-the-highest-score/solutions/6771680/)_

```java
import java.util.*;

public class Solution2049_CountNodesWithTheHighestScore_Approach2 {
    class TreeNode{
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int val){
            this.val=val;
            this.left=left;
            this.right=right;
        }
    }
    public int size(TreeNode root){
        if(root==null) return 0;
        else return 1+size(root.left)+size(root.right);
    }
    Map<Long,Integer> mp1=new HashMap<>();
    public void f(TreeNode root,int n){
        if(root==null) return;
        if(root.left==null && root.right==null){
            mp1.put((long)n-1,mp1.getOrDefault((long)n-1,0)+1);
            return;
        }
        int s1=size(root.left);
        int s2=size(root.right);
        int rem=n-s1-s2-1;
        long pro=1;
        if(s1!=0) pro*=s1;
        if(s2!=0) pro*=s2;
        if(rem!=0) pro*=rem;
        mp1.put(pro,mp1.getOrDefault(pro,0)+1);
        f(root.left,n);
        f(root.right,n);
    }
    public int countHighestScoreNodes(int[] par) {
        int n=par.length;
        TreeNode root=new TreeNode(0);
        Map<Integer,List<Integer>> mp=new HashMap<>();
        for(int i=1;i<n;i++){
            if(!mp.containsKey(par[i])){
                List<Integer> l=new ArrayList<>();
                l.add(i);
                mp.put(par[i],l);
            }
            else{
                List<Integer> l=mp.get(par[i]);
                l.add(i);
                mp.put(par[i],l);
            }
        }
        TreeNode newRoot=root;
        Queue<TreeNode> q=new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            TreeNode x=q.poll();
            if(mp.containsKey(x.val)){
                List<Integer> l=mp.get(x.val);
                if(l.size()==1){
                    x.left=new TreeNode(l.get(0));
                    q.add(x.left);
                }
                else if(l.size()==2){
                    x.left=new TreeNode(l.get(0));
                    x.right=new TreeNode(l.get(1));
                    q.add(x.left);
                    q.add(x.right);
                }
            }            
        }
        long pro=1;
        int l=size(root.left);
        int r=size(root.right);
        if(l!=0) pro*=l;
        if(r!=0) pro*=r;
        mp1.put(pro,mp1.getOrDefault(pro,0)+1);
        f(newRoot.left,n);
        f(newRoot.right,n);
        long max=0;
        int ans=0;
        for(var e:mp1.keySet()){
            if(max<e){
                max=Math.max(max,e);
                ans=mp1.get(e);
            }
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2049_CountNodesWithTheHighestScore_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2049_count_nodes_with_the_highest_score/java/Solution2049_CountNodesWithTheHighestScore_Approach1Test.java)
- [`Solution2049_CountNodesWithTheHighestScore_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2049_count_nodes_with_the_highest_score/java/Solution2049_CountNodesWithTheHighestScore_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
