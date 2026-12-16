<a id="top"></a>

[← Back to Design & Data Structures](../../README.md)

<div align="center">

# 🧩 #380 — Insert Delete GetRandom O(1)

### *Design & Data Structures · Array, Hash Table, Math, Design, Randomized*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#380** | 🟡 Medium | Array, Hash Table, Math, Design, Randomized | [`Solution0380_InsertDeleteGetrandomO1_Approach1.java`](./Solution0380_InsertDeleteGetrandomO1_Approach1.java) · [`Solution0380_InsertDeleteGetrandomO1_Approach2.java`](./Solution0380_InsertDeleteGetrandomO1_Approach2.java) · [`Solution0380_InsertDeleteGetrandomO1_Approach3.java`](./Solution0380_InsertDeleteGetrandomO1_Approach3.java) | [Open Problem](https://leetcode.com/problems/insert-delete-getrandom-o1/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Combine multiple data structures to leverage each one's strengths — [`Solution0380_InsertDeleteGetrandomO1_Approach1.java`](./Solution0380_InsertDeleteGetrandomO1_Approach1.java)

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

```java
import java.util.*;

public class Solution0380_InsertDeleteGetrandomO1_Approach1 {
    class RandomizedSet {
    
        private List<Integer> values;
        private Map<Integer, Integer> valuesIdx;
    
        public RandomizedSet() {
            this.values = new ArrayList<>();
            this.valuesIdx = new HashMap<>();
        }
    
        public boolean insert(int val) {
            if (valuesIdx.containsKey(val)) {
                return false;
            }
    
            valuesIdx.put(val, values.size());
            values.add(val);
    
            return true;
        }
    
        public boolean remove(int val) {
            if (!valuesIdx.containsKey(val)) {
                return false;
            }
    
            int index = valuesIdx.get(val);
            valuesIdx.put(values.get(values.size() - 1), index);
            valuesIdx.remove(val);
            values.set(index, values.get(values.size() - 1));
            values.remove(values.size() - 1);
    
            return true;
        }
    
        public int getRandom() {
            int index = (int) (Math.random() * values.size());
            return values.get(index);
        }
    }
}
```

### 💡 Approach 2: Map and ArrayList 🧠| Clean Code & Easy Logic 🎯| Java, Python, C++, JavaScript🔥 — [`Solution0380_InsertDeleteGetrandomO1_Approach2.java`](./Solution0380_InsertDeleteGetrandomO1_Approach2.java)

#### 📝 Explanation

**🎲 Insert Delete GetRandom O(1)**

---

**Intuition**

A **Set** cannot be used directly because it is **unordered** — it doesn’t allow **index-based access**, which is required to fetch a random element efficiently.

To achieve **O(1)** for all operations (`insert`, `remove`, and `getRandom`):

* Use a **List** to store elements for random access.
* Use a **Map** to store each element’s index in the list for fast lookup and removal.
* When removing an element, **swap it with the last element** in the list and update the map, ensuring O(1) deletion.
* The **Random** class is used to quickly generate a random index.

---

**Approach**

1. **Insert**:

   * Check if value exists in map → if not, append it to list and record its index in map.
2. **Remove**:

   * Find the index from map.
   * Swap it with the last element in list.
   * Update the map and remove the last element.
3. **GetRandom**:

   * Generate a random index using `Random`.
   * Return the element at that index from list.

This combination of **List + Map** ensures every operation works in constant time.

---

**Complexity**

* **Time Complexity:** O(1) for all operations (`insert`, `remove`, `getRandom`)
* **Space Complexity:** O(n)

---

**Please Upvote 🙏**

_Explanation source: [original post](https://leetcode.com/problems/insert-delete-getrandom-o1/solutions/7260607/)_

```java
import java.util.*;

public class Solution0380_InsertDeleteGetrandomO1_Approach2 {
    // Java Solution
    class RandomizedSet {
        List<Integer> list;
        Map<Integer, Integer> map;
        Random random;
    
        public RandomizedSet() {
            list = new ArrayList<>();
            map = new HashMap<>();
            random = new Random();
        }
        
        public boolean insert(int val) {
            if(map.containsKey(val)){
                return false;
            }
            list.add(val);
            map.put(val,list.size()-1);
            return true;
        }
        
        public boolean remove(int val) {
            if(!map.containsKey(val)){
                return false;
            }
            // find index of val from map
            int index= map.get(val);
    
            // swap index with last element in list
            int lastElement = list.get(list.size()-1);
            list.set(index, lastElement);
            map.put(lastElement, index);
    
            // remove the last element from list
            list.remove(list.size()-1);
    
            // reflect changes in the map
            map.remove(val);
    
            return true;
        }
        
        public int getRandom() {
            // Generate a random index and return the corresponding value from the list
            int randomIndex = random.nextInt(list.size());
            return list.get(randomIndex);
        }
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0380_InsertDeleteGetrandomO1_Approach3.java`](./Solution0380_InsertDeleteGetrandomO1_Approach3.java)

```java
import java.util.*;

public class Solution0380_InsertDeleteGetrandomO1_Approach3 {
    class RandomizedSet {
        private Map<Integer, Integer> indexing;
        private List<Integer> numbers;
    
        public RandomizedSet() {
            this.indexing = new HashMap<>();
            this.numbers = new ArrayList<>();
        }
        
        // Append to the end, maintain indexing
        // Delete by swapping with the end, maintain indexing
        // Get random by getting a random index wrt list's size
    
        public boolean insert(int val) {
            if(this.indexing.containsKey(val)) {
                return false;
            }
            int indexInsert = this.numbers.size();
            this.numbers.add(val);
            this.indexing.put(val, indexInsert);
            return true;
        }
        
        public boolean remove(int val) {
            if(!this.indexing.containsKey(val)) {
                return false;
            }
    
            int lastIndex = this.numbers.size() - 1;
            int lastElement = this.numbers.get(lastIndex);
            int indexElement = this.indexing.get(val);
    
            // Swap with last element
            this.numbers.set(indexElement, lastElement);
    
            // Update indices [Add & Delete]
            this.indexing.put(lastElement, indexElement);
            this.indexing.remove(val);
    
            // Remove from list
            this.numbers.remove(lastIndex);
            return true;
        }
        
        public int getRandom() {
            int randomIndex = (int) (Math.random() * this.numbers.size());
            return this.numbers.get(randomIndex);
        }
    }
    
    /**
     * Your RandomizedSet object will be instantiated and called as such:
     * RandomizedSet obj = new RandomizedSet();
     * boolean param_1 = obj.insert(val);
     * boolean param_2 = obj.remove(val);
     * int param_3 = obj.getRandom();
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0380_InsertDeleteGetrandomO1_Approach1Test.java`](../../../../../../test/java/leetcode/design/lc_0380_insert_delete_getrandom_o_1/java/Solution0380_InsertDeleteGetrandomO1_Approach1Test.java)
- [`Solution0380_InsertDeleteGetrandomO1_Approach2Test.java`](../../../../../../test/java/leetcode/design/lc_0380_insert_delete_getrandom_o_1/java/Solution0380_InsertDeleteGetrandomO1_Approach2Test.java)
- [`Solution0380_InsertDeleteGetrandomO1_Approach3Test.java`](../../../../../../test/java/leetcode/design/lc_0380_insert_delete_getrandom_o_1/java/Solution0380_InsertDeleteGetrandomO1_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
