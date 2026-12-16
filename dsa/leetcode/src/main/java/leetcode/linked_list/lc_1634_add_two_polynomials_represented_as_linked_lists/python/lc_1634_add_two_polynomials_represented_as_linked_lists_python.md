[← Back to Linked Lists](../../README.md)

# 🧩 #1634 — Add Two Polynomials Represented as Linked Lists (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/add-two-polynomials-represented-as-linked-lists/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution1634_AddTwoPolynomialsRepresentedAsLinkedLists_Approach1_test.py`](../../../../../../test/python/linked_list/lc_1634_add_two_polynomials_represented_as_linked_lists/Solution1634_AddTwoPolynomialsRepresentedAsLinkedLists_Approach1_test.py) · [`Solution1634_AddTwoPolynomialsRepresentedAsLinkedLists_Approach2_test.py`](../../../../../../test/python/linked_list/lc_1634_add_two_polynomials_represented_as_linked_lists/Solution1634_AddTwoPolynomialsRepresentedAsLinkedLists_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1634_AddTwoPolynomialsRepresentedAsLinkedLists_Approach1.py`](./Solution1634_AddTwoPolynomialsRepresentedAsLinkedLists_Approach1.py)

```python
class Solution1634_AddTwoPolynomialsRepresentedAsLinkedLists_Approach1:
    def addPoly(self, poly1: "PolyNode", poly2: "PolyNode") -> "PolyNode":
        sum_ = PolyNode()
        current = sum_
        table = {}

        # Calculate terms for sum
        self._process_nodes(table, poly1)
        self._process_nodes(table, poly2)

        # Iterate over sorted keys and build sum
        for key in sorted(table.keys(), reverse=True):
            current.next = PolyNode(table[key], key)
            current = current.next

        return sum_.next

    def _process_nodes(self, table, node):
        while node:
            if node.power in table:
                new_coefficient = node.coefficient + table[node.power]
                if new_coefficient == 0:
                    table.pop(node.power)
                else:
                    table[node.power] = new_coefficient
            else:
                table[node.power] = node.coefficient
            node = node.next
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1634_AddTwoPolynomialsRepresentedAsLinkedLists_Approach2.py`](./Solution1634_AddTwoPolynomialsRepresentedAsLinkedLists_Approach2.py)

```python
class Solution1634_AddTwoPolynomialsRepresentedAsLinkedLists_Approach2:

    def addPoly(self, poly1, poly2):
        p1 = poly1
        p2 = poly2
        # initial dummy node
        sum = PolyNode()
        # maintain pointer to last node
        current = sum

        # Maintain two pointers
        while p1 != None and p2 != None:
            if p1.power == p2.power:
                if p1.coefficient + p2.coefficient != 0:
                    current.next = PolyNode(
                        p1.coefficient + p2.coefficient, p1.power
                    )
                    current = current.next
                p1 = p1.next
                p2 = p2.next
            elif p1.power > p2.power:
                current.next = p1
                p1 = p1.next
                current = current.next
            else:
                current.next = p2
                p2 = p2.next
                current = current.next

        if p1 == None:
            current.next = p2
        else:
            current.next = p1
        return sum.next
```
