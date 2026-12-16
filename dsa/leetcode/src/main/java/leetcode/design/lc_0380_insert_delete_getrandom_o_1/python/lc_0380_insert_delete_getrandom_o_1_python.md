[← Back to Design & Data Structures](../../README.md)

# 🧩 #380 — Insert Delete GetRandom O(1) (Python)

## 📖 Problem Statement

Implement the `RandomizedSet` class:

  * `RandomizedSet()` Initializes the `RandomizedSet` object.
  * `bool insert(int val)` Inserts an item `val` into the set if not present. Returns `true` if the item was not present, `false` otherwise.
  * `bool remove(int val)` Removes an item `val` from the set if present. Returns `true` if the item was present, `false` otherwise.
  * `int getRandom()` Returns a random element from the current set of elements (it's guaranteed that at least one element exists when this method is called). Each element must have the **same probability** of being returned.



You must implement the functions of the class such that each function works in **average** `O(1)` time complexity.

**Example 1:**
    
    
    **Input**
    ["RandomizedSet", "insert", "remove", "insert", "getRandom", "remove", "insert", "getRandom"]
    [[], [1], [2], [2], [], [1], [2], []]
    **Output**
    [null, true, false, true, 2, true, false, 2]
    
    **Explanation**
    RandomizedSet randomizedSet = new RandomizedSet();
    randomizedSet.insert(1); // Inserts 1 to the set. Returns true as 1 was inserted successfully.
    randomizedSet.remove(2); // Returns false as 2 does not exist in the set.
    randomizedSet.insert(2); // Inserts 2 to the set, returns true. Set now contains [1,2].
    randomizedSet.getRandom(); // getRandom() should return either 1 or 2 randomly.
    randomizedSet.remove(1); // Removes 1 from the set, returns true. Set now contains [2].
    randomizedSet.insert(2); // 2 was already in the set, so return false.
    randomizedSet.getRandom(); // Since 2 is the only number in the set, getRandom() will always return 2.
    

**Constraints:**

  * `-2^31 <= val <= 2^31 - 1`
  * At most `2 * 10^5` calls will be made to `insert`, `remove`, and `getRandom`.
  * There will be **at least one** element in the data structure when `getRandom` is called.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0380_InsertDeleteGetrandomO1_Approach1_test.py`](../../../../../../test/python/design/lc_0380_insert_delete_getrandom_o_1/Solution0380_InsertDeleteGetrandomO1_Approach1_test.py) · [`Solution0380_InsertDeleteGetrandomO1_Approach2_test.py`](../../../../../../test/python/design/lc_0380_insert_delete_getrandom_o_1/Solution0380_InsertDeleteGetrandomO1_Approach2_test.py)

### 🐍 Python 1: 【Video】Combine multiple data structures to leverage each one's strengths — [`Solution0380_InsertDeleteGetrandomO1_Approach1.py`](./Solution0380_InsertDeleteGetrandomO1_Approach1.py)

#### 📝 Explanation

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

**🎯 What You'll Learn From This Article**

- How to approach problems with constraints
- The idea of combining multiple data structures
- Design thinking to achieve O(1) operations
- The thought process behind "why this solution works"

---

**📚 Understanding the Problem's Essence**

**Requirements Specification**

- `insert(val)`: Insert value (no duplicates allowed)
- `remove(val)`: Remove value
- `getRandom()`: Get a random value
- **All operations must be O(1)**

**First Thing to Consider: "Why is this difficult?"**

Thinking normally...
- **Just use a Set?** → Can't get random elements
- **Just use a List?** → Removal becomes O(n)
- **Just use a Dictionary?** → Can't get random elements

**In other words, a single data structure cannot satisfy all requirements!**

---

**🧠 The Key to Solution: The "Combination" Approach**

**Paradigm Shift: "Let's leverage each structure's strengths"**

**What Lists are good at:**
- Index access O(1)
- Append to end O(1)
- Random access O(1)

**What Dictionaries are good at:**
- Existence check O(1)
- Search by value O(1)

**→ Use both and complement each other's weaknesses!**

**Design Philosophy: "Synchronization of Two Data Structures"**

**Why this combination?**
1. `values` enables random access
2. `valuesIdx` enables fast existence checks and position identification
3. By synchronizing both, we enjoy benefits of both

---

**🚀 Design Philosophy for Each Operation**

**insert Operation: "Simple is Best"**

**Why this design?**
- Appending to end is O(1)
- Dictionary existence check is also O(1)
- Store the addition position (index) in dictionary

**Important mindset:** "Don't complicate things. Keep it as simple as possible"

**getRandom Operation: "Leverage List's Power"**

**Why does this work?**
- Lists allow O(1) access to any index
- Random index generation is also O(1)

**Design Beauty:** 100% utilization of list characteristics

**remove Operation: "This is the Biggest Challenge"**

**Thinking normally...**

"Remove element from list → Shift everything → O(n)"

**Solution Idea: "Swap with Last Element"**

**Paradigm Shift:**
"If we move the element to be deleted to the end and then delete it, we don't need to shift anything!"

**Why this order?**

1. **Identify deletion position** → `index = self.valuesIdx[val]`
2. **Record new position of last element in dictionary** → `self.valuesIdx[self.values[-1]] = index`
3. **Delete record of element to remove from dictionary** → `del self.valuesIdx[val]`
4. **Move last element to deletion position** → `self.values[index] = self.values[-1]`
5. **Remove from end** → `self.values.pop()`

**Why this order is important:**
- To maintain consistency between dictionary and array
- To ensure data structures never contradict each other at any point

---

**🔍 Key Points in Design Thinking**

**1. Work Backwards from Constraints**

**O(1) constraint → Limited usable data structures**
- Array index access
- Dictionary key search
- Addition/deletion at end

**2. Understand Characteristics of Each Data Structure**

**Array (List):**
- ✅ Index access O(1)
- ✅ End operations O(1)
- ❌ Middle deletion O(n)
- ❌ Search by value O(n)

**Dictionary:**
- ✅ Search by key O(1)
- ✅ Addition/deletion O(1)
- ❌ Random access Impossible
- ❌ Order concept None

**3. Think of Combinations that Complement Weaknesses**

"Array's random access + Dictionary's fast search = Ultimate combination"

**4. Importance of Synchronization**

**Iron rule when using two data structures:**
"Always maintain consistency"

At any point during any operation, the relationship `values[i]` and `valuesIdx[values[i]] = i` must hold

---

**💡 Thought Patterns to Learn from This Problem**

**Pattern 1: "Constraint-Driven Design"**

Work backwards from constraints (O(1)) to determine usable techniques

**Pattern 2: "Data Structure Combination"**

Can't solve with one → Solve with combination of multiple

**Pattern 3: "Understanding Trade-offs"**

Increase space complexity to reduce time complexity

**Pattern 4: "Operation Order Design"**

Importance of order when manipulating multiple data structures

---

**🎯 Common Thinking Pitfalls**

**Pitfall 1: "Trying to solve with a single data structure"**

→ Develop the mindset of multiple combinations

**Pitfall 2: "Shifting elements in remove operation"**

→ Learn the "swap with last" technique

**Pitfall 3: "Forgetting synchronization"**

→ Always be conscious of consistency between two data structures

**Pitfall 4: "Wrong operation order"**

→ Design order that never creates contradictions at any point

---

**🚀 Applicable Problem Patterns**

**Problems where the same approach works**

1. **LRU Cache** - Dictionary + Doubly Linked List

2. **Min Stack** - Stack + Minimum Value Stack

**Common Pattern**

"Combine multiple data structures to leverage each one's strengths"

---

**🎪 Implementation Tips**

**1. First, organize requirements**

Clarify "what needs to be achievable"

**2. Consider ideal complexity for each operation**

Form hypotheses like "this should be doable in O(1)"

**3. Design to leverage data structure characteristics**

Think "what is this data structure good at?"

**4. Design synchronization of multiple data structures**

Prioritize "how to maintain consistency?"

**5. Consider edge cases**

Verify behavior in "empty state" and "single element state"

---

**💫 Summary: The Essence of Design Thinking**

The essence of this problem is **"creative innovation to satisfy constraints"**.

**Important thinking steps:**
1. **Understanding constraints** → O(1) limitation
2. **Problem decomposition** → Analyzing requirements for each operation
3. **Understanding tools** → Grasping data structure characteristics
4. **Combination thinking** → Combining multiple tools
5. **Design optimization** → Designing synchronization and order

**Mastering this thought process will enable you to solve similar "efficiency-demanding problems".**

What's important is the logical thinking behind "why this design works". Let's master the thought process, not just memorization!

---

_Explanation source: [original post](https://leetcode.com/problems/insert-delete-getrandom-o1/solutions/6979073/)_

```python
class RandomizedSet:

    def __init__(self):
        self.values = []
        self.valuesIdx = {} # value: index

    def insert(self, val: int) -> bool:
        if val in self.valuesIdx:
            return False

        self.valuesIdx[val] = len(self.values)
        self.values.append(val)

        return True

    def remove(self, val: int) -> bool:
        if val not in self.valuesIdx:
            return False

        index = self.valuesIdx[val]
        self.valuesIdx[self.values[-1]] = index
        del self.valuesIdx[val]
        self.values[index] = self.values[-1]
        self.values.pop()

        return True

    def getRandom(self) -> int:
        index = random.randint(0, len(self.values) - 1)
        return self.values[index]
```

### 🐍 Python 2: NeetCode Python — [`Solution0380_InsertDeleteGetrandomO1_Approach2.py`](./Solution0380_InsertDeleteGetrandomO1_Approach2.py)

```python
from random import choice


class RandomizedSet:

    def __init__(self):
        self.dict = {}
        self.list = []

    def insert(self, val: int) -> bool:
        if val in self.dict:
            return False

        self.dict[val] = len(self.list)
        self.list.append(val)

        return True

    def remove(self, val: int) -> bool:
        if val not in self.dict:
            return False

        idx, last_element = self.dict[val], self.list[-1]
        self.list[idx], self.dict[last_element] = last_element, idx
        self.list.pop()
        del self.dict[val]

        return True

    def getRandom(self) -> int:
        return choice(self.list)
```
