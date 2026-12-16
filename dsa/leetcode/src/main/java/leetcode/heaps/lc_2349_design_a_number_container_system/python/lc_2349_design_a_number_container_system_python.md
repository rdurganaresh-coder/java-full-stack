[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #2349 — Design a Number Container System (Python)

## 📖 Problem Statement

Design a number container system that can do the following:

  * **Insert** or **Replace** a number at the given index in the system.
  * **Return** the smallest index for the given number in the system.



Implement the `NumberContainers` class:

  * `NumberContainers()` Initializes the number container system.
  * `void change(int index, int number)` Fills the container at `index` with the `number`. If there is already a number at that `index`, replace it.
  * `int find(int number)` Returns the smallest index for the given `number`, or `-1` if there is no index that is filled by `number` in the system.



**Example 1:**
    
    
    **Input**
    ["NumberContainers", "find", "change", "change", "change", "change", "find", "change", "find"]
    [[], [10], [2, 10], [1, 10], [3, 10], [5, 10], [10], [1, 20], [10]]
    **Output**
    [null, -1, null, null, null, null, 1, null, 2]
    
    **Explanation**
    NumberContainers nc = new NumberContainers();
    nc.find(10); // There is no index that is filled with number 10. Therefore, we return -1.
    nc.change(2, 10); // Your container at index 2 will be filled with number 10.
    nc.change(1, 10); // Your container at index 1 will be filled with number 10.
    nc.change(3, 10); // Your container at index 3 will be filled with number 10.
    nc.change(5, 10); // Your container at index 5 will be filled with number 10.
    nc.find(10); // Number 10 is at the indices 1, 2, 3, and 5. Since the smallest index that is filled with 10 is 1, we return 1.
    nc.change(1, 20); // Your container at index 1 will be filled with number 20. Note that index 1 was filled with 10 and then replaced with 20. 
    nc.find(10); // Number 10 is at the indices 2, 3, and 5. The smallest index that is filled with 10 is 2. Therefore, we return 2.
    

**Constraints:**

  * `1 <= index, number <= 10^9`
  * At most `10^5` calls will be made **in total** to `change` and `find`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2349_DesignANumberContainerSystem_Approach1_test.py`](../../../../../../test/python/heaps/lc_2349_design_a_number_container_system/Solution2349_DesignANumberContainerSystem_Approach1_test.py) · [`Solution2349_DesignANumberContainerSystem_Approach2_test.py`](../../../../../../test/python/heaps/lc_2349_design_a_number_container_system/Solution2349_DesignANumberContainerSystem_Approach2_test.py) · [`Solution2349_DesignANumberContainerSystem_Approach3_test.py`](../../../../../../test/python/heaps/lc_2349_design_a_number_container_system/Solution2349_DesignANumberContainerSystem_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2349_DesignANumberContainerSystem_Approach1.py`](./Solution2349_DesignANumberContainerSystem_Approach1.py)

```python
class NumberContainers:

    def __init__(self):
        # Initializing the defaultdict with SortedSet and the regular dictionary
        # Map from number to set of indices
        self.number_to_indices = collections.defaultdict(SortedSet)
        # Map from index to number
        self.index_to_number = {}

    def change(self, index: int, number: int) -> None:
        # If index already has a number, remove it from the old number's index set
        if index in self.index_to_number:
            previous_number = self.index_to_number[index]
            self.number_to_indices[previous_number].remove(index)
            if not self.number_to_indices[previous_number]:
                del self.number_to_indices[previous_number]

        # Update the number and add the index to the new number's set
        self.index_to_number[index] = number
        self.number_to_indices[number].add(index)

    def find(self, number: int) -> int:
        # Return the smallest index for the given number, or -1 if not found
        if number in self.number_to_indices and self.number_to_indices[number]:
            return self.number_to_indices[number][0]
        return -1


# Your NumberContainers object will be instantiated and called as such:
# obj = NumberContainers()
# obj.change(index,number)
# param_2 = obj.find(number)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2349_DesignANumberContainerSystem_Approach2.py`](./Solution2349_DesignANumberContainerSystem_Approach2.py)

