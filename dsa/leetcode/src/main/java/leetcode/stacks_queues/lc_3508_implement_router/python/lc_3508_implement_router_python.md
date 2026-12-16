[← Back to Stacks & Queues](../../README.md)

# 🧩 #3508 — Implement Router (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution3508_ImplementRouter_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_3508_implement_router/Solution3508_ImplementRouter_Approach1_test.py) · [`Solution3508_ImplementRouter_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_3508_implement_router/Solution3508_ImplementRouter_Approach2_test.py) · [`Solution3508_ImplementRouter_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_3508_implement_router/Solution3508_ImplementRouter_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3508_ImplementRouter_Approach1.py`](./Solution3508_ImplementRouter_Approach1.py)

```python
class Router:
    def __init__(self, memoryLimit):
        self.memLimit = memoryLimit
        self.length = 0
        self.isExist = set()
        self.sameDestQue = {}
        self.que = []

    def addPacket(self, source, destination, timestamp):
        packet = (source, destination, timestamp)
        if packet in self.isExist:
            return False
        if self.length == self.memLimit:
            self.forwardPacket()
        self.length += 1
        self.que.append(packet)
        if destination not in self.sameDestQue:
            self.sameDestQue[destination] = SortedList()
        self.sameDestQue[destination].add(timestamp)
        self.isExist.add(packet)
        return True

    def forwardPacket(self):
        data = []
        if self.que:
            packet = self.que.pop(0)
            data = list(packet)
            self.isExist.remove(packet)
            self.sameDestQue[data[1]].remove(data[2])
            self.length -= 1
        return data

    def getCount(self, destination, startTime, endTime):
        if destination not in self.sameDestQue:
            return 0
        sl = self.sameDestQue[destination]
        l = sl.bisect_left(startTime)
        r = sl.bisect_right(endTime)
        return r - l
```

### 🐍 Python 2: Most Simple approach | Queue | Java | Python3 | C++ | JS | Ruby | Beat 100 — [`Solution3508_ImplementRouter_Approach2.py`](./Solution3508_ImplementRouter_Approach2.py)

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

```python
class Router:
    def __init__(self, memoryLimit: int):
        self.size = memoryLimit
        self.packets = {}  # key -> [source, destination, timestamp]
        self.counts = defaultdict(list)  # destination -> sorted list of timestamps
        self.queue = deque()  # FIFO order of packets

    def addPacket(self, source: int, destination: int, timestamp: int) -> bool:
        key = self._encode(source, destination, timestamp)

        # Duplicate check
        if key in self.packets:
            return False

        # If memory full, forward oldest packet
        if len(self.packets) >= self.size:
            self.forwardPacket()

        # Add packet
        self.packets[key] = [source, destination, timestamp]
        self.queue.append(key)
        self.counts[destination].append(timestamp)

        return True

    def forwardPacket(self):
        if not self.packets:
            return []

        key = self.queue.popleft()
        packet = self.packets.pop(key)

        dest = packet[1]
        self.counts[dest].pop(0)  # remove the earliest timestamp

        return packet

    def getCount(self, destination: int, startTime: int, endTime: int) -> int:
        timestamps = self.counts.get(destination, [])
        if not timestamps:
            return 0

        # Binary search for range
        left = bisect.bisect_left(timestamps, startTime)
        right = bisect.bisect_right(timestamps, endTime)

        return right - left

    def _encode(self, source: int, destination: int, timestamp: int) -> int:
        # Encode uniquely into 1 number
        return (source << 40) | (destination << 20) | timestamp
```

### 🐍 Python 3: Solution Of the Day — [`Solution3508_ImplementRouter_Approach3.py`](./Solution3508_ImplementRouter_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/implement-router/solutions/7206982/)_

```python
class Router:
    def __init__(self, memoryLimit: int):
        self.maxL = memoryLimit
        self.size = 0
        self.q = deque()
        #for keeping the track of packets to identify the duplicates
        self.packetCache = defaultdict(int)
        #for keeping the track of timestamps of destinations for using in the getCount method
        self.entries = defaultdict(deque)

    def addPacket(self, source: int, destination: int, timestamp: int) -> bool:
        if (source,destination,timestamp) not in self.packetCache:
            self.q.append((source,destination,timestamp))
            self.packetCache[(source,destination,timestamp)]+=1
            self.entries[destination].append(timestamp)
            self.size+=1
            #if size exceeds the limit, after adding the new entry remove the packet from the start
            if self.size>self.maxL:
                firstPacket = self.q.popleft()
                self.packetCache[firstPacket]-=1
                if self.packetCache[firstPacket]==0:
                    del self.packetCache[firstPacket]
                    self.entries[firstPacket[1]].popleft()
                self.size-=1
            return True
        return False


    def forwardPacket(self) -> List[int]:
        if self.size>0:
            self.size-=1
            firstPacket= self.q.popleft()
            self.packetCache[firstPacket]-=1
            if self.packetCache[firstPacket]==0:
                del self.packetCache[firstPacket]
                self.entries[firstPacket[1]].popleft()
            return firstPacket
        return []


    def getCount(self, destination: int, startTime: int, endTime: int) -> int:
        left = bisect_left(self.entries[destination],startTime)
        right = bisect_right(self.entries[destination],endTime)
        # print(self.entries,left,right)
        #right-left gives the count of destinations within range of startTime and endtime
        return right-left
```
