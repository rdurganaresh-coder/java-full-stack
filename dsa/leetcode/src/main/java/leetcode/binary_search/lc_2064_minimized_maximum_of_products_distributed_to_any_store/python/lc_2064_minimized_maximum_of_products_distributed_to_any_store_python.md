[← Back to Binary Search](../../README.md)

# 🧩 #2064 — Minimized Maximum of Products Distributed to Any Store (Python)

## 📖 Problem Statement

You are given an integer `n` indicating there are `n` specialty retail stores. There are `m` product types of varying amounts, which are given as a **0-indexed** integer array `quantities`, where `quantities[i]` represents the number of products of the `i^th` product type.

You need to distribute **all products** to the retail stores following these rules:

  * A store can only be given **at most one product type** but can be given **any** amount of it.
  * After distribution, each store will have been given some number of products (possibly `0`). Let `x` represent the maximum number of products given to any store. You want `x` to be as small as possible, i.e., you want to **minimize** the **maximum** number of products that are given to any store.



Return _the minimum possible_ `x`.

**Example 1:**
    
    
    **Input:** n = 6, quantities = [11,6]
    **Output:** 3
    **Explanation:** One optimal way is:
    - The 11 products of type 0 are distributed to the first four stores in these amounts: 2, 3, 3, 3
    - The 6 products of type 1 are distributed to the other two stores in these amounts: 3, 3
    The maximum number of products given to any store is max(2, 3, 3, 3, 3, 3) = 3.
    

**Example 2:**
    
    
    **Input:** n = 7, quantities = [15,10,10]
    **Output:** 5
    **Explanation:** One optimal way is:
    - The 15 products of type 0 are distributed to the first three stores in these amounts: 5, 5, 5
    - The 10 products of type 1 are distributed to the next two stores in these amounts: 5, 5
    - The 10 products of type 2 are distributed to the last two stores in these amounts: 5, 5
    The maximum number of products given to any store is max(5, 5, 5, 5, 5, 5, 5) = 5.
    

**Example 3:**
    
    
    **Input:** n = 1, quantities = [100000]
    **Output:** 100000
    **Explanation:** The only optimal way is:
    - The 100000 products of type 0 are distributed to the only store.
    The maximum number of products given to any store is max(100000) = 100000.
    

**Constraints:**

  * `m == quantities.length`
  * `1 <= m <= n <= 10^5`
  * `1 <= quantities[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach1_test.py`](../../../../../../test/python/binary_search/lc_2064_minimized_maximum_of_products_distributed_to_any_store/Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach1_test.py) · [`Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach2_test.py`](../../../../../../test/python/binary_search/lc_2064_minimized_maximum_of_products_distributed_to_any_store/Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach1.py`](./Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach1.py)

```python
class Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach1:
    def can_distribute(self, x: int, quantities: List[int], n: int) -> bool:
        # Pointer to the first not fully distributed product type
        j = 0
        # Remaining quantity of the jth product type
        remaining = quantities[j]

        # Loop through each store
        for i in range(n):
            # Check if the remaining quantity of the jth product type
            # can be fully distributed to the ith store
            if remaining <= x:
                # If yes, move the pointer to the next product type
                j += 1
                # Check if all products have been distributed
                if j == len(quantities):
                    return True
                else:
                    remaining = quantities[j]
            else:
                # Distribute the maximum possible quantity (x) to the ith store
                remaining -= x

        return False

    def minimizedMaximum(self, n: int, quantities: List[int]) -> int:
        # Initialize the boundaries of the binary search
        left = 0
        right = max(quantities)

        # Perform binary search until the boundaries converge
        while left < right:
            middle = (left + right) // 2
            if self.can_distribute(middle, quantities, n):
                # Try for a smaller maximum
                right = middle
            else:
                # Increase the minimum possible maximum
                left = middle + 1

        return left
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach2.py`](./Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach2.py)

```python
class Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach2:
    def minimizedMaximum(self, n, quantities):
        m = len(quantities)

        # Create a list of tuples (-ratio, quantity, stores_assigned)
        type_store_pairs = [(-q, q, 1) for q in quantities]

        # Use heapq.heapify() to convert the list into a heap in O(m) time
        heapq.heapify(type_store_pairs)

        # Iterate over the remaining n - m stores
        for _ in range(n - m):
            # Pop the element with the maximum ratio (due to negative sign it's min-heap)
            (
                neg_ratio,
                total_quantity_of_type,
                stores_assigned_to_type,
            ) = heapq.heappop(type_store_pairs)

            # Calculate the new ratio after assigning one more store
            new_stores_assigned_to_type = stores_assigned_to_type + 1
            new_ratio = total_quantity_of_type / new_stores_assigned_to_type

            # Push the updated pair back into the heap
            heapq.heappush(
                type_store_pairs,
                (
                    -new_ratio,
                    total_quantity_of_type,
                    new_stores_assigned_to_type,
                ),
            )

        # Pop the first element to get the final ratio
        _, total_quantity_of_type, stores_assigned_to_type = heapq.heappop(
            type_store_pairs
        )

        # Return the maximum minimum ratio
        return math.ceil(total_quantity_of_type / stores_assigned_to_type)
```
