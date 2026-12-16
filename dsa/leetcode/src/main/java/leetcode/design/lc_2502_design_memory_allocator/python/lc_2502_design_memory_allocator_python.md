[← Back to Design & Data Structures](../../README.md)

# 🧩 #2502 — Design Memory Allocator (Python)

## 📖 Problem Statement

You are given an integer `n` representing the size of a **0-indexed** memory array. All memory units are initially free.

You have a memory allocator with the following functionalities:

  1. **Allocate** a block of `size` consecutive free memory units and assign it the id `mID`.
  2. **Free** all memory units with the given id `mID`.



**Note** that:

  * Multiple blocks can be allocated to the same `mID`.
  * You should free all the memory units with `mID`, even if they were allocated in different blocks.



Implement the `Allocator` class:

  * `Allocator(int n)` Initializes an `Allocator` object with a memory array of size `n`.
  * `int allocate(int size, int mID)` Find the **leftmost** block of `size` **consecutive** free memory units and allocate it with the id `mID`. Return the block's first index. If such a block does not exist, return `-1`.
  * `int freeMemory(int mID)` Free all memory units with the id `mID`. Return the number of memory units you have freed.



**Example 1:**
    
    
    **Input**
    ["Allocator", "allocate", "allocate", "allocate", "freeMemory", "allocate", "allocate", "allocate", "freeMemory", "allocate", "freeMemory"]
    [[10], [1, 1], [1, 2], [1, 3], [2], [3, 4], [1, 1], [1, 1], [1], [10, 2], [7]]
    **Output**
    [null, 0, 1, 2, 1, 3, 1, 6, 3, -1, 0]
    
    **Explanation**
    Allocator loc = new Allocator(10); // Initialize a memory array of size 10. All memory units are initially free.
    loc.allocate(1, 1); // The leftmost block's first index is 0. The memory array becomes [**1** ,_,_,_,_,_,_,_,_,_]. We return 0.
    loc.allocate(1, 2); // The leftmost block's first index is 1. The memory array becomes [1,**2** ,_,_,_,_,_,_,_,_]. We return 1.
    loc.allocate(1, 3); // The leftmost block's first index is 2. The memory array becomes [1,2,**3** ,_,_,_,_,_,_,_]. We return 2.
    loc.freeMemory(2); // Free all memory units with mID 2. The memory array becomes [1,_, 3,_,_,_,_,_,_,_]. We return 1 since there is only 1 unit with mID 2.
    loc.allocate(3, 4); // The leftmost block's first index is 3. The memory array becomes [1,_,3,**4** ,**4** ,**4** ,_,_,_,_]. We return 3.
    loc.allocate(1, 1); // The leftmost block's first index is 1. The memory array becomes [1,**1** ,3,4,4,4,_,_,_,_]. We return 1.
    loc.allocate(1, 1); // The leftmost block's first index is 6. The memory array becomes [1,1,3,4,4,4,**1** ,_,_,_]. We return 6.
    loc.freeMemory(1); // Free all memory units with mID 1. The memory array becomes [_,_,3,4,4,4,_,_,_,_]. We return 3 since there are 3 units with mID 1.
    loc.allocate(10, 2); // We can not find any free block with 10 consecutive free memory units, so we return -1.
    loc.freeMemory(7); // Free all memory units with mID 7. The memory array remains the same since there is no memory unit with mID 7. We return 0.
    

