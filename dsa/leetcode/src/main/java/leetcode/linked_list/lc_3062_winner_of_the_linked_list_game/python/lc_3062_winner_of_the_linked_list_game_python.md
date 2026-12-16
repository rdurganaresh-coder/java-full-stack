[← Back to Linked Lists](../../README.md)

# 🧩 #3062 — Winner of the Linked List Game (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/winner-of-the-linked-list-game/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution3062_WinnerOfTheLinkedListGame_Approach1_test.py`](../../../../../../test/python/linked_list/lc_3062_winner_of_the_linked_list_game/Solution3062_WinnerOfTheLinkedListGame_Approach1_test.py) · [`Solution3062_WinnerOfTheLinkedListGame_Approach2_test.py`](../../../../../../test/python/linked_list/lc_3062_winner_of_the_linked_list_game/Solution3062_WinnerOfTheLinkedListGame_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3062_WinnerOfTheLinkedListGame_Approach1.py`](./Solution3062_WinnerOfTheLinkedListGame_Approach1.py)

```python
class Solution3062_WinnerOfTheLinkedListGame_Approach1:
    def gameResult(self, head: Optional[ListNode]) -> str:
        even = head
        even_points = 0
        odd_points = 0

        # Traverse through the linked list assigning points
        while even is not None:
            odd = even.next
            if even.val > odd.val:
                even_points += 1
            else:
                odd_points += 1
            even = odd.next

        # Return the winning team
        if odd_points > even_points:
            return "Odd"
        elif odd_points < even_points:
            return "Even"
        else:
            return "Tie"
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3062_WinnerOfTheLinkedListGame_Approach2.py`](./Solution3062_WinnerOfTheLinkedListGame_Approach2.py)

```python
class Solution3062_WinnerOfTheLinkedListGame_Approach2:
    def gameResult(self, head: Optional[ListNode]) -> str:
        current_node, point_difference = head, 0

        while current_node:
            # Update the point difference based on the comparison of current and next nodes
            point_difference += (current_node.val > current_node.next.val) - (current_node.val < current_node.next.val)

            # Move two steps ahead in the linked list to the next even node
            current_node = current_node.next.next

        # Determine the winner based on the final score difference
        if point_difference < 0:
            return "Odd"
        elif point_difference > 0:
            return "Even"
        else:
            return "Tie"
```
