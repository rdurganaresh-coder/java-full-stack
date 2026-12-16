[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1311 — Get Watched Videos by Your Friends (Python)

## 📖 Problem Statement

There are `n` people, each person has a unique _id_ between `0` and `n-1`. Given the arrays `watchedVideos` and `friends`, where `watchedVideos[i]` and `friends[i]` contain the list of watched videos and the list of friends respectively for the person with `id = i`.

Level **1** of videos are all watched videos by your friends, level **2** of videos are all watched videos by the friends of your friends and so on. In general, the level `k` of videos are all watched videos by people with the shortest path **exactly** equal to `k` with you. Given your `id` and the `level` of videos, return the list of videos ordered by their frequencies (increasing). For videos with the same frequency order them alphabetically from least to greatest. 

**Example 1:**

**![](../java/images/lc_1311_get_watched_videos_by_your_friends_img1.png)**
    
    
    **Input:** watchedVideos = [["A","B"],["C"],["B","C"],["D"]], friends = [[1,2],[0,3],[0,3],[1,2]], id = 0, level = 1
    **Output:** ["B","C"] 
    **Explanation:** 
    You have id = 0 (green color in the figure) and your friends are (yellow color in the figure):
    Person with id = 1 -> watchedVideos = ["C"] 
    Person with id = 2 -> watchedVideos = ["B","C"] 
    The frequencies of watchedVideos by your friends are: 
    B -> 1 
    C -> 2
    

**Example 2:**

**![](../java/images/lc_1311_get_watched_videos_by_your_friends_img2.png)**
    
    
    **Input:** watchedVideos = [["A","B"],["C"],["B","C"],["D"]], friends = [[1,2],[0,3],[0,3],[1,2]], id = 0, level = 2
    **Output:** ["D"]
    **Explanation:** 
    You have id = 0 (green color in the figure) and the only friend of your friends is the person with id = 3 (yellow color in the figure).
    

**Constraints:**

  * `n == watchedVideos.length == friends.length`
  * `2 <= n <= 100`
  * `1 <= watchedVideos[i].length <= 100`
  * `1 <= watchedVideos[i][j].length <= 8`
  * `0 <= friends[i].length < n`
  * `0 <= friends[i][j] < n`
  * `0 <= id < n`
  * `1 <= level < n`
  * if `friends[i]` contains `j`, then `friends[j]` contains `i`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1311_GetWatchedVideosByYourFriends_Approach1_test.py`](../../../../../../test/python/arrays/lc_1311_get_watched_videos_by_your_friends/Solution1311_GetWatchedVideosByYourFriends_Approach1_test.py) · [`Solution1311_GetWatchedVideosByYourFriends_Approach2_test.py`](../../../../../../test/python/arrays/lc_1311_get_watched_videos_by_your_friends/Solution1311_GetWatchedVideosByYourFriends_Approach2_test.py) · [`Solution1311_GetWatchedVideosByYourFriends_Approach3_test.py`](../../../../../../test/python/arrays/lc_1311_get_watched_videos_by_your_friends/Solution1311_GetWatchedVideosByYourFriends_Approach3_test.py)

### 🐍 Python 1: python3 — [`Solution1311_GetWatchedVideosByYourFriends_Approach1.py`](./Solution1311_GetWatchedVideosByYourFriends_Approach1.py)

```python
class Solution1311_GetWatchedVideosByYourFriends_Approach1:
    def watchedVideosByFriends(self, watchedVideos: List[List[str]],
                 friends: List[List[int]], id: int, level: int) -> List[str]:

        unseen = set(range(len(watchedVideos))) - (row:={id})

        for _ in range(level):
            unseen-= row
            row = set(chain(*[friends[r] for r in row])) & unseen

        ctr = Counter(chain(*[watchedVideos[r] for r in row]))
        return sorted(ctr.keys(), key = lambda x: (ctr[x],x))
```

### 🐍 Python 2: Simple Solution — [`Solution1311_GetWatchedVideosByYourFriends_Approach2.py`](./Solution1311_GetWatchedVideosByYourFriends_Approach2.py)

```python
from collections import deque, Counter
class Solution1311_GetWatchedVideosByYourFriends_Approach2:
    def watchedVideosByFriends(self, watchedVideos: List[List[str]], friends: List[List[int]], id: int, level: int) -> List[str]:
        n = len(friends)

        visited = [False] * n
        q = deque([(id, 0)])
        visited[id] = True

        target_people = []

        while q:
            person, dist = q.popleft()

            if dist == level:
                target_people.append(person)
                continue

            for f in friends[person]:
                if not visited[f]:
                    visited[f] = True
                    q.append((f, dist + 1))

        freq = Counter()
        for p in target_people:
            for vid in watchedVideos[p]:
                freq[vid] += 1

        return sorted(freq.keys(), key=lambda x: (freq[x], x))
```

### 🐍 Python 3: Clean Readable No Fancy Syntax BFS Python Solution  — [`Solution1311_GetWatchedVideosByYourFriends_Approach3.py`](./Solution1311_GetWatchedVideosByYourFriends_Approach3.py)

```python
class Solution1311_GetWatchedVideosByYourFriends_Approach3:
    def watchedVideosByFriends(self, watchedVideos: List[List[str]], friends: List[List[int]], _id: int, level: int) -> List[str]:
        res = defaultdict(int)

        q = deque([(_id, 0)])
        visited = set({_id})

        while q:
            curr_id, curr_level = q.popleft()
            if curr_level == level:
                for wv in watchedVideos[curr_id]:
                    res[wv] += 1
            elif curr_level < level:
                for friend in friends[curr_id]:
                    if friend not in visited:
                        visited.add(friend)
                        q.append((friend, curr_level + 1))



        return sorted(res.keys(), key=lambda x: (res[x], x))
```
