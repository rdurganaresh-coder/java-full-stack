<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #1206 — Design Skiplist

### *Linked Lists · Linked List, Design*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1206** | 🔴 Hard | Linked List, Design | [`Solution1206_DesignSkiplist_Approach1.java`](./Solution1206_DesignSkiplist_Approach1.java) · [`Solution1206_DesignSkiplist_Approach2.java`](./Solution1206_DesignSkiplist_Approach2.java) · [`Solution1206_DesignSkiplist_Approach3.java`](./Solution1206_DesignSkiplist_Approach3.java) | [Open Problem](https://leetcode.com/problems/design-skiplist/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Design a **Skiplist** without using any built-in libraries.

A **skiplist** is a data structure that takes `O(log(n))` time to add, erase and search. Comparing with treap and red-black tree which has the same function and performance, the code length of Skiplist can be comparatively short and the idea behind Skiplists is just simple linked lists.

For example, we have a Skiplist containing `[30,40,50,60,70,90]` and we want to add `80` and `45` into it. The Skiplist works this way:

![](./images/lc_1206_design_skiplist_img1.gif)  
Artyom Kalinin [CC BY-SA 3.0], via [Wikimedia Commons](https://commons.wikimedia.org/wiki/File:Skip_list_add_element-en.gif "Artyom Kalinin \[CC BY-SA 3.0 \(https://creativecommons.org/licenses/by-sa/3.0\)\], via Wikimedia Commons")

You can see there are many layers in the Skiplist. Each layer is a sorted linked list. With the help of the top layers, add, erase and search can be faster than `O(n)`. It can be proven that the average time complexity for each operation is `O(log(n))` and space complexity is `O(n)`.

See more about Skiplist: <https://en.wikipedia.org/wiki/Skip_list>

Implement the `Skiplist` class:

  * `Skiplist()` Initializes the object of the skiplist.
  * `bool search(int target)` Returns `true` if the integer `target` exists in the Skiplist or `false` otherwise.
  * `void add(int num)` Inserts the value `num` into the SkipList.
  * `bool erase(int num)` Removes the value `num` from the Skiplist and returns `true`. If `num` does not exist in the Skiplist, do nothing and return `false`. If there exist multiple `num` values, removing any one of them is fine.



Note that duplicates may exist in the Skiplist, your code needs to handle this situation.

**Example 1:**
    
    
    **Input**
    ["Skiplist", "add", "add", "add", "search", "add", "search", "erase", "erase", "search"]
    [[], [1], [2], [3], [0], [4], [1], [0], [1], [1]]
    **Output**
    [null, null, null, null, false, null, true, false, true, false]
    
    **Explanation**
    Skiplist skiplist = new Skiplist();
    skiplist.add(1);
    skiplist.add(2);
    skiplist.add(3);
    skiplist.search(0); // return False
    skiplist.add(4);
    skiplist.search(1); // return True
    skiplist.erase(0);  // return False, 0 is not in skiplist.
    skiplist.erase(1);  // return True
    skiplist.search(1); // return False, 1 has already been erased.

**Constraints:**

  * `0 <= num, target <= 2 * 10^4`
  * At most `5 * 10^4` calls will be made to `search`, `add`, and `erase`.

---

## ☕ Java Solutions

### 💡 Approach 1: Simple solution for the beginners. — [`Solution1206_DesignSkiplist_Approach1.java`](./Solution1206_DesignSkiplist_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Here i used method to solved this problem by using shrinkable listArray is much more similar to the concept of shrinkable hashmap.
**Approach**

<!-- Describe your approach to solving the problem. -->
step 0--> create own linked list.
step 1 --> create Array of listNode with shrinkable size.
step 2 --> now create some private some helper methods (resize , contains).
step 3 -->(for add) Now each index of bucket contain sorted and unique Elements.
step 4 --> (for deletion)deletions occurs by top of the buckets .
step 5 -->(for search) traverse each index of bucket for find elements

**Complexity**

- Operation      |	 Average Time    |   Worst Time   |   Space
- search()	     |      O(size)	     |     O(size)	  |   O(size)
- add()	         |      O(1)	     |      O(size)	  |   O(size)
- erase()	     |        O(1)	     |      O(size)	  |   O(size)
- resize()	     |        O(size)	 |      O(size)   |  O(size)

_Explanation source: [original post](https://leetcode.com/problems/design-skiplist/solutions/7337317/)_

```java
import java.util.*;

public class Solution1206_DesignSkiplist_Approach1 {
    public class Node {
        public int val ;
        public Node next;
        public Node(int val){
            this.val = val;
        }
        public Node(int val , Node next){
            this.val = val;
            this.next = next;
        }
    }
    class Skiplist {
     private Node[] buckets;
        private int size;
        private int cap;
        private static final int Capacity = 8;
        private static final double Lower_Limit = 0.25;
        private static final double Upper_Limit = 0.75;
        public Skiplist() {
             this.size = 0;
            this.cap = Capacity;
            this.buckets = new Node[cap];
        }
        
        public boolean search(int key) {
             for (int i = 0; i < cap; i++) {
                if (contain(i, key)) {
                    return true;
                }
            }
            return false;
        }
        
        public void add(int key) {
            int i = 0;
            while (i < cap) {
                if (!contain(i, key)) {
                    break;
                }
                i++;
            }
            if (i == cap) {
                return;
            }
            if (buckets[i] == null) {
                buckets[i] = new Node(key);
                size++;
                if ((double) size / cap > Upper_Limit) {
                    resize(2 * cap);
                }
                return;
            }
            if (buckets[i].val > key) { // if element at the head greater to the given key so add at head.
                buckets[i] = new Node(key, buckets[i]);
                size++;
                if ((double) size / cap > Upper_Limit) {
                    resize(2 * cap);
                }
                return;
            }
            Node head = buckets[i];
            Node temp = new Node(key);
            while (head.next != null) {
                if (head.next.val > key) {
                    break;
                }
                head = head.next;
            }
            temp.next = head.next;
            head.next = temp;
            size++;
            if ((double) size / cap > Upper_Limit) {
                resize(2 * cap);
            }
            return;
        }
    
        
       public boolean erase(int key) {
            int i = cap - 1;
            while (i >= 0) {
                if (contain(i, key)) {
                    break;
                }
                i--;
            }
            if(i  == -1)return false;
            Node head = buckets[i];
            Node prev = null;
            while (head != null) {
                if (head.val == key) {
                    if (prev == null) {
                        buckets[i] = buckets[i].next;
                    } else {
                        prev.next = head.next;
                    }
                    size--;
                    if ((double) size / cap < Lower_Limit && cap > Capacity) {
                        resize(cap / 2);
                    }
                    return true;
                }
                prev = head;
                head = head.next;
            }
            return false;
        }
    
         private boolean contain(int idx, int key) {
            Node head = buckets[idx];
            while (head != null) {
                if (head.val == key) {
                    return true;
                }
                head = head.next;
            }
            return false;
        }
        private void resize(int newcap) {
            int oldcap = cap;
            Node[] oldbucket = buckets;
            cap = newcap;
            buckets = new Node[cap];
            size = 0;
            for (int i = 0; i < oldcap; i++) {
                Node head = oldbucket[i];
                while (head != null) {
                    add(head.val);
                    head = head.next;
                }
            }
            return;
        }
    
    }
    
    /**
     * Your Skiplist object will be instantiated and called as such:
     * Skiplist obj = new Skiplist();
     * boolean param_1 = obj.search(target);
     * obj.add(num);
     * boolean param_3 = obj.erase(num);
     */
}
```

### 💡 Approach 2: Java | easy to understand — [`Solution1206_DesignSkiplist_Approach2.java`](./Solution1206_DesignSkiplist_Approach2.java)

#### 📝 Explanation

**Intuition**

"The Express Subway"
Imagine you are in a city with a very long street (your sorted data).
- The Local Bus (Level 0): This bus stops at every single block. If you want to get to block 90, you have to sit through 89 stops. This is $O(n)$.
- The Express Train (Level 1): This train only stops at every 10th block (e.g., 10, 20, 30...).
- The Super-Express (Level 2): This one only stops at every 50th block (e.g., 50, 100...).

How you travel: To get to block 92, you take the Super-Express to block 50. Then, you "drop down" to the Express Train floor and ride from 50 to 90. Finally, you "drop down" to the Local Bus and go from 90 to 91 to 92.

By using the higher levels to "skip" large chunks of data, you find your target much faster than walking node-by-node.

**Approach**

Unlike a Red-Black Tree that uses complex "rotations" to stay balanced, the Skip List uses Randomness.

Search
1. Start at the head of the highest level.
2. Move right if the next node's value is less than the target.
3. If the next node is larger or null, move down to the next floor.
4. If you find the target, return true. If you drop below the bottom floor, it's not there.

Add (The Coin Flip)
1. Search for the position in the bottom level.
2. Keep a Stack of all the "drop-down" points you used during the search
3. Insert the node at the bottom level.
4. Flip a coin (random.nextBoolean()).
    - Heads: Use the Stack to find the node on the level above and insert a copy there. Link it to the node below using the down pointer. Repeat the flip.
    - Tails: Stop.

Erase
1. Search for the node.
2. Every time you find it on a level, remove it by bypassing it (prev.next = prev.next.next).
3. Continue dropping down until you've cleared it from all levels.

**Complexity**

- Time complexity:

- Space complexity:
$O(n)$

_Explanation source: [original post](https://leetcode.com/problems/design-skiplist/solutions/8049991/)_

```java
import java.util.*;

public class Solution1206_DesignSkiplist_Approach2 {
    class Skiplist {
        class Node {
            int val;
            Node next, down;
            public Node(int val, Node next, Node down) {
                this.val = val;
                this.next = next;
                this.down = down;
            }
        }
    
        private Node head = new Node(-1, null, null);
        private Random rand = new Random();
    
        public Skiplist() {}
    
        public boolean search(int target) {
            Node curr = head;
            while (curr != null) {
                // Move right as long as the next value is smaller than target
                while (curr.next != null && curr.next.val < target) {
                    curr = curr.next;
                }
                if (curr.next != null && curr.next.val == target) return true;
                // Move down to the next level
                curr = curr.down;
            }
            return false;
        }
    
        public void add(int num) {
            Deque<Node> stack = new ArrayDeque<>();
            Node curr = head;
            
            // 1. Find the insertion points at every level
            while (curr != null) {
                while (curr.next != null && curr.next.val < num) {
                    curr = curr.next;
                }
                stack.push(curr);
                curr = curr.down;
            }
    
            // 2. Insert at the bottom level and potentially promote upwards
            boolean insertUp = true;
            Node downNode = null;
            while (insertUp && !stack.isEmpty()) {
                Node prev = stack.pop();
                prev.next = new Node(num, prev.next, downNode);
                downNode = prev.next;
                // 50% chance to go up one level
                insertUp = rand.nextBoolean();
            }
    
            // 3. If we promoted all the way up, create a new top level
            if (insertUp) {
                head = new Node(-1, null, head);
            }
        }
    
        public boolean erase(int num) {
            Node curr = head;
            boolean found = false;
            while (curr != null) {
                while (curr.next != null && curr.next.val < num) {
                    curr = curr.next;
                }
                if (curr.next != null && curr.next.val == num) {
                    found = true;
                    curr.next = curr.next.next; // Delete the node at this level
                }
                curr = curr.down; // Move down to delete from lower levels
            }
            return found;
        }
    }
}
```

### 💡 Approach 3:  Design Skiplist Easy Solution || Easy Approach — [`Solution1206_DesignSkiplist_Approach3.java`](./Solution1206_DesignSkiplist_Approach3.java)

#### 📝 Explanation

**Intuition**

The problem asks us to design a data structure that supports efficient search, insertion, and deletion operations — similar to a Skiplist.
Instead of building a multi-level linked list (which is complex and involves randomization), we can leverage Java’s TreeMap, which internally maintains elements in a balanced binary search tree structure.

This ensures:

Automatic sorting of keys

O(log n) time complexity for all main operations (add, search, and erase)

Thus, TreeMap acts as a simpler but efficient alternative representation of a skiplist.

**Approach**

Data Structure:
Use a TreeMap<Integer, Integer> to store elements and their frequencies.

The key is the number (num)

The value is the frequency (how many times it was added)

Operations:

search(target) → Check if target exists using map.containsKey(target)

add(num) → Increment the count of num using map.put(num, count + 1)

erase(num) →If num doesn’t exist → return false

If frequency > 1 → decrement count

Else → remove key entirely

Return Values:

search() → returns true/false

add() → no return (void)

erase() → returns true if deletion succeeds, otherwise false
Complexity

**Time complexity**

search() → O(log n)

add() → O(log n)

erase() → O(log n)

Space complexity:

𝑂(𝑛)
O(n) — to store up to n elements in the TreeMap.

_Explanation source: [original post](https://leetcode.com/problems/design-skiplist/solutions/7338322/)_

```java
import java.util.*;

public class Solution1206_DesignSkiplist_Approach3 {
    class Skiplist {
        TreeMap<Integer,Integer> map;
        public Skiplist() {
            map=new TreeMap<>();
        }
        
        public boolean search(int target) {
            return map.containsKey(target);
        }
        
        public void add(int num) {
            map.put(num,map.getOrDefault(num,0)+1);
        }
        
        public boolean erase(int num) {
            if(!map.containsKey(num)) return false;
            if(map.get(num)==1){
                map.remove(num);
            }
            else{
                map.put(num,map.get(num)-1);
            }
            return true;
            
        }
    }
    
    /**
     * Your Skiplist object will be instantiated and called as such:
     * Skiplist obj = new Skiplist();
     * boolean param_1 = obj.search(target);
     * obj.add(num);
     * boolean param_3 = obj.erase(num);
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1206_DesignSkiplist_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_1206_design_skiplist/java/Solution1206_DesignSkiplist_Approach1Test.java)
- [`Solution1206_DesignSkiplist_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_1206_design_skiplist/java/Solution1206_DesignSkiplist_Approach2Test.java)
- [`Solution1206_DesignSkiplist_Approach3Test.java`](../../../../../../test/java/leetcode/linked_list/lc_1206_design_skiplist/java/Solution1206_DesignSkiplist_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
