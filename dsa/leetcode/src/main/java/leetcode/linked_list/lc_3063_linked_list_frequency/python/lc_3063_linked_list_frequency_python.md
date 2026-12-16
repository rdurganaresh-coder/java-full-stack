[← Back to Linked Lists](../../README.md)

# 🧩 #3063 — Linked List Frequency (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/linked-list-frequency/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution3063_LinkedListFrequency_Approach1_test.py`](../../../../../../test/python/linked_list/lc_3063_linked_list_frequency/Solution3063_LinkedListFrequency_Approach1_test.py) · [`Solution3063_LinkedListFrequency_Approach2_test.py`](../../../../../../test/python/linked_list/lc_3063_linked_list_frequency/Solution3063_LinkedListFrequency_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3063_LinkedListFrequency_Approach1.py`](./Solution3063_LinkedListFrequency_Approach1.py)

```python
class Solution3063_LinkedListFrequency_Approach1:
    def frequenciesOfElements(self, head: Optional[ListNode]) -> Optional[ListNode]:
        max_value = 100000 # Maximum element value 
        frequencies = [0] * max_value
        current = head

        # Find the frequency of each element
        while current is not None:
            frequencies[current.val - 1] += 1
            current = current.next

        freq_head = ListNode(0)
        current = freq_head

        # Create a linked list of the frequencies of the elements
        for i in range(0, max_value):
            if frequencies[i] > 0:
                current.next = ListNode(frequencies[i])
                current = current.next

        return freq_head.next
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3063_LinkedListFrequency_Approach2.py`](./Solution3063_LinkedListFrequency_Approach2.py)

```python
class Solution3063_LinkedListFrequency_Approach2:
    def frequenciesOfElements(self, head: Optional[ListNode]) -> Optional[ListNode]:
        frequencies = {}
        current = head
        freq_head = None

        # Process the linked list, storing
        # frequency ListNodes in the hashtable 
        while current is not None:
            # Existing element, increment frequency 
            if current.val in frequencies:
                frequency_node = frequencies[current.val]
                frequency_node.val += 1

            # New element, create hashtable entry with frequency node
            else:
                new_frequency_node = ListNode(1, freq_head)
                frequencies[current.val] = new_frequency_node
                freq_head = new_frequency_node
            current = current.next

        return freq_head
```
