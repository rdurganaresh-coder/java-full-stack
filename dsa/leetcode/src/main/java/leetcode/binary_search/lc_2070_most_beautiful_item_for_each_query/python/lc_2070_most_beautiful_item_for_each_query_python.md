[← Back to Binary Search](../../README.md)

# 🧩 #2070 — Most Beautiful Item for Each Query (Python)

## 📖 Problem Statement

You are given a 2D integer array `items` where `items[i] = [price_i, beauty_i]` denotes the **price** and **beauty** of an item respectively.

You are also given a **0-indexed** integer array `queries`. For each `queries[j]`, you want to determine the **maximum beauty** of an item whose **price** is **less than or equal** to `queries[j]`. If no such item exists, then the answer to this query is `0`.

Return _an array_`answer` _of the same length as_`queries` _where_`answer[j]`_is the answer to the_`j^th` _query_.

**Example 1:**
    
    
    **Input:** items = [[1,2],[3,2],[2,4],[5,6],[3,5]], queries = [1,2,3,4,5,6]
    **Output:** [2,4,5,5,6,6]
    **Explanation:**
    - For queries[0]=1, [1,2] is the only item which has price <= 1. Hence, the answer for this query is 2.
    - For queries[1]=2, the items which can be considered are [1,2] and [2,4]. 
      The maximum beauty among them is 4.
    - For queries[2]=3 and queries[3]=4, the items which can be considered are [1,2], [3,2], [2,4], and [3,5].
      The maximum beauty among them is 5.
    - For queries[4]=5 and queries[5]=6, all items can be considered.
      Hence, the answer for them is the maximum beauty of all items, i.e., 6.
    

**Example 2:**
    
    
    **Input:** items = [[1,2],[1,2],[1,3],[1,4]], queries = [1]
    **Output:** [4]
    **Explanation:** 
    The price of every item is equal to 1, so we choose the item with the maximum beauty 4. 
    Note that multiple items can have the same price and/or beauty.  
    

**Example 3:**
    
    
    **Input:** items = [[10,1000]], queries = [5]
    **Output:** [0]
    **Explanation:**
    No item has a price less than or equal to 5, so no item can be chosen.
    Hence, the answer to the query is 0.
    

**Constraints:**

  * `1 <= items.length, queries.length <= 10^5`
  * `items[i].length == 2`
  * `1 <= price_i, beauty_i, queries[j] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2070_MostBeautifulItemForEachQuery_Approach1_test.py`](../../../../../../test/python/binary_search/lc_2070_most_beautiful_item_for_each_query/Solution2070_MostBeautifulItemForEachQuery_Approach1_test.py) · [`Solution2070_MostBeautifulItemForEachQuery_Approach2_test.py`](../../../../../../test/python/binary_search/lc_2070_most_beautiful_item_for_each_query/Solution2070_MostBeautifulItemForEachQuery_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2070_MostBeautifulItemForEachQuery_Approach1.py`](./Solution2070_MostBeautifulItemForEachQuery_Approach1.py)

```python
class Solution2070_MostBeautifulItemForEachQuery_Approach1:
    def maximumBeauty(
        self, items: List[List[int]], queries: List[int]
    ) -> List[int]:
        # Sort and store max beauty
        items.sort(key=lambda x: x[0])

        max_beauty = items[0][1]
        for i in range(len(items)):
            max_beauty = max(max_beauty, items[i][1])
            items[i][1] = max_beauty

        return [self.binary_search(items, q) for q in queries]

    def binary_search(self, items, target_price):
        left, right = 0, len(items) - 1
        max_beauty = 0
        while left <= right:
            mid = (left + right) // 2
            if items[mid][0] > target_price:
                right = mid - 1
            else:
                # Found viable price. Keep moving to right
                max_beauty = max(max_beauty, items[mid][1])
                left = mid + 1
        return max_beauty
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2070_MostBeautifulItemForEachQuery_Approach2.py`](./Solution2070_MostBeautifulItemForEachQuery_Approach2.py)

```python
class Solution2070_MostBeautifulItemForEachQuery_Approach2:
    def maximumBeauty(self, items, queries):
        ans = [0] * len(queries)

        # sort both items and queries in ascending order
        items.sort(key=lambda x: x[0])

        queries_with_indices = [[queries[i], i] for i in range(len(queries))]

        queries_with_indices.sort(key=lambda x: x[0])

        item_index = 0
        max_beauty = 0

        for i in range(len(queries)):
            query = queries_with_indices[i][0]
            original_index = queries_with_indices[i][1]

            while item_index < len(items) and items[item_index][0] <= query:
                max_beauty = max(max_beauty, items[item_index][1])
                item_index += 1

            ans[original_index] = max_beauty

        return ans
```
