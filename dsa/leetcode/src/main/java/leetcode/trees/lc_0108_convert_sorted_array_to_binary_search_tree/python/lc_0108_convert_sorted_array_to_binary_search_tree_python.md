[← Back to Trees & Tries](../../README.md)

# 🧩 #108 — Convert Sorted Array to Binary Search Tree (Python)

## 📖 Problem Statement

Given an integer array `nums` where the elements are sorted in **ascending order** , convert _it to a_** _height-balanced_** _binary search tree_.

**Example 1:**

![](../java/images/lc_0108_convert_sorted_array_to_binary_search_tree_img1.jpg)
    
    
    **Input:** nums = [-10,-3,0,5,9]
    **Output:** [0,-3,9,-10,null,5]
    **Explanation:** [0,-10,5,null,-3,null,9] is also accepted:
    ![](../java/images/lc_0108_convert_sorted_array_to_binary_search_tree_img2.jpg)
    

**Example 2:**

![](../java/images/lc_0108_convert_sorted_array_to_binary_search_tree_img3.jpg)
    
    
    **Input:** nums = [1,3]
    **Output:** [3,1]
    **Explanation:** [1,null,3] and [3,1] are both height-balanced BSTs.
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `-10^4 <= nums[i] <= 10^4`
  * `nums` is sorted in a **strictly increasing** order.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0108_ConvertSortedArrayToBinarySearchTree_Approach1_test.py`](../../../../../../test/python/trees/lc_0108_convert_sorted_array_to_binary_search_tree/Solution0108_ConvertSortedArrayToBinarySearchTree_Approach1_test.py) · [`Solution0108_ConvertSortedArrayToBinarySearchTree_Approach2_test.py`](../../../../../../test/python/trees/lc_0108_convert_sorted_array_to_binary_search_tree/Solution0108_ConvertSortedArrayToBinarySearchTree_Approach2_test.py) · [`Solution0108_ConvertSortedArrayToBinarySearchTree_Approach3_test.py`](../../../../../../test/python/trees/lc_0108_convert_sorted_array_to_binary_search_tree/Solution0108_ConvertSortedArrayToBinarySearchTree_Approach3_test.py)

### 🐍 Python 1: 【Video】Find middle of Tree or Subtree! — [`Solution0108_ConvertSortedArrayToBinarySearchTree_Approach1.py`](./Solution0108_ConvertSortedArrayToBinarySearchTree_Approach1.py)

#### 📝 Explanation

**Intuition**

Find middle of Tree or Subtree!

**Solution Video**

**[⭐️ 108. Convert Sorted Array to Binary Search Tree video is available from here](https://youtu.be/_hXTS5gsiiw)**

Thank you for your support!

---

**Approach**

**🤔 What’s a Binary Search Tree (BST)?**

A Binary Search Tree is a special kind of binary tree where:

* All nodes in the **left subtree** are smaller than the root.
* All nodes in the **right subtree** are larger than the root.

Example:

A **height-balanced** BST means that the depth of the two subtrees of every node never differs by more than 1. This keeps operations like search, insert, and delete efficient (O(log n)).

---

**✨ The Key Idea**

To build a **balanced** BST from a sorted array, the best approach is:

* Pick the **middle element** as the root. This way, the left and right sides of the tree will be roughly balanced.
* Recursively repeat this process for the **left half** and the **right half** of the array.

This strategy guarantees a balanced binary search tree.

---

**🔁 How Recursion Helps**

Let’s say the array is:

We can build the tree like this:

1. Pick `4` (the middle) → it becomes the root.
2. Recursively build the **left subtree** with `[1, 2, 3]`
3. Recursively build the **right subtree** with `[5, 6, 7]`

This method ensures each subtree is as balanced as possible.

---

**🔍 Visual Example: `nums = [-10, -3, 0, 5, 9]`**

Let’s walk through how the tree is built step by step from this sorted array.

We want to build a **height-balanced binary search tree**, so at each step, we select the **middle element** of the current range to be the root of the (sub)tree.

**🟩 Step 1: Whole array `[-10, -3, 0, 5, 9]`**

* `left = 0`, `right = 4` → `mid = 2`
* `nums[2] = 0` becomes the **root** of the entire tree

**🟦 Step 2: Build left subtree with `[-10, -3]`**

* `left = 0`, `right = 1` → `mid = 0`
* `nums[0] = -10` becomes the **left child** of 0

**🟧 Step 3: Build right subtree of -10 using `[-3]`**

* `left = 1`, `right = 1` → `mid = 1`
* `nums[1] = -3` becomes the **right child** of -10

**🟨 Step 4: Build right subtree with `[5, 9]`**

* `left = 3`, `right = 4` → `mid = 3`
* `nums[3] = 5` becomes the **right child** of 0

**🟪 Step 5: Build right subtree of 5 using `[9]`**

* `left = 4`, `right = 4` → `mid = 4`
* `nums[4] = 9` becomes the **right child** of 5

---

**✅ Final Tree Structure**

* All elements are placed according to BST rules.
* The height difference between left and right subtrees at any node is at most 1 → **height-balanced**.
* All subtrees themselves are valid BSTs, formed using the same recursive strategy.

---

**📌 Key Concepts Recap**

* **Choose the middle** of the array/subarray as root.
* Recursively apply the same logic to left and right halves.

---

**✅ Conclusion**

This problem is a perfect example of combining:

* Binary Search Tree rules
* Divide-and-conquer thinking
* Recursion

Once you understand this pattern, you’ll find it much easier to tackle similar problems involving trees and recursion.

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(log n)$$ or $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Coding Exercise**

If you use an original function, how do you write your code?

---

Thank you for reading my post.

⭐️ Similar question video

_Explanation source: [original post](https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/solutions/6892739/)_

```python
class Solution0108_ConvertSortedArrayToBinarySearchTree_Approach1:
    def sortedArrayToBST(self, nums: List[int]) -> Optional[TreeNode]:

        def convert(left, right):            
            if left > right:
                return

            mid = (left + right) // 2

            node = TreeNode(nums[mid])

            node.left = convert(left, mid - 1)
            node.right = convert(mid + 1, right)

            return node

        return convert(0, len(nums) - 1)