```python
class NumberContainers:
    def __init__(self):
        # Map to store number -> min heap of indices
        self.number_to_indices = defaultdict(list)
        # Map to store index -> number
        self.index_to_numbers = {}

    def change(self, index: int, number: int) -> None:
        # Update index to number mapping
        self.index_to_numbers[index] = number

        # Add index to the min heap for this number
        heapq.heappush(self.number_to_indices[number], index)

    def find(self, number: int) -> int:
        # If number doesn't exist in our map
        if not self.number_to_indices[number]:
            return -1

        # Keep checking top element until we find valid index
        while self.number_to_indices[number]:
            index = self.number_to_indices[number][0]

            # If index still maps to our target number, return it
            if self.index_to_numbers.get(index) == number:
                return index

            # Otherwise remove this stale index
            heapq.heappop(self.number_to_indices[number])
        return -1


# Your NumberContainers object will be instantiated and called as such:
# obj = NumberContainers()
# obj.change(index,number)
# param_2 = obj.find(number)
```

### 🐍 Python 3: 🚀 Beats 100% | Simple Solution | Beginner-Friendly | HashMap + Priority Queue 🔥 — [`Solution2349_DesignANumberContainerSystem_Approach3.py`](./Solution2349_DesignANumberContainerSystem_Approach3.py)

#### 📝 Explanation

**Youtube**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

---

**🔹 Implement NumberContainers Class Efficiently | O(log N) 🔹**

**🧠 Intuition**

The problem requires us to **efficiently track indices and values** so that we can:
1. **Update an index with a new number** (`change(index, number)`).
2. **Find the smallest index storing a specific number** (`find(number)`).

**Key Observations**

- **Use a HashMap (`index_val`)** to store `index -> number`.
- **Use a MinHeap (Priority Queue) (`res`)** to keep track of the **smallest index** for each number.
- If we update an index with a new number, we **remove it from the old number’s heap**.

---

**💡 Approach**

1. **Use HashMaps & MinHeap for Efficiency**
   - `index_val`: **Stores the number at each index**.
   - `res`: **Maps each number to a MinHeap of indices**.
2. **Efficient Updates**
   - If an index changes, remove the old value from its heap.
   - Add the new index to the heap of its new number.
3. **Find the smallest index of a number in O(log N)** using a MinHeap.

📌 **Heap operations are log-time**, making this approach optimal.

---

**🚀 Code Implementations**

**🔷 Java Solution**

---

**🔷 C++ Solution**

---

**🔷 Python Solution**

---

**🔷 JavaScript Solution**

---

**⏱ Complexity Analysis**

- **Time Complexity:**
  - **`change(index, number)`** → **O(log N)** (Heap insert)
  - **`find(number)`** → **O(log N)** (Heap cleanup)

- **Space Complexity:** **O(N)** (Storing indices in hash maps & heaps)

---

**✅ Edge Cases Considered**

🔹 **Single update and query** `[change(1, 10), find(10)]` → `1`
🔹 **Multiple updates on same index** `[change(1, 10), change(1, 20), find(10)]` → `-1`
🔹 **Queries for non-existent numbers** `[change(1, 5), find(3)]` → `-1`

---

**🔥 Why This Solution is Optimal?**

✅ **Efficient O(log N) operations** (Heap for fast min lookups)
✅ **Avoids direct heap removals** (Uses lazy deletion)
✅ **Handles large inputs efficiently**

🚀 **This solution is highly optimized and beats 100% in runtime & memory!** 🚀

---

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

_Explanation source: [original post](https://leetcode.com/problems/design-a-number-container-system/solutions/6391595/)_

```python
class NumberContainers:
    def __init__(self):
        self.index_val = {}  
        self.res = {}  
    def change(self, index: int, number: int) -> None:
        if index in self.index_val:
            prevNum = self.index_val[index]
            if prevNum == number:
                return

        self.index_val[index] = number

        if number not in self.res:
            self.res[number] = []
        heapq.heappush(self.res[number], index)

    def find(self, number: int) -> int:
        if number not in self.res:
            return -1

        while self.res[number] and self.index_val[self.res[number][0]] != number:
            heapq.heappop(self.res[number])

        return self.res[number][0] if self.res[number] else -1
```
