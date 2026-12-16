<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #3508 — Implement Router

### *Stacks & Queues · Array, Hash Table, Binary Search, Design, Queue, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3508** | 🟡 Medium | Array, Hash Table, Binary Search, Design, Queue, Ordered Set | [`Solution3508_ImplementRouter_Approach1.java`](./Solution3508_ImplementRouter_Approach1.java) · [`Solution3508_ImplementRouter_Approach2.java`](./Solution3508_ImplementRouter_Approach2.java) · [`Solution3508_ImplementRouter_Approach3.java`](./Solution3508_ImplementRouter_Approach3.java) | [Open Problem](https://leetcode.com/problems/implement-router/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Design a data structure that can efficiently manage data packets in a network router. Each data packet consists of the following attributes:

  * `source`: A unique identifier for the machine that generated the packet.
  * `destination`: A unique identifier for the target machine.
  * `timestamp`: The time at which the packet arrived at the router.



Implement the `Router` class:

`Router(int memoryLimit)`: Initializes the Router object with a fixed memory limit.

  * `memoryLimit` is the **maximum** number of packets the router can store at any given time.
  * If adding a new packet would exceed this limit, the **oldest** packet must be removed to free up space.



`bool addPacket(int source, int destination, int timestamp)`: Adds a packet with the given attributes to the router.

  * A packet is considered a duplicate if another packet with the same `source`, `destination`, and `timestamp` already exists in the router.
  * Return `true` if the packet is successfully added (i.e., it is not a duplicate); otherwise return `false`.



`int[] forwardPacket()`: Forwards the next packet in FIFO (First In First Out) order.

  * Remove the packet from storage.
  * Return the packet as an array `[source, destination, timestamp]`.
  * If there are no packets to forward, return an empty array.



`int getCount(int destination, int startTime, int endTime)`:

  * Returns the number of packets currently stored in the router (i.e., not yet forwarded) that have the specified destination and have timestamps in the inclusive range `[startTime, endTime]`.



**Note** that queries for `addPacket` will be made in non-decreasing order of `timestamp`.

**Example 1:**

**Input:**  
["Router", "addPacket", "addPacket", "addPacket", "addPacket", "addPacket", "forwardPacket", "addPacket", "getCount"]  
[[3], [1, 4, 90], [2, 5, 90], [1, 4, 90], [3, 5, 95], [4, 5, 105], [], [5, 2, 110], [5, 100, 110]]

**Output:**  
[null, true, true, false, true, true, [2, 5, 90], true, 1] 

**Explanation**

Router router = new Router(3); // Initialize Router with memoryLimit of 3.  
router.addPacket(1, 4, 90); // Packet is added. Return True.  
router.addPacket(2, 5, 90); // Packet is added. Return True.  
router.addPacket(1, 4, 90); // This is a duplicate packet. Return False.  
router.addPacket(3, 5, 95); // Packet is added. Return True  
router.addPacket(4, 5, 105); // Packet is added, `[1, 4, 90]` is removed as number of packets exceeds memoryLimit. Return True.  
router.forwardPacket(); // Return `[2, 5, 90]` and remove it from router.  
router.addPacket(5, 2, 110); // Packet is added. Return True.  
router.getCount(5, 100, 110); // The only packet with destination 5 and timestamp in the inclusive range `[100, 110]` is `[4, 5, 105]`. Return 1.

**Example 2:**

**Input:**  
["Router", "addPacket", "forwardPacket", "forwardPacket"]  
[[2], [7, 4, 90], [], []]

**Output:**  
[null, true, [7, 4, 90], []] 

**Explanation**

Router router = new Router(2); // Initialize `Router` with `memoryLimit` of 2.  
router.addPacket(7, 4, 90); // Return True.  
router.forwardPacket(); // Return `[7, 4, 90]`.  
router.forwardPacket(); // There are no packets left, return `[]`.

**Constraints:**

  * `2 <= memoryLimit <= 10^5`
  * `1 <= source, destination <= 2 * 10^5`
  * `1 <= timestamp <= 10^9`
  * `1 <= startTime <= endTime <= 10^9`
  * At most `10^5` calls will be made to `addPacket`, `forwardPacket`, and `getCount` methods altogether.
  * queries for `addPacket` will be made in non-decreasing order of `timestamp`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3508_ImplementRouter_Approach1.java`](./Solution3508_ImplementRouter_Approach1.java)

```java
import java.util.*;

public class Solution3508_ImplementRouter_Approach1 {
    class Router {
    
        private record Packet(int source, int destination, int timestamp) {}
    
        private static class Pair {
    
            List<Integer> timestamps;
            int head;
    
