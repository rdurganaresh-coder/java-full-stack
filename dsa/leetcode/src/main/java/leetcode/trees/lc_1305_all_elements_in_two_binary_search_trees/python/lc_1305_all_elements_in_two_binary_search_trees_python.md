[← Back to Trees & Tries](../../README.md)

# 🧩 #1305 — All Elements in Two Binary Search Trees (Python)

## 📖 Problem Statement

Given two binary search trees `root1` and `root2`, return _a list containing all the integers from both trees sorted in**ascending** order_.

**Example 1:**

![](../java/images/lc_1305_all_elements_in_two_binary_search_trees_img1.png)
    
    
    **Input:** root1 = [2,1,4], root2 = [1,0,3]
    **Output:** [0,1,1,2,3,4]
    

**Example 2:**

![](../java/images/lc_1305_all_elements_in_two_binary_search_trees_img2.png)
    
    
    **Input:** root1 = [1,null,8], root2 = [8,1]
    **Output:** [1,1,8,8]
    

**Constraints:**

  * The number of nodes in each tree is in the range `[0, 5000]`.
  * `-10^5 <= Node.val <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1305_AllElementsInTwoBinarySearchTrees_test.py`](../../../../../../test/python/trees/lc_1305_all_elements_in_two_binary_search_trees/Solution1305_AllElementsInTwoBinarySearchTrees_test.py)

### 🐍 Python 1: Optimal Solution Using Two Stacks T.C O(N+M) — [`Solution1305_AllElementsInTwoBinarySearchTrees.py`](./Solution1305_AllElementsInTwoBinarySearchTrees.py)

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

_Explanation source: [original post](https://leetcode.com/problems/all-elements-in-two-binary-search-trees/solutions/6617178/)_

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, x):
#         self.val = x
#         self.left = None
#         self.right = None

class Solution1305_AllElementsInTwoBinarySearchTrees:
    def getAllElements(self, root1: TreeNode, root2: TreeNode) -> List[int]:
        stack1, stack2, output = [], [], []

        while root1 or root2 or stack1 or stack2:
            # update both stacks
            # by going left till possible
            while root1:
                stack1.append(root1)
                root1 = root1.left
            while root2:
                stack2.append(root2)
                root2 = root2.left

            # Add the smallest value into output,
            # pop it from the stack,
            # and then do one step right
            if  stack2 and stack1 :
                if stack1[-1].val <= stack2[-1].val:
                   root1 = stack1.pop()
                   output.append(root1.val)   
                   root1 = root1.right
                else:
                    root2 = stack2.pop()
                    output.append(root2.val)   
                    root2 = root2.right

            elif not stack1:
                root2 = stack2.pop()
                output.append(root2.val)   
                root2 = root2.right
            else:
                root1 = stack1.pop()
                output.append(root1.val)   
                root1 = root1.right


        return output
```
