<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #608 — Tree Node

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#608** | 🟡 Medium | Database | [`Solution0608_TreeNode.sql`](./Solution0608_TreeNode.sql) | [Open Problem](https://leetcode.com/problems/tree-node/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `Tree`
    
    
    +-------------+------+
    | Column Name | Type |
    +-------------+------+
    | id          | int  |
    | p_id        | int  |
    +-------------+------+
    id is the column with unique values for this table.
    Each row of this table contains information about the id of a node and the id of its parent node in a tree.
    The given structure is always a valid tree.
    

Each node in the tree can be one of three types:

  * **"Leaf"** : if the node is a leaf node.
  * **"Root"** : if the node is the root of the tree.
  * **"Inner"** : If the node is neither a leaf node nor a root node.



Write a solution to report the type of each node in the tree.

Return the result table in **any order**.

The result format is in the following example.

**Example 1:**

![](./images/lc_0608_tree_node_img1.jpg)
    
    
    **Input:** 
    Tree table:
    +----+------+
    | id | p_id |
    +----+------+
    | 1  | null |
    | 2  | 1    |
    | 3  | 1    |
    | 4  | 2    |
    | 5  | 2    |
    +----+------+
    **Output:** 
    +----+-------+
    | id | type  |
    +----+-------+
    | 1  | Root  |
    | 2  | Inner |
    | 3  | Leaf  |
    | 4  | Leaf  |
    | 5  | Leaf  |
    +----+-------+
    **Explanation:** 
    Node 1 is the root node because its parent node is null and it has child nodes 2 and 3.
    Node 2 is an inner node because it has parent node 1 and child node 4 and 5.
    Nodes 3, 4, and 5 are leaf nodes because they have parent nodes and they do not have child nodes.
    

**Example 2:**

![](./images/lc_0608_tree_node_img2.jpg)
    
    
    **Input:** 
    Tree table:
    +----+------+
    | id | p_id |
    +----+------+
    | 1  | null |
    +----+------+
    **Output:** 
    +----+-------+
    | id | type  |
    +----+-------+
    | 1  | Root  |
    +----+-------+
    **Explanation:** If there is only one node on the tree, you only need to output its root attributes.
    

**Note:** This question is the same as [ 3054: Binary Tree Nodes.](https://leetcode.com/problems/binary-tree-nodes/description/)

---

## 🗄️ SQL Queries

### 💡 Approach 1: MySQL Easy Solution!! — [`Solution0608_TreeNode.sql`](./Solution0608_TreeNode.sql)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/tree-node/solutions/7248280/)_

```sql
# Write your MySQL query statement below
SELECT id,

    CASE 
        WHEN p_id IS NULL THEN 'Root'
        WHEN id IN (SELECT p_id FROM Tree)THEN 'Inner'
        ELSE 'Leaf'
        END AS type
 FROM Tree;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution0608_TreeNodeTest.sql`](../../../../../../test/sql/sql/lc_0608_tree_node/Solution0608_TreeNodeTest.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