**Constraints:**

  * `1 <= n, size, mID <= 1000`
  * At most `1000` calls will be made to `allocate` and `freeMemory`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2502_DesignMemoryAllocator_Approach1_test.py`](../../../../../../test/python/design/lc_2502_design_memory_allocator/Solution2502_DesignMemoryAllocator_Approach1_test.py) · [`Solution2502_DesignMemoryAllocator_Approach2_test.py`](../../../../../../test/python/design/lc_2502_design_memory_allocator/Solution2502_DesignMemoryAllocator_Approach2_test.py)

### 🐍 Python 1: [Python3] Brute Force -> Optimal Solution (Beats 99%)  — [`Solution2502_DesignMemoryAllocator_Approach1.py`](./Solution2502_DesignMemoryAllocator_Approach1.py)

#### 📝 Explanation

This is a very nice question, but good luck solving if you don't know how malloc() and free() are implemented.

BRUTE FORCE SOLUTION:
This is a fairly simple simulation question, but it's much too slow!

OPTIMAL SOLUTION:

Essentially we have a free list which contaisn every chunk of free memory. The nodes in the free list have two attributes, the index in the memory array it starts at and the size of the free memory.

So you can imagine if we had two chunks of memory that were free, they might be represented by two nodes e.g.

FreeNode(0,2) -> FreeNode(4,5)

So this would mean the memory arr would be smth like
f = free
o = occupied
[f,f,o,o,f,f,f,f,f] (could be more occupied at the end)

Now we also need something to keep track of the occupied pieces of memory, which is going to be a dictionary. Since memoryId is not a unique identifier. The key is going to be the memoryId and the value is a list of memory blocks, where each memory block has the starting index and the size.

We also have to keep in mind that if we have two adjacent free nodes we have to combine them, say we had a free node from idx 0-2 and another free node from 3-4 and we attempt to allocate a chunk of size 4. Even though we have enough contigious memory it'll return -1.

Moving onto the main logic for allocate. This is a first fit algorithim, which just means the first block that works is what we return, we're not concerned with finding the best fit (the smallest node that works). We walk through the nodes in our free list, and check if the size is sufficent. If so we append it as one of our blocks to the list associated with the key mID in our hashmap. We also must remove this from our free list (meaning we shrink the size of that free node, or get rid of it completely depending on whether or not we occupy the entire free node)

For free, we grab all the blocks of memory associated with that specific memoryID and track the total freed memory, and we add these as nodes to our free list, making sure when we add them we maintain it in ascending index order. After we've added them, there maybe adjacent free nodes so we combine them, and remove this mID from our allocated hashmap, and return the total freed memory.

_Explanation source: [original post](https://leetcode.com/problems/design-memory-allocator/solutions/7949041/)_

```python
class Allocator:
    def __init__(self, n: int):
        self.memory_arr = [0] * n
        self.memory_id_to_locations = {}
        self.free_list = []
        # this will have a free block and how big it is

    def allocate(self, size: int, mID: int) -> int:
        start_idx = 0
        for end_idx, byte in enumerate(self.memory_arr):
            curr_block = end_idx - start_idx + 1
            if byte != 0:
                start_idx = end_idx + 1
            elif curr_block >= size: # i think == also works here
                self.memory_arr[start_idx: end_idx + 1] = [mID] * curr_block
                return start_idx
        # first fit algorithim

        return -1 # wasnt allocated (should enver reach here?)

    def freeMemory(self, mID: int) -> int:
        count = 0
        for i, byte in enumerate(self.memory_arr):
            if byte == mID:
                count += 1
                self.memory_arr[i] = 0

        return count
```

### 🐍 Python 2: Python beats 90.51%, with Doubly Linked List — [`Solution2502_DesignMemoryAllocator_Approach2.py`](./Solution2502_DesignMemoryAllocator_Approach2.py)

```python
class Allocator:

    class Node:
        def __init__(self, index: int, size: int, id: int):
            self.index = index
            self.size = size
            self.id = id # -1 = free
            self.prev = None
            self.next = None

    def __init__(self, n: int):
        self.head = self.Node(0, n, -1)
        self.used = defaultdict(list) # id : [Node]

    def allocate(self, size: int, mID: int) -> int:
        node = self.head
        while node:
            if node.id == -1:
                if node.size >= size:
                    node.id = mID
                    if node.size > size: 
                        nextNode = self.Node(node.index + size, node.size - size, -1)
                        node.size = size
                        nextNext = node.next
                        node.next = nextNode
                        nextNode.prev = node
                        nextNode.next = nextNext
                        if nextNext:
                            nextNext.prev = nextNode
                    self.used[mID].append(node)
                    return node.index
            node = node.next
        return -1

    def freeMemory(self, mID: int) -> int:
        if mID not in self.used:
            return 0
        ret = 0
        for node in self.used[mID]:
            if node.id != mID:
                continue
            ret += node.size
            prevN = node.prev
            nextN = node.next
            node.id = -1
            if nextN and nextN.id == -1:
                # combine with next node
                node.size += nextN.size
                node.next = nextN.next
                if nextN.next:
                    nextN.next.prev = node
            if prevN and prevN.id == -1:
                # combine with prev node
                prevN.size += node.size
                prevN.next = node.next
                if node.next:
                    node.next.prev = prevN

        del self.used[mID]
        return ret




# Your Allocator object will be instantiated and called as such:
# obj = Allocator(n)
# param_1 = obj.allocate(size,mID)
# param_2 = obj.freeMemory(mID)
```
