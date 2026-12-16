[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #2558 — Take Gifts From the Richest Pile (Python)

## 📖 Problem Statement

You are given an integer array `gifts` denoting the number of gifts in various piles. Every second, you do the following:

  * Choose the pile with the maximum number of gifts.
  * If there is more than one pile with the maximum number of gifts, choose any.
  * Reduce the number of gifts in the pile to the floor of the square root of the original number of gifts in the pile.



Return _the number of gifts remaining after_`k` _seconds._

**Example 1:**
    
    
    **Input:** gifts = [25,64,9,4,100], k = 4
    **Output:** 29
    **Explanation:** 
    The gifts are taken in the following way:
    - In the first second, the last pile is chosen and 10 gifts are left behind.
    - Then the second pile is chosen and 8 gifts are left behind.
    - After that the first pile is chosen and 5 gifts are left behind.
    - Finally, the last pile is chosen again and 3 gifts are left behind.
    The final remaining gifts are [5,8,9,4,3], so the total number of gifts remaining is 29.
    

**Example 2:**
    
    
    **Input:** gifts = [1,1,1,1], k = 4
    **Output:** 4
    **Explanation:** 
    In this case, regardless which pile you choose, you have to leave behind 1 gift in each pile. 
    That is, you can't take any pile with you. 
    So, the total gifts remaining are 4.
    

**Constraints:**

  * `1 <= gifts.length <= 10^3`
  * `1 <= gifts[i] <= 10^9`
  * `1 <= k <= 10^3`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2558_TakeGiftsFromTheRichestPile_Approach1_test.py`](../../../../../../test/python/heaps/lc_2558_take_gifts_from_the_richest_pile/Solution2558_TakeGiftsFromTheRichestPile_Approach1_test.py) · [`Solution2558_TakeGiftsFromTheRichestPile_Approach2_test.py`](../../../../../../test/python/heaps/lc_2558_take_gifts_from_the_richest_pile/Solution2558_TakeGiftsFromTheRichestPile_Approach2_test.py) · [`Solution2558_TakeGiftsFromTheRichestPile_Approach3_test.py`](../../../../../../test/python/heaps/lc_2558_take_gifts_from_the_richest_pile/Solution2558_TakeGiftsFromTheRichestPile_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2558_TakeGiftsFromTheRichestPile_Approach1.py`](./Solution2558_TakeGiftsFromTheRichestPile_Approach1.py)

```python
class Solution2558_TakeGiftsFromTheRichestPile_Approach1:
    def pickGifts(self, gifts: List[int], k: int) -> int:
        n = len(gifts)

        # Perform the operation k times
        for _ in range(k):
            # Initialize the index of the richest pile (maximum element)
            richest_pile_index = 0

            # Iterate through the array to find the index of the maximum element
            for current_pile_index in range(n):
                # If we find a new maximum, update the index
                if gifts[richest_pile_index] < gifts[current_pile_index]:
                    richest_pile_index = current_pile_index

            # Replace the richest pile with the floor of its square root
            gifts[richest_pile_index] = math.isqrt(gifts[richest_pile_index])

        # Calculate the sum of the remaining gifts in the array
        number_of_remaining_gifts = sum(gifts)

        return number_of_remaining_gifts
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2558_TakeGiftsFromTheRichestPile_Approach2.py`](./Solution2558_TakeGiftsFromTheRichestPile_Approach2.py)

```python
class Solution2558_TakeGiftsFromTheRichestPile_Approach2:
    def pickGifts(self, gifts: List[int], k: int) -> int:
        n = len(gifts)

        # Create a copy of the gifts array and sort it
        sorted_gifts = sorted(gifts)

        # Perform the operation k times
        for _ in range(k):
            max_element = sorted_gifts[-1]
            sorted_gifts.pop()

            # Find the index where the square root of max_element should be inserted
            sqrt_value = math.isqrt(max_element)
            spot_of_sqrt = bisect.bisect_right(sorted_gifts, sqrt_value)

            # Insert the square root value at the correct position
            sorted_gifts.insert(spot_of_sqrt, sqrt_value)

        # Calculate the sum of the remaining elements in the sorted array
        number_of_remaining_gifts = sum(sorted_gifts)

        return number_of_remaining_gifts
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2558_TakeGiftsFromTheRichestPile_Approach3.py`](./Solution2558_TakeGiftsFromTheRichestPile_Approach3.py)

```python
class Solution2558_TakeGiftsFromTheRichestPile_Approach3:
    def pickGifts(self, gifts: List[int], k: int) -> int:
        # Create a max-heap from the 'gifts' array (negating values to simulate max-heap)
        gifts_heap = [-gift for gift in gifts]
        heapq.heapify(gifts_heap)

        # Perform the operation 'k' times
        for _ in range(k):
            # Get the maximum element from the heap (top element)
            max_element = -heapq.heappop(gifts_heap)

            # Insert the floor of the square root of the maximum element back into the heap
            heapq.heappush(gifts_heap, -math.isqrt(max_element))

        # Accumulate the sum of the elements in the heap
        number_of_remaining_gifts = -sum(gifts_heap)

        return number_of_remaining_gifts
```