```

### 🐍 Python 2: [Beats 100% 🔥] | Beginner Friendly Explanation🚀 | Java, Python, C++, JavaScript — [`Solution0108_ConvertSortedArrayToBinarySearchTree_Approach2.py`](./Solution0108_ConvertSortedArrayToBinarySearchTree_Approach2.py)

#### 📝 Explanation

**💡 Intuition**

To convert a sorted array to a height-balanced BST, pick the **middle element** as root to ensure balance.
Then recursively do the same for the left and right halves of the array to form left and right subtrees.

---

**🛠️ Approach**

- Pick the middle element of the current subarray as the root node.
- Recursively build the left subtree with the left half.
- Recursively build the right subtree with the right half.
- Base case: when `start == end`, return `null`.

---

**⏱️ Complexity**

- **Time Complexity:** $$O(n)$$ — each node is created once
- **Space Complexity:** $$O(\log n)$$ — recursion stack for balanced tree

---

---

**✅ Code**

`

_Explanation source: [original post](https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/solutions/6907442/)_

```python
class Solution0108_ConvertSortedArrayToBinarySearchTree_Approach2:
    def sortedArrayToBST(self, nums: List[int]) -> Optional[TreeNode]:
        def build(start, end):
            if start == end:
                return None
            mid = (start + end) // 2
            root = TreeNode(nums[mid])
            root.left = build(start, mid)
            root.right = build(mid + 1, end)
            return root
        return build(0, len(nums))
```

### 🐍 Python 3: NeetCode Python — [`Solution0108_ConvertSortedArrayToBinarySearchTree_Approach3.py`](./Solution0108_ConvertSortedArrayToBinarySearchTree_Approach3.py)

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution0108_ConvertSortedArrayToBinarySearchTree_Approach3:
    def sortedArrayToBST(self, nums: List[int]) -> Optional[TreeNode]:
        if not nums:
            return None
        mid = len(nums)//2
        root = TreeNode(nums[mid])
        root.left = self.sortedArrayToBST(nums[:mid])
        root.right = self.sortedArrayToBST(nums[mid+1:])
        return root
```
