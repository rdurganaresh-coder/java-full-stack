[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1298 — Maximum Candies You Can Get from Boxes (Python)

## 📖 Problem Statement

You have `n` boxes labeled from `0` to `n - 1`. You are given four arrays: `status`, `candies`, `keys`, and `containedBoxes` where:

  * `status[i]` is `1` if the `i^th` box is open and `0` if the `i^th` box is closed,
  * `candies[i]` is the number of candies in the `i^th` box,
  * `keys[i]` is a list of the labels of the boxes you can open after opening the `i^th` box.
  * `containedBoxes[i]` is a list of the boxes you found inside the `i^th` box.



You are given an integer array `initialBoxes` that contains the labels of the boxes you initially have. You can take all the candies in **any open box** and you can use the keys in it to open new boxes and you also can use the boxes you find in it.

Return _the maximum number of candies you can get following the rules above_.

**Example 1:**
    
    
    **Input:** status = [1,0,1,0], candies = [7,5,4,100], keys = [[],[],[1],[]], containedBoxes = [[1,2],[3],[],[]], initialBoxes = [0]
    **Output:** 16
    **Explanation:** You will be initially given box 0. You will find 7 candies in it and boxes 1 and 2.
    Box 1 is closed and you do not have a key for it so you will open box 2. You will find 4 candies and a key to box 1 in box 2.
    In box 1, you will find 5 candies and box 3 but you will not find a key to box 3 so box 3 will remain closed.
    Total number of candies collected = 7 + 4 + 5 = 16 candy.
    

**Example 2:**
    
    
    **Input:** status = [1,0,0,0,0,0], candies = [1,1,1,1,1,1], keys = [[1,2,3,4,5],[],[],[],[],[]], containedBoxes = [[1,2,3,4,5],[],[],[],[],[]], initialBoxes = [0]
    **Output:** 6
    **Explanation:** You have initially box 0. Opening it you can find boxes 1,2,3,4 and 5 and their keys.
    The total number of candies will be 6.
    

**Constraints:**

  * `n == status.length == candies.length == keys.length == containedBoxes.length`
  * `1 <= n <= 1000`
  * `status[i]` is either `0` or `1`.
  * `1 <= candies[i] <= 1000`
  * `0 <= keys[i].length <= n`
  * `0 <= keys[i][j] < n`
  * All values of `keys[i]` are **unique**.
  * `0 <= containedBoxes[i].length <= n`
  * `0 <= containedBoxes[i][j] < n`
  * All values of `containedBoxes[i]` are unique.
  * Each box is contained in one box at most.
  * `0 <= initialBoxes.length <= n`
  * `0 <= initialBoxes[i] < n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach1_test.py`](../../../../../../test/python/arrays/lc_1298_maximum_candies_you_can_get_from_boxes/Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach1_test.py) · [`Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach2_test.py`](../../../../../../test/python/arrays/lc_1298_maximum_candies_you_can_get_from_boxes/Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach2_test.py) · [`Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach3_test.py`](../../../../../../test/python/arrays/lc_1298_maximum_candies_you_can_get_from_boxes/Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach1.py`](./Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach1.py)

```python
class Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach1:
    def maxCandies(
        self,
        status: List[int],
        candies: List[int],
        keys: List[List[int]],
        containedBoxes: List[List[int]],
        initialBoxes: List[int],
    ) -> int:
        n = len(status)
        can_open = [status[i] == 1 for i in range(n)]
        has_box, used = [False] * n, [False] * n

        q = collections.deque()
        ans = 0
        for box in initialBoxes:
            has_box[box] = True
            if can_open[box]:
                q.append(box)
                used[box] = True
                ans += candies[box]

        while len(q) > 0:
            big_box = q.popleft()
            for key in keys[big_box]:
                can_open[key] = True
                if not used[key] and has_box[key]:
                    q.append(key)
                    used[key] = True
                    ans += candies[key]
            for box in containedBoxes[big_box]:
                has_box[box] = True
                if not used[box] and can_open[box]:
                    q.append(box)
                    used[box] = True
                    ans += candies[box]

        return ans
```

### 🐍 Python 2: DFS/BFS for a Tree|beats 100% — [`Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach2.py`](./Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Look the constraints carefully
> All values of containedBoxes[i] are unique.
Each box is contained in one box at most.

It's a directed tree; `containedBoxes[i]` describes its child boxes with status; other locked children boxes should be open by keys.

Both DFS & BFS can solve this questions; Python code is made for DFS.
**Approach**

<!-- Describe your approach to solving the problem. -->
[Please turn on the english subtitles if necessary]
1. The method for DFS is proceeded as the following pseudo code

2. Since it's a tree & each box appears only once, no need for `visited` container
3. Use `bitset` to mark `canOpen` & `hasBox`
4. Initialize `hasBox=0` & set  `canOpen[i] = status[i]` for each i
5. the `ans` is given as follows

6. BFS is in fact a levelwise trasversal by using a queue `q`.
7. It  proceeds like the following pseudo code

8. Python code is made
9. Thanks to @Sergei for pointing out of reusing `status` which can simplify the code in much shorter form  & efficient.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(n)$
**Code DFS|C++ 0ms**

**BFS|0ms**

_Explanation source: [original post](https://leetcode.com/problems/maximum-candies-you-can-get-from-boxes/solutions/6805859/)_

```python
"""
 To simplify code, reuse status 0 for closed, 1 for open & 2 for having
 let 3 denote both open & having
"""
class Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach2:
    def maxCandies(self, status: List[int], candies: List[int], keys: List[List[int]], containedBoxes: List[List[int]], initialBoxes: List[int]) -> int:
        def dfs(i):
            ans=candies[i]
            status[i]=0
            for k in keys[i]:
                status[k]|=1
                if status[k]==3: ans+=dfs(k)
            for j in containedBoxes[i]:
                status[j]|=2
                if status[j]==3: ans+=dfs(j)
            return ans
        cnt=0
        for i in initialBoxes:
            status[i]|=2
            if status[i]==3:
                cnt+=dfs(i)
        return cnt
```

### 🐍 Python 3: 🔙Using Deque lets solve this One || Easy Beginner Explanation || Beats100% — [`Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach3.py`](./Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach3.py)

#### 📝 Explanation

**Video Explanation**

**Image Notes**

**Intuition & Approach**

**🚩 Step 1: Add Initial Boxes to Deque**

1. Loops through the initial boxes.
2. If the box is locked, put it at the back of the deque.
3. If it’s unlocked, put it at the front so it gets processed earlier.

**🎯 Step 2: Initialize Candy Counter**

- ans stores the total candies collected.

**🔁 Step 3: Process All Boxes in Deque**

As long as the deque isn’t empty:
Get the front box (ind).
If it’s locked, stop

**🍬 Step 4: If the Box is Unlocked, Collect Candies**

- Add the candies inside the box.
- Collect new keys and mark the boxes they unlock as stat[x] = 1.

**📦 Step 5: Add Contained Boxes to the Deque**

- Add all boxes found inside the current box to the deque
- Process unlocked boxes first (front)
- Process locked boxes later (back)

**✅ Step 6: Return Total Candies**

**Complexity**

- Time complexity: O(n)
- Space complexity: O(n)

_Explanation source: [original post](https://leetcode.com/problems/maximum-candies-you-can-get-from-boxes/solutions/6805872/)_

```python
from collections import deque
class Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach3:
    def maxCandies(self, stat, choco, keys, containedBoxes, curBoxes):
        dq = deque()

        for box_ind in curBoxes:
            for key in keys[box_ind]:
                stat[key] = 1

            if stat[box_ind] == 0:
                dq.append(box_ind)
            else:
                dq.appendleft(box_ind)

        ans = 0

        while dq:
            ind = dq.popleft()

            if stat[ind] == 0:
                break
            elif stat[ind] == 1:
                ans += choco[ind]
                for key in keys[ind]:
                    stat[key] = 1

            for new_box_ind in containedBoxes[ind]:
                if stat[new_box_ind] == 0:
                    dq.append(new_box_ind)
                else:
                    dq.appendleft(new_box_ind)

        return ans
```
