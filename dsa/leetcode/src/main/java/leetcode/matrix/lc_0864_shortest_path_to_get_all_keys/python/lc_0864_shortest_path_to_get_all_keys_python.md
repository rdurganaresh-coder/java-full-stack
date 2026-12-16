[← Back to Matrices & Grids](../../README.md)

# 🧩 #864 — Shortest Path to Get All Keys (Python)

## 📖 Problem Statement

You are given an `m x n` grid `grid` where:

  * `'.'` is an empty cell.
  * `'#'` is a wall.
  * `'@'` is the starting point.
  * Lowercase letters represent keys.
  * Uppercase letters represent locks.



You start at the starting point and one move consists of walking one space in one of the four cardinal directions. You cannot walk outside the grid, or walk into a wall.

If you walk over a key, you can pick it up and you cannot walk over a lock unless you have its corresponding key.

For some `1 <= k <= 6`, there is exactly one lowercase and one uppercase letter of the first `k` letters of the English alphabet in the grid. This means that there is exactly one key for each lock, and one lock for each key; and also that the letters used to represent the keys and locks were chosen in the same order as the English alphabet.

Return _the lowest number of moves to acquire all keys_. If it is impossible, return `-1`.

**Example 1:**

![](../java/images/lc_0864_shortest_path_to_get_all_keys_img1.jpg)
    
    
    **Input:** grid = ["@.a..","###.#","b.A.B"]
    **Output:** 8
    **Explanation:** Note that the goal is to obtain all the keys not to open all the locks.
    

**Example 2:**

![](../java/images/lc_0864_shortest_path_to_get_all_keys_img2.jpg)
    
    
    **Input:** grid = ["@..aA","..B#.","....b"]
    **Output:** 6
    

**Example 3:**

![](../java/images/lc_0864_shortest_path_to_get_all_keys_img3.jpg)
    
    
    **Input:** grid = ["@Aa"]
    **Output:** -1
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 30`
  * `grid[i][j]` is either an English letter, `'.'`, `'#'`, or `'@'`. 
  * There is exactly one `'@'` in the grid.
  * The number of keys in the grid is in the range `[1, 6]`.
  * Each key in the grid is **unique**.
  * Each key in the grid has a matching lock.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0864_ShortestPathToGetAllKeys_Approach1_test.py`](../../../../../../test/python/matrix/lc_0864_shortest_path_to_get_all_keys/Solution0864_ShortestPathToGetAllKeys_Approach1_test.py) · [`Solution0864_ShortestPathToGetAllKeys_Approach2_test.py`](../../../../../../test/python/matrix/lc_0864_shortest_path_to_get_all_keys/Solution0864_ShortestPathToGetAllKeys_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0864_ShortestPathToGetAllKeys_Approach1.py`](./Solution0864_ShortestPathToGetAllKeys_Approach1.py)

```python
class Solution0864_ShortestPathToGetAllKeys_Approach1(object):
    def shortestPathAllKeys(self, grid):
        R, C = len(grid), len(grid[0])
        # location['a'] = the coordinates of 'a' on the grid, etc.
        location = {v: (r, c)
                    for r, row in enumerate(grid)
                    for c, v in enumerate(row)
                    if v not in '.#'}

        def neighbors(r, c):
            for cr, cc in ((r-1, c), (r, c-1), (r+1, c), (r, c+1)):
                if 0 <= cr < R and 0 <= cc < C:
                    yield cr, cc

        def bfs(source, target, keys = ()):
            sr, sc = location[source]
            tr, tc = location[target]
            seen = [[False] * C for _ in xrange(R)]
            seen[sr][sc] = True
            queue = collections.deque([(sr, sc, 0)])
            while queue:
                r, c, d = queue.popleft()
                if r == tr and c == tc: return d
                for cr, cc in neighbors(r, c):
                    if not seen[cr][cc] and grid[cr][cc] != '#':
                        if grid[cr][cc].isupper() and grid[cr][cc].lower() not in keys:
                            continue
                        queue.append((cr,cc,d+1))
                        seen[cr][cc] = True
            return float('inf')

        ans = float('inf')
        keys = "".join(chr(ord('a') + i) for i in xrange(len(location) / 2))
        for cand in itertools.permutations(keys):
            # bns : the built candidate answer, consisting of the sum
            # of distances of the segments from '@' to cand[0] to cand[1] etc.
            bns = 0
            for i, target in enumerate(cand):
                source = cand[i-1] if i > 0 else '@'
                d = bfs(source, target, cand[:i])
                bns += d
                if bns >= ans: break
            else:
                ans = bns

        return ans if ans < float('inf') else -1
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0864_ShortestPathToGetAllKeys_Approach2.py`](./Solution0864_ShortestPathToGetAllKeys_Approach2.py)

```python
class Solution0864_ShortestPathToGetAllKeys_Approach2(object):
    def shortestPathAllKeys(self, grid):
        R, C = len(grid), len(grid[0])

        # The points of interest
        location = {v: (r, c)
                    for r, row in enumerate(grid)
                    for c, v in enumerate(row)
                    if v not in '.#'}

        def neighbors(r, c):
            for cr, cc in ((r-1, c), (r, c-1), (r+1, c), (r, c+1)):
                if 0 <= cr < R and 0 <= cc < C:
                    yield cr, cc

        # The distance from source to each point of interest
        def bfs_from(source):
            r, c = location[source]
            seen = [[False] * C for _ in xrange(R)]
            seen[r][c] = True
            queue = collections.deque([(r, c, 0)])
            dist = {}
            while queue:
                r, c, d = queue.popleft()
                if source != grid[r][c] != '.':
                    dist[grid[r][c]] = d
                    continue # Stop walking from here if we reach a point of interest
                for cr, cc in neighbors(r, c):
                    if grid[cr][cc] != '#' and not seen[cr][cc]:
                        seen[cr][cc] = True
                        queue.append((cr, cc, d+1))
            return dist        

        dists = {place: bfs_from(place) for place in location}
        target_state = 2 ** sum(p.islower() for p in location) - 1

        #Dijkstra
        pq = [(0, '@', 0)]
        final_dist = collections.defaultdict(lambda: float('inf'))
        final_dist['@', 0] = 0
        while pq:
            d, place, state = heapq.heappop(pq)
            if final_dist[place, state] < d: continue
            if state == target_state: return d
            for destination, d2 in dists[place].iteritems():
                state2 = state
                if destination.islower(): #key
                    state2 |= (1 << (ord(destination) - ord('a')))
                elif destination.isupper(): #lock
                    if not(state & (1 << (ord(destination) - ord('A')))): #no key
                        continue

                if d + d2 < final_dist[destination, state2]:
                    final_dist[destination, state2] = d + d2
                    heapq.heappush(pq, (d+d2, destination, state2))

        return -1
```
