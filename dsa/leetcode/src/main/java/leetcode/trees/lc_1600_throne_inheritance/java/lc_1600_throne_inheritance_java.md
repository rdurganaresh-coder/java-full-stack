<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1600 — Throne Inheritance

### *Trees & Tries · Hash Table, Tree, Depth-First Search, Design*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1600** | 🟡 Medium | Hash Table, Tree, Depth-First Search, Design | [`Solution1600_ThroneInheritance.java`](./Solution1600_ThroneInheritance.java) | [Open Problem](https://leetcode.com/problems/throne-inheritance/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A kingdom consists of a king, his children, his grandchildren, and so on. Every once in a while, someone in the family dies or a child is born.

The kingdom has a well-defined order of inheritance that consists of the king as the first member. Let's define the recursive function `Successor(x, curOrder)`, which given a person `x` and the inheritance order so far, returns who should be the next person after `x` in the order of inheritance.
    
    
    Successor(x, curOrder):
        if x has no children or all of x's children are in curOrder:
            if x is the king return null
            else return Successor(x's parent, curOrder)
        else return x's oldest child who's not in curOrder
    

For example, assume we have a kingdom that consists of the king, his children Alice and Bob (Alice is older than Bob), and finally Alice's son Jack.

  1. In the beginning, `curOrder` will be `["king"]`.
  2. Calling `Successor(king, curOrder)` will return Alice, so we append to `curOrder` to get `["king", "Alice"]`.
  3. Calling `Successor(Alice, curOrder)` will return Jack, so we append to `curOrder` to get `["king", "Alice", "Jack"]`.
  4. Calling `Successor(Jack, curOrder)` will return Bob, so we append to `curOrder` to get `["king", "Alice", "Jack", "Bob"]`.
  5. Calling `Successor(Bob, curOrder)` will return `null`. Thus the order of inheritance will be `["king", "Alice", "Jack", "Bob"]`.



Using the above function, we can always obtain a unique order of inheritance.

Implement the `ThroneInheritance` class:

  * `ThroneInheritance(string kingName)` Initializes an object of the `ThroneInheritance` class. The name of the king is given as part of the constructor.
  * `void birth(string parentName, string childName)` Indicates that `parentName` gave birth to `childName`.
  * `void death(string name)` Indicates the death of `name`. The death of the person doesn't affect the `Successor` function nor the current inheritance order. You can treat it as just marking the person as dead.
  * `string[] getInheritanceOrder()` Returns a list representing the current order of inheritance **excluding** dead people.



**Example 1:**
    
    
    **Input**
    ["ThroneInheritance", "birth", "birth", "birth", "birth", "birth", "birth", "getInheritanceOrder", "death", "getInheritanceOrder"]
    [["king"], ["king", "andy"], ["king", "bob"], ["king", "catherine"], ["andy", "matthew"], ["bob", "alex"], ["bob", "asha"], [null], ["bob"], [null]]
    **Output**
    [null, null, null, null, null, null, null, ["king", "andy", "matthew", "bob", "alex", "asha", "catherine"], null, ["king", "andy", "matthew", "alex", "asha", "catherine"]]
    
    **Explanation**
    ThroneInheritance t= new ThroneInheritance("king"); // order: **king**
    t.birth("king", "andy"); // order: king > **andy**
    t.birth("king", "bob"); // order: king > andy > **bob**
    t.birth("king", "catherine"); // order: king > andy > bob > **catherine**
    t.birth("andy", "matthew"); // order: king > andy > **matthew** > bob > catherine
    t.birth("bob", "alex"); // order: king > andy > matthew > bob > **alex** > catherine
    t.birth("bob", "asha"); // order: king > andy > matthew > bob > alex > **asha** > catherine
    t.getInheritanceOrder(); // return ["king", "andy", "matthew", "bob", "alex", "asha", "catherine"]
    t.death("bob"); // order: king > andy > matthew > **~~bob~~** > alex > asha > catherine
    t.getInheritanceOrder(); // return ["king", "andy", "matthew", "alex", "asha", "catherine"]
    

**Constraints:**

  * `1 <= kingName.length, parentName.length, childName.length, name.length <= 15`
  * `kingName`, `parentName`, `childName`, and `name` consist of lowercase English letters only.
  * All arguments `childName` and `kingName` are **distinct**.
  * All `name` arguments of `death` will be passed to either the constructor or as `childName` to `birth` first.
  * For each call to `birth(parentName, childName)`, it is guaranteed that `parentName` is alive.
  * At most `10^5` calls will be made to `birth` and `death`.
  * At most `10` calls will be made to `getInheritanceOrder`.

---

## ☕ Java Solutions

### 💡 Approach 1: Dynamic Family Tree with Inheritance Order (DFS-Based) — [`Solution1600_ThroneInheritance.java`](./Solution1600_ThroneInheritance.java)

#### 📝 Explanation

**Intuition**

The problem models a **royal inheritance system** — where births and deaths affect the order of succession.
We can represent the family tree as a **graph (tree)** where each person’s children are stored in order of birth.
The inheritance order is then simply a **preorder traversal** (visit current → then all children recursively), skipping any dead members.

**Approach**

1. **Data Structures Used:**
   - `Map<String, List<String>> children` → stores parent → list of children.
   - `Set<String> dead` → tracks dead members.
   - `String king` → stores the original king’s name.

2. **Operations:**
   - `birth(parent, child)` → adds a new child to the parent’s child list.
   - `death(name)` → marks a person as dead in the `dead` set.
   - `getInheritanceOrder()` → performs DFS starting from the king to construct the current succession order.

3. **DFS Traversal Logic:**
   - If the current person is not dead, add them to the result.
   - Recursively visit all their children in order of birth.

This ensures the order respects both birth order and removal of dead individuals.

**🔗 Join the DSA Group**

Guys, you can join the group for any doubts and connect with other coders.
Discuss problems, share solutions, and grow together.

👉 [Join the WhatsApp Group Now](https://chat.whatsapp.com/Bq2L17JF1cdDsYv1LYCXMH)

**Complexity**

- **Time Complexity:** O(N) — Each person and their children are visited once in DFS.
- **Space Complexity:** O(N) — For storing children and dead sets, and recursion stack.

_Explanation source: [original post](https://leetcode.com/problems/throne-inheritance/solutions/7331379/)_

```java
import java.util.*;

public class Solution1600_ThroneInheritance {
    class ThroneInheritance {
    
        Map<String, List<String>> children;
        Set<String> dead;
        String king;
    
        public ThroneInheritance(String kingName) {
            children = new HashMap<>();
            dead = new HashSet<>();
            children.put(kingName, new ArrayList<>());
            king = kingName;
        }
        
        public void birth(String parentName, String childName) {
            children.putIfAbsent(parentName, new ArrayList<>());
            children.get(parentName).add(childName);
        }
        
        public void death(String name) {
            dead.add(name);
        }
        
        public List<String> getInheritanceOrder() {
            List<String> order = new ArrayList<>();
            dfs(king, order);
            return order;
        }
    
        public void dfs(String name, List<String> thrones) {
            if (!dead.contains(name)) {
                thrones.add(name);
            }
            List<String> childs = children.get(name);
            if (childs == null) return;
            for (String a : childs) {
                dfs(a, thrones);
            }
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1600_ThroneInheritanceTest.java`](../../../../../../test/java/leetcode/trees/lc_1600_throne_inheritance/java/Solution1600_ThroneInheritanceTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
