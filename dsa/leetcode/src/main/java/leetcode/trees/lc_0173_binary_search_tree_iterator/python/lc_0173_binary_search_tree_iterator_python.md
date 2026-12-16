[← Back to Trees & Tries](../../README.md)

# 🧩 #173 — Binary Search Tree Iterator (Python)

## 📖 Problem Statement

Implement the `BSTIterator` class that represents an iterator over the **[in-order traversal](https://en.wikipedia.org/wiki/Tree_traversal#In-order_\(LNR\))** of a binary search tree (BST):

  * `BSTIterator(TreeNode root)` Initializes an object of the `BSTIterator` class. The `root` of the BST is given as part of the constructor. The pointer should be initialized to a non-existent number smaller than any element in the BST.
  * `boolean hasNext()` Returns `true` if there exists a number in the traversal to the right of the pointer, otherwise returns `false`.
  * `int next()` Moves the pointer to the right, then returns the number at the pointer.



Notice that by initializing the pointer to a non-existent smallest number, the first call to `next()` will return the smallest element in the BST.

You may assume that `next()` calls will always be valid. That is, there will be at least a next number in the in-order traversal when `next()` is called.

**Example 1:**

![](../java/images/lc_0173_binary_search_tree_iterator_img1.png)
    
    
    **Input**
    ["BSTIterator", "next", "next", "hasNext", "next", "hasNext", "next", "hasNext", "next", "hasNext"]
    [[[7, 3, 15, null, null, 9, 20]], [], [], [], [], [], [], [], [], []]
    **Output**
    [null, 3, 7, true, 9, true, 15, true, 20, false]
    
    **Explanation**
    BSTIterator bSTIterator = new BSTIterator([7, 3, 15, null, null, 9, 20]);
    bSTIterator.next();    // return 3
    bSTIterator.next();    // return 7
    bSTIterator.hasNext(); // return True
    bSTIterator.next();    // return 9
    bSTIterator.hasNext(); // return True
    bSTIterator.next();    // return 15
    bSTIterator.hasNext(); // return True
    bSTIterator.next();    // return 20
    bSTIterator.hasNext(); // return False
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^5]`.
  * `0 <= Node.val <= 10^6`
  * At most `10^5` calls will be made to `hasNext`, and `next`.



**Follow up:**

  * Could you implement `next()` and `hasNext()` to run in average `O(1)` time and use `O(h)` memory, where `h` is the height of the tree?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0173_BinarySearchTreeIterator_Approach1_test.py`](../../../../../../test/python/trees/lc_0173_binary_search_tree_iterator/Solution0173_BinarySearchTreeIterator_Approach1_test.py) · [`Solution0173_BinarySearchTreeIterator_Approach2_test.py`](../../../../../../test/python/trees/lc_0173_binary_search_tree_iterator/Solution0173_BinarySearchTreeIterator_Approach2_test.py)

### 🐍 Python 1: [Python] TC O(1) SC O(h) Generator Solution — [`Solution0173_BinarySearchTreeIterator_Approach1.py`](./Solution0173_BinarySearchTreeIterator_Approach1.py)

#### 📝 Explanation

**Explanation**

One way to only use $O(h)$ space is to utilise a generator for our inorder traversal. We can implement it as such:

Since a generator does not store the entire inorder traversal in memory, the only space used is effectively the implicit stack used when making recursive calls to the function, which has a maximum recursion depth of $h$ (where $h$ is the maximum height of the tree).

However, using a generator object alone will not allow us to know whether some nodes in the inorder traversal remain to be traversed (i.e., the `hasNext()` function), since generator objects do not have this functionality. We can overcome this by pre-emptively obtaining and storing the next value in the inorder traversal. Then, `hasNext()` will check whether the next value is valid, whereas `next()` will return the stored value before the *next next* value is obtained.

---

**Solution**

**TC: $O(1)$**, since the generator object handles everything for us.
EDIT: Amortised $O(1)$, see [this comment](https://leetcode.com/problems/binary-search-tree-iterator/discuss/1965156/Python-TC-O(1)-SC-O(h)-Generator-Solution/1358785) for a simple explanation.
**SC: $O(h)$**, due to the implicit recursive call stack used by the generator function.

---

_Explanation source: [original post](https://leetcode.com/problems/binary-search-tree-iterator/solutions/1965156/)_

```python
class BSTIterator:
    def __init__(self, root: Optional[TreeNode]):
        self.iter = self._inorder(root)
        self.nxt = next(self.iter, None)

    def _inorder(self, node: Optional[TreeNode]) -> Generator[int, None, None]:
        if node:
            yield from self._inorder(node.left)
            yield node.val
            yield from self._inorder(node.right)

    def next(self) -> int:
        res, self.nxt = self.nxt, next(self.iter, None)
        return res

    def hasNext(self) -> bool:
        return self.nxt is not None
```

### 🐍 Python 2: In Order Traversal | Easy Solution | Beats 64% | O(n) | Python — [`Solution0173_BinarySearchTreeIterator_Approach2.py`](./Solution0173_BinarySearchTreeIterator_Approach2.py)

#### 📝 Explanation

**Intuition**

**After reading the problem statement I understood that `next()` was just returning the next node's value based on the inorder traversal sequence. So we can easily define `next()` and `hasNext()` by obtaining the inorder sequence of the tree after which we just iterate through it with an index**

---

**Approach**

- Constructor
    - We obtain the inorder traversal sequence (left → root → right) of the tree and append each node’s value to a list `arr`
    - We also store the current index `i` and the list length `l`.
- `next()`
    - We store the next number to be returned according to the inorder sequence in `ans`
    - Before returning that number we increment `i`
- `hasNext()`
    - We simply check if there is still an element left that we can return

---

**Complexity**

- Time Complexity
    - Constructor: O(n)
    - `next()`: O(1)
    - `hasNext()`: O(1)
- Space Complexity: O(n)

---

_Explanation source: [original post](https://leetcode.com/problems/binary-search-tree-iterator/solutions/7628741/)_

```python
class BSTIterator:
    def __init__(self, root: Optional[TreeNode]):
        self.arr = []
        self.get_inorder(self.arr, root)

        self.i = 0
        self.l = len(self.arr)


    def get_inorder(self, arr, root):
        if not root:
            return


        self.get_inorder(arr, root.left)
        arr.append(root.val)
        self.get_inorder(arr, root.right)


    def next(self) -> int:
        ans = self.arr[self.i]
        self.i += 1
        return ans


    def hasNext(self) -> bool:
        return self.l > self.i
```
