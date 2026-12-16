[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1580 — Put Boxes Into the Warehouse II (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/put-boxes-into-the-warehouse-ii/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution1580_PutBoxesIntoTheWarehouseIi_Approach1_test.py`](../../../../../../test/python/arrays/lc_1580_put_boxes_into_the_warehouse_ii/Solution1580_PutBoxesIntoTheWarehouseIi_Approach1_test.py) · [`Solution1580_PutBoxesIntoTheWarehouseIi_Approach2_test.py`](../../../../../../test/python/arrays/lc_1580_put_boxes_into_the_warehouse_ii/Solution1580_PutBoxesIntoTheWarehouseIi_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1580_PutBoxesIntoTheWarehouseIi_Approach1.py`](./Solution1580_PutBoxesIntoTheWarehouseIi_Approach1.py)

```python
class Solution1580_PutBoxesIntoTheWarehouseIi_Approach1:
    def maxBoxesInWarehouse(
        self, boxes: List[int], warehouse: List[int]
    ) -> int:
        n = len(warehouse)
        minHeight = float("inf")
        effectiveHeights = [0] * n

        # Preprocess the height of the warehouse rooms to
        # get usable heights from the left end

        for i in range(n):
            minHeight = min(minHeight, warehouse[i])
            effectiveHeights[i] = minHeight
        minHeight = float("inf")
        # Update the effective heights considering the right end

        for i in range(n - 1, -1, -1):
            minHeight = min(minHeight, warehouse[i])
            effectiveHeights[i] = max(effectiveHeights[i], minHeight)
        # Sort the effective heights of the warehouse rooms

        effectiveHeights.sort()

        # Sort the boxes by height

        boxes.sort()

        count = 0
        boxIndex = 0
        # Try to place each box in the warehouse from
        # the smallest room to the largest

        for i in range(n):
            if boxIndex < len(boxes) and boxes[boxIndex] <= effectiveHeights[i]:
                # Place the box and move to the next one

                count += 1
                boxIndex += 1
        return count
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1580_PutBoxesIntoTheWarehouseIi_Approach2.py`](./Solution1580_PutBoxesIntoTheWarehouseIi_Approach2.py)

```python
class Solution1580_PutBoxesIntoTheWarehouseIi_Approach2:
    def maxBoxesInWarehouse(
        self, boxes: List[int], warehouse: List[int]
    ) -> int:
        # Sort the boxes by height

        boxes.sort()

        warehouse_size = len(warehouse)
        left_index = 0
        right_index = warehouse_size - 1
        box_count = 0
        box_index = len(boxes) - 1

        # Iterate through the boxes from largest to smallest

        while left_index <= right_index and box_index >= 0:
            # Check if the current box can fit in the
            # leftmost available room

            if boxes[box_index] <= warehouse[left_index]:
                box_count += 1
                left_index += 1
            # Check if the current box can fit in the
            # rightmost available room

            elif boxes[box_index] <= warehouse[right_index]:
                box_count += 1
                right_index -= 1
            box_index -= 1
        return box_count
```