            Pair() {
                this.timestamps = new ArrayList<>();
                this.head = 0;
            }
        }
    
        private final int memoryLimit;
        private final Queue<Packet> packetQ = new ArrayDeque<>();
        private final Set<Packet> packetSet = new HashSet<>();
        private final Map<Integer, Pair> destToTimestamps = new HashMap<>();
    
        public Router(int memoryLimit) {
            this.memoryLimit = memoryLimit;
        }
    
        public boolean addPacket(int source, int destination, int timestamp) {
            Packet packet = new Packet(source, destination, timestamp);
            if (!packetSet.add(packet)) return false;
            if (packetQ.size() == memoryLimit) forwardPacket();
            packetQ.add(packet);
            destToTimestamps
                .computeIfAbsent(destination, k -> new Pair())
                .timestamps.add(timestamp);
            return true;
        }
    
        public int[] forwardPacket() {
            if (packetQ.isEmpty()) return new int[] {};
            Packet packet = packetQ.poll();
            packetSet.remove(packet);
            Pair p = destToTimestamps.get(packet.destination);
            p.head++;
            return new int[] {
                packet.source,
                packet.destination,
                packet.timestamp,
            };
        }
    
        public int getCount(int destination, int startTime, int endTime) {
            Pair p = destToTimestamps.get(destination);
            if (p == null) return 0;
            int left = lowerBound(p.timestamps, startTime, p.head);
            int right = lowerBound(p.timestamps, endTime + 1, p.head);
            return right - left;
        }
    
        private int lowerBound(List<Integer> nums, int target, int left) {
            int right = nums.size();
            while (left < right) {
                int mid = (left + right) >>> 1;
                if (nums.get(mid) >= target) {
                    right = mid;
                } else {
                    left = mid + 1;
                }
            }
            return right;
        }
    }
}
```

### 💡 Approach 2: Most Simple approach | Queue | Java | Python3 | C++ | JS | Ruby | Beat 100 — [`Solution3508_ImplementRouter_Approach2.java`](./Solution3508_ImplementRouter_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- The router can only store a fixed number of packets (memoryLimit).

- New packets come in with source, destination, and timestamp.

- If memory is full, we must remove the oldest packet (like a queue → FIFO).

- Duplicate packets (same source, destination, timestamp) should be ignored.

- We also need to quickly answer queries about how many packets (not yet forwarded) match a destination and fall in a given timestamp range.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. addPacket(source, destination, timestamp):

- Encode (source, destination, timestamp) into a unique key.

- If the key already exists → return false (duplicate).

- If memory full → call forwardPacket() to remove the oldest.

- Add new packet into both packets map and queue.

- Store its timestamp in counts[destination].

- Return true.

2. forwardPacket():

- Remove the oldest packet from the queue.

- Delete it from the packets map.

- Also remove its timestamp from the list in counts.

- Return the removed packet.

3. getCount(destination, startTime, endTime):

- Look at the timestamps list for this destination.

- Use binary search (lowerBound and upperBound) to find how many timestamps fall within [startTime, endTime].

- Return that count.
**Complexity**

- Time complexity: O(log m)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(memoryLimit)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/implement-router/solutions/7206909/)_

```java
import java.util.*;

public class Solution3508_ImplementRouter_Approach2 {
    class Router {
        private final int size;
        private final Map<Integer, List<Integer>> counts;
        private final Map<Long, int[]> packets;
        private final Queue<Long> queue;
    
        public Router(final int memoryLimit) {
            this.size = memoryLimit;
            this.packets = new HashMap<>();
            this.counts = new HashMap<>();
            this.queue = new LinkedList<>();
        }
    
        public boolean addPacket(final int source, final int destination, final int timestamp) {
            final long key = encode(source, destination, timestamp);
    
            if(packets.containsKey(key))
                return false;
    
            if(packets.size() >= size)
                forwardPacket();
    
            packets.put(key, new int[] { source, destination, timestamp });
            queue.offer(key);
    
            counts.putIfAbsent(destination, new ArrayList<>());
            counts.get(destination).add(timestamp);
    
            return true;
        }
    
        public int[] forwardPacket() {
            if(packets.isEmpty())
                return new int[] {};
    
            final long key = queue.poll();
            final int[] packet = packets.remove(key);
    
            if(packet == null)
                return new int[]{};
    
            final int destination = packet[1];
            final List<Integer> list = counts.get(destination);
    
            list.remove(0);
    
            return packet;
        }
    
        public int getCount(final int destination, final int startTime, final int endTime) {
            final List<Integer> list = counts.get(destination);
            if(list == null || list.isEmpty())
                return 0;
    
            final int left = lowerBound(list, startTime);
            final int right = upperBound(list, endTime);
    
            return right - left;
        }
    
