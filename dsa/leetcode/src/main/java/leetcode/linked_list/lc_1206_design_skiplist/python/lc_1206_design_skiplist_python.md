[← Back to Linked Lists](../../README.md)

# 🧩 #1206 — Design Skiplist (Python)

## 📖 Problem Statement

Design a **Skiplist** without using any built-in libraries.

A **skiplist** is a data structure that takes `O(log(n))` time to add, erase and search. Comparing with treap and red-black tree which has the same function and performance, the code length of Skiplist can be comparatively short and the idea behind Skiplists is just simple linked lists.

For example, we have a Skiplist containing `[30,40,50,60,70,90]` and we want to add `80` and `45` into it. The Skiplist works this way:

![](../java/images/lc_1206_design_skiplist_img1.gif)  
Artyom Kalinin [CC BY-SA 3.0], via [Wikimedia Commons](https://commons.wikimedia.org/wiki/File:Skip_list_add_element-en.gif "Artyom Kalinin \[CC BY-SA 3.0 \(https://creativecommons.org/licenses/by-sa/3.0\)\], via Wikimedia Commons")

You can see there are many layers in the Skiplist. Each layer is a sorted linked list. With the help of the top layers, add, erase and search can be faster than `O(n)`. It can be proven that the average time complexity for each operation is `O(log(n))` and space complexity is `O(n)`.

See more about Skiplist: <https://en.wikipedia.org/wiki/Skip_list>

Implement the `Skiplist` class:

  * `Skiplist()` Initializes the object of the skiplist.
  * `bool search(int target)` Returns `true` if the integer `target` exists in the Skiplist or `false` otherwise.
  * `void add(int num)` Inserts the value `num` into the SkipList.
  * `bool erase(int num)` Removes the value `num` from the Skiplist and returns `true`. If `num` does not exist in the Skiplist, do nothing and return `false`. If there exist multiple `num` values, removing any one of them is fine.



Note that duplicates may exist in the Skiplist, your code needs to handle this situation.

**Example 1:**
    
    
    **Input**
    ["Skiplist", "add", "add", "add", "search", "add", "search", "erase", "erase", "search"]
    [[], [1], [2], [3], [0], [4], [1], [0], [1], [1]]
    **Output**
    [null, null, null, null, false, null, true, false, true, false]
    
    **Explanation**
    Skiplist skiplist = new Skiplist();
    skiplist.add(1);
    skiplist.add(2);
    skiplist.add(3);
    skiplist.search(0); // return False
    skiplist.add(4);
    skiplist.search(1); // return True
    skiplist.erase(0);  // return False, 0 is not in skiplist.
    skiplist.erase(1);  // return True
    skiplist.search(1); // return False, 1 has already been erased.

**Constraints:**

  * `0 <= num, target <= 2 * 10^4`
  * At most `5 * 10^4` calls will be made to `search`, `add`, and `erase`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1206_DesignSkiplist_Approach1_test.py`](../../../../../../test/python/linked_list/lc_1206_design_skiplist/Solution1206_DesignSkiplist_Approach1_test.py) · [`Solution1206_DesignSkiplist_Approach2_test.py`](../../../../../../test/python/linked_list/lc_1206_design_skiplist/Solution1206_DesignSkiplist_Approach2_test.py) · [`Solution1206_DesignSkiplist_Approach3_test.py`](../../../../../../test/python/linked_list/lc_1206_design_skiplist/Solution1206_DesignSkiplist_Approach3_test.py)

### 🐍 Python 1: simple solution with dynamic levels + references — [`Solution1206_DesignSkiplist_Approach1.py`](./Solution1206_DesignSkiplist_Approach1.py)

#### 📝 Explanation

Info that helped me to solve this problem:
- https://leetcode.com/problems/design-skiplist/discuss/698146/Things-that-helped-me-solve-this-problem
- https://cw.fel.cvut.cz/old/_media/courses/a4b36acm/maraton2015skiplist.pdf
- https://cglab.ca/~morin/teaching/5408/refs/p90b.pdf

Following implementation is pretty straightforward. It is possible to cut lines amount here and there but I left it this way so it would be easier to quickly understand how it works.

_Explanation source: [original post](https://leetcode.com/problems/design-skiplist/solutions/1082053/)_

```python
class ListNode:
    __slots__ = ('val', 'next', 'down')

    def __init__(self, val, next=None, down=None):
        self.val = val
        self.next = next
        self.down = down


class Skiplist:
    def __init__(self):
        # sentinel nodes to keep code simple
        level = ListNode(-math.inf, ListNode(math.inf))
        self.levels = [level]

    def search(self, target: int) -> bool:
        level = self.levels[-1]
        while level:
            node = level
            while node.next.val < target:
                node = node.next
            if node.next.val == target:
                return True
            level = node.down
        return False

    def add(self, num: int) -> None:
        stack = []
        level = self.levels[-1]
        while level:
            node = level
            while node.next.val < num:
                node = node.next
            stack.append(node)
            level = node.down

        heads = True
        down = None
        while stack and heads:
            prev = stack.pop()
            node = ListNode(num, prev.next, down)
            prev.next = node
            down = node
            # flip a coin to stop or continue with the next level
            heads = random.randint(0, 1)

        # add a new level if we got to the top with heads
        if not stack and heads:
            node = ListNode(num, ListNode(math.inf), down)
            level = ListNode(-math.inf, node, self.levels[-1])
            self.levels.append(level)

    def erase(self, num: int) -> bool:
        found = False
        level = self.levels[-1]
        while level:
            node = level
            while node.next.val < num:
                node = node.next
            if node.next.val == num:
                found = True
                node.next = node.next.next
            level = node.down

        # remove the top level if it's empty
        while len(self.levels) > 1 and self.levels[-1].next.next is None:
            self.levels.pop()

        return found
```

### 🐍 Python 2: python3 — [`Solution1206_DesignSkiplist_Approach2.py`](./Solution1206_DesignSkiplist_Approach2.py)

```python
class ListNode:
    __slots__ = ('val', 'next', 'down')

    def __init__(self, val, next=None, down=None):
        self.val = val
        self.next = next
        self.down = down


class Skiplist:
    def __init__(self):
        # sentinel nodes to keep code simple
        level = ListNode(-math.inf, ListNode(math.inf))
        self.levels = [level]

    def search(self, target: int) -> bool:
        level = self.levels[-1]
        while level:
            node = level
            while node.next.val < target:
                node = node.next
            if node.next.val == target:
                return True
            level = node.down
        return False

    def add(self, num: int) -> None:
        stack = []
        level = self.levels[-1]
        while level:
            node = level
            while node.next.val < num:
                node = node.next
            stack.append(node)
            level = node.down

        heads = True
        down = None
        while stack and heads:
            prev = stack.pop()
            node = ListNode(num, prev.next, down)
            prev.next = node
            down = node
            # flip a coin to stop or continue with the next level
            heads = random.randint(0, 1)

        # add a new level if we got to the top with heads
        if not stack and heads:
            node = ListNode(num, ListNode(math.inf), down)
            level = ListNode(-math.inf, node, self.levels[-1])
            self.levels.append(level)

    def erase(self, num: int) -> bool:
        found = False
        level = self.levels[-1]
        while level:
            node = level
            while node.next.val < num:
                node = node.next
            if node.next.val == num:
                found = True
                node.next = node.next.next
            level = node.down

        # remove the top level if it's empty
        while len(self.levels) > 1 and self.levels[-1].next.next is None:
            self.levels.pop()

        return found
# Your Skiplist object will be instantiated and called as such:
# obj = Skiplist()
# param_1 = obj.search(target)
# obj.add(num)
# param_3 = obj.erase(num)
```

### 🐍 Python 3: Design Skiplist — Probabilistic Data Structure Design & Logarithmic Search Optimization. — [`Solution1206_DesignSkiplist_Approach3.py`](./Solution1206_DesignSkiplist_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/design-skiplist/solutions/7836515/)_

```python
class Node:
    def __init__(self, val, next=None, down=None):
        self.val = val
        self.next = next
        self.down = down

class Skiplist:
    def __init__(self):
        self.head = Node(-inf)  # top-left sentinel

    def coin_flip(self):
        return random.random() < 0.5 # probability of promoting a node

    def search(self, target):
        curr = self.head

        while curr:
            while curr.next and curr.next.val < target:
                curr = curr.next

            if curr.next and curr.next.val == target:
                return True
            curr = curr.down
        return False


    def add(self, num: int) -> None:
        stack = []
        curr = self.head

        # Step 1: walk down, saving predecessors
        while curr:
            while curr.next and curr.next.val < num:
                curr = curr.next
            stack.append(curr)
            curr = curr.down

        # Step 2: insert at bottom
        down_node = None
        promote = True

        while promote and stack:
            prev = stack.pop()
            new_node = Node(num, prev.next, down_node)
            prev.next = new_node
            down_node = new_node
            promote = self.coin_flip()

        # Step 3: create new top level if needed
        if promote:
            new_head = Node(-inf)
            new_head.down = self.head
            new_head.next = Node(num, None, down_node)
            self.head = new_head



    def erase(self, num: int) -> bool:
        res = False
        curr = self.head

        while curr:
            while curr.next and curr.next.val < num:
                curr = curr.next

            if curr.next and curr.next.val == num:
                curr.next = curr.next.next
                res = True

            curr = curr.down
        return res
```