        private long encode(final int source, final int destination, final int timestamp) {
            return ((long)source << 40) | ((long)destination << 20) | timestamp;
        }
    
        private int lowerBound(final List<Integer> list, final int target) {
            int low = 0, high = list.size();
    
            while(low < high) {
                final int mid = (low + high) >>> 1;
                if(list.get(mid) < target) low = mid + 1;
                else high = mid;
            }
    
            return low;
        }
    
        private int upperBound(final List<Integer> list, final int target) {
            int low = 0, high = list.size();
    
            while(low < high) {
                final int mid = (low + high) >>> 1;
    
                if(list.get(mid) <= target)
                    low = mid + 1;
                else
                    high = mid;
            }
    
            return low;
        }
    }
}
```

### 💡 Approach 3: Hashmap + Queue |✅ Step by Step [C++/Python/Java] — [`Solution3508_ImplementRouter_Approach3.java`](./Solution3508_ImplementRouter_Approach3.java)

#### 📝 Explanation

**💡 Approach**

- Lets go over the data structures that we can use here to make our work simpler →
1. Use a `hashmap` to **track duplicates**.
2. Use a `queue` to **store packets in FIFO order** as mentioned in the question and pop when needed.
3. Use a `map of vector` to **track the timestamps and destinations**.
4. Use a `map` to track **how many packets we have removed** so far.
- Now lets go step by step through the functions,
1. **Router →** Here we only store the `maxSize` allowed nothing else.
2. **addPacket →** We firstly check if the packet has already been added, if yes then we simply return false. Else we add it in our ds's.
3. **forwardPacket →** Simply remove the packet from our map and update it in our ds's.
4. **getCount →** Use binary search functions **lower bound and upper bound** to return the range `[left,right]` which consists of elements in the range `startTime` and `endTime`.
---
**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/implement-router/solutions/6620477/)_

```java
import java.util.*;

public class Solution3508_ImplementRouter_Approach3 {
    class Router {
        Map<List<Integer>, Integer> mpp = new HashMap<>(); // to track duplicates
        Queue<List<Integer>> queue = new LinkedList<>(); // to store packets in FIFO order
        Map<Integer, List<Integer>> timestamps = new HashMap<>(); // for timestamps tracking
        Map<Integer, Integer> st = new HashMap<>();
        int maxSize = 0; // maxSize allowed
    
        public Router(int memoryLimit) { 
            maxSize = memoryLimit; 
        }
    
        public boolean addPacket(int source, int destination, int timestamp) {
            List<Integer> packet = Arrays.asList(source, destination, timestamp);
            // checking for duplicate
            if (mpp.containsKey(packet))
                return false;
            if (queue.size() == maxSize) { // remove the first element if queue is full
                List<Integer> res = queue.poll();
                mpp.remove(res);
                int temp = res.get(1);
                st.put(temp, st.getOrDefault(temp, 0) + 1);
            }
            queue.offer(packet);
            mpp.put(packet, 1);
            timestamps.computeIfAbsent(destination, k -> new ArrayList<>()).add(timestamp);
            return true;
        }
    
        public int[] forwardPacket() {
            if(queue.isEmpty()) return new int[0];
            List<Integer> res = queue.poll();
            mpp.remove(res);
            int temp = res.get(1);
            st.put(temp, st.getOrDefault(temp, 0) + 1);
            return new int[]{res.get(0), res.get(1), res.get(2)};
        }
    
        public int getCount(int destination, int startTime, int endTime) {
            if(!timestamps.containsKey(destination))
                return 0;
            List<Integer> p = timestamps.get(destination);
            int temp = st.getOrDefault(destination, 0);
            int right = lowerBound(p, startTime, temp);
            int left = upperBound(p, endTime, temp);
            return left - right;
        }
    
        private int lowerBound(List<Integer> p, int target, int start) {
            int l = start, r = p.size();
            while(l < r) {
                int mid = (l + r) / 2;
                if(p.get(mid) < target) l = mid + 1;
                else r = mid;
            }
            return l;
        }
    
        private int upperBound(List<Integer> p, int target, int start) {
            int l = start, r = p.size();
            while(l < r) {
                int mid = (l + r) / 2;
                if(p.get(mid) <= target) l = mid + 1;
                else r = mid;
            }
            return l;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3508_ImplementRouter_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_3508_implement_router/java/Solution3508_ImplementRouter_Approach1Test.java)
- [`Solution3508_ImplementRouter_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_3508_implement_router/java/Solution3508_ImplementRouter_Approach2Test.java)
- [`Solution3508_ImplementRouter_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_3508_implement_router/java/Solution3508_ImplementRouter_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
