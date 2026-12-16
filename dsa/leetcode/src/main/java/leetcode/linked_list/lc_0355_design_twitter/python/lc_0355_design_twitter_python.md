[← Back to Linked Lists](../../README.md)

# 🧩 #355 — Design Twitter (Python)

## 📖 Problem Statement

Design a simplified version of Twitter where users can post tweets, follow/unfollow another user, and is able to see the `10` most recent tweets in the user's news feed.

Implement the `Twitter` class:

  * `Twitter()` Initializes your twitter object.
  * `void postTweet(int userId, int tweetId)` Composes a new tweet with ID `tweetId` by the user `userId`. Each call to this function will be made with a unique `tweetId`.
  * `List<Integer> getNewsFeed(int userId)` Retrieves the `10` most recent tweet IDs in the user's news feed. Each item in the news feed must be posted by users who the user followed or by the user themself. Tweets must be **ordered from most recent to least recent**.
  * `void follow(int followerId, int followeeId)` The user with ID `followerId` started following the user with ID `followeeId`.
  * `void unfollow(int followerId, int followeeId)` The user with ID `followerId` started unfollowing the user with ID `followeeId`.



**Example 1:**
    
    
    **Input**
    ["Twitter", "postTweet", "getNewsFeed", "follow", "postTweet", "getNewsFeed", "unfollow", "getNewsFeed"]
    [[], [1, 5], [1], [1, 2], [2, 6], [1], [1, 2], [1]]
    **Output**
    [null, null, [5], null, null, [6, 5], null, [5]]
    
    **Explanation**
    Twitter twitter = new Twitter();
    twitter.postTweet(1, 5); // User 1 posts a new tweet (id = 5).
    twitter.getNewsFeed(1);  // User 1's news feed should return a list with 1 tweet id -> [5]. return [5]
    twitter.follow(1, 2);    // User 1 follows user 2.
    twitter.postTweet(2, 6); // User 2 posts a new tweet (id = 6).
    twitter.getNewsFeed(1);  // User 1's news feed should return a list with 2 tweet ids -> [6, 5]. Tweet id 6 should precede tweet id 5 because it is posted after tweet id 5.
    twitter.unfollow(1, 2);  // User 1 unfollows user 2.
    twitter.getNewsFeed(1);  // User 1's news feed should return a list with 1 tweet id -> [5], since user 1 is no longer following user 2.
    

**Constraints:**

  * `1 <= userId, followerId, followeeId <= 500`
  * `0 <= tweetId <= 10^4`
  * All the tweets have **unique** IDs.
  * At most `3 * 10^4` calls will be made to `postTweet`, `getNewsFeed`, `follow`, and `unfollow`.
  * A user cannot follow himself.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0355_DesignTwitter_Approach1_test.py`](../../../../../../test/python/linked_list/lc_0355_design_twitter/Solution0355_DesignTwitter_Approach1_test.py) · [`Solution0355_DesignTwitter_Approach2_test.py`](../../../../../../test/python/linked_list/lc_0355_design_twitter/Solution0355_DesignTwitter_Approach2_test.py)

### 🐍 Python 1: Designing Twitter: Efficient Tweet Retrieval Using Heaps and HashMaps 🚀 — [`Solution0355_DesignTwitter_Approach1.py`](./Solution0355_DesignTwitter_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem requires designing a simplified version of Twitter that allows users to:
1. **Post tweets**, which are stored in chronological order.
2. **Follow and unfollow other users**, affecting whose tweets appear in their news feed.
3. **Retrieve the 10 most recent tweets**, including both the user’s own tweets and those from followed users.

An efficient approach is required for retrieving the latest tweets while maintaining their chronological order. A **min-heap (priority queue)** is an optimal choice for merging multiple tweet streams efficiently, ensuring that the 10 most recent tweets can be retrieved in O(F log F) time, where F represents the number of followed users.

---

**Approach**

<!-- Describe your approach to solving the problem. -->
**Data Structures**

| **Structure** | **Purpose** |
|--------------|------------|
| `tweets` (Dictionary: `userId → List[(timestamp, tweetId)]`) | Stores tweets for each user in chronological order. |
| `following` (Dictionary: `userId → Set[userId]`) | Maintains follow relationships between users. |
| `count` (Integer) | Acts as a timestamp to track the global tweet order. |
| **Min-Heap (Priority Queue)** | Efficiently retrieves the 10 most recent tweets. |

**Posting a Tweet (`postTweet`)**

- The tweet is appended to `tweets[userId]` as `(count, tweetId)`, where `count` ensures the correct chronological order.
- The `count` value is decremented to maintain a globally decreasing order, ensuring newer tweets always have a lower value (higher priority in the heap).

**Fetching the News Feed (`getNewsFeed`)**

- The user automatically follows themselves.
- A min-heap is used to extract the most recent tweets from followed users.
- The heap is initialized with the latest tweet from each followed user.
- The tweet with the lowest timestamp is extracted, and if the user has older tweets, the next recent tweet is pushed onto the heap.
- This process continues until 10 tweets have been retrieved or the heap is exhausted.

**Min-Heap Operation Example**

Consider the following tweet history:

| **User** | **Tweets (Latest First)** |
|---------|----------------|
| **User 1** | (0, Tweet A), (-2, Tweet C) |
| **User 2** | (-1, Tweet B), (-3, Tweet D) |
| **User 3** | (-4, Tweet E), (-5, Tweet F) |

If User 1 follows User 2 and User 3, the initial heap state is:

| **Min-Heap (Timestamp, Tweet ID, User, Index in List)** |
|----------------------------------|
| (-5, Tweet F, User 3, 1) |
| (-3, Tweet D, User 2, 1) |
| (-2, Tweet C, User 1, 1) |

**Step-by-Step Heap Extraction**

| **Operation** | **Heap State** | **Result List** |
|--------------|--------------|--------------|
| Pop Tweet F (-5) | (-3, Tweet D, User 2, 1), (-2, Tweet C, User 1, 1) | [Tweet F] |
| Push Tweet E (-4) from User 3 | (-4, Tweet E, User 3, 0), (-3, Tweet D, User 2, 1), (-2, Tweet C, User 1, 1) | [Tweet F] |
| Pop Tweet E (-4) | (-3, Tweet D, User 2, 1), (-2, Tweet C, User 1, 1) | [Tweet F, Tweet E] |
| Pop Tweet D (-3) | (-2, Tweet C, User 1, 1) | [Tweet F, Tweet E, Tweet D] |
| Push Tweet B (-1) from User 2 | (-2, Tweet C, User 1, 1), (-1, Tweet B, User 2, 0) | [Tweet F, Tweet E, Tweet D] |
| Pop Tweet C (-2) | (-1, Tweet B, User 2, 0) | [Tweet F, Tweet E, Tweet D, Tweet C] |
| Push Tweet A (0) from User 1 | (-1, Tweet B, User 2, 0), (0, Tweet A, User 1, 0) | [Tweet F, Tweet E, Tweet D, Tweet C] |
| Pop Tweet B (-1) | (0, Tweet A, User 1, 0) | [Tweet F, Tweet E, Tweet D, Tweet C Tweet B] |
| Pop Tweet A (0) |  | [Tweet F, Tweet E, Tweet D, Tweet C, Tweet B, Tweet A] |

This process continues until either 10 tweets are retrieved or the heap is empty.

---

**Follow and Unfollow Operations**

- **Follow:** Adds `followeeId` to `followerId`'s follow set.
- **Unfollow:** Removes `followeeId` from `followerId`'s follow set, ensuring that users cannot unfollow themselves.

**Follow System Representation**

| **Follower ID** | **Set of Followees** |
|---------------|-----------------|
| **1** | {2, 3} |
| **2** | {3} |
| **3** | {1, 2} |

**Example Follow/Unfollow Actions**

| **Action** | **Updated `following` Dictionary** |
|-------------|--------------------------------|
| `follow(1, 2)` | {1 → {2}, 2 → {}, 3 → {}} |
| `follow(1, 3)` | {1 → {2,3}, 2 → {}, 3 → {}} |
| `unfollow(1, 2)` | {1 → {3}, 2 → {}, 3 → {}} |

---

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
| **Operation** | **Time Complexity** | **Reason** |
|--------------|------------------|----------------|
| `postTweet` |  O(1)  | Appending to a list is constant time. |
| `getNewsFeed` |  O(F log F)  | Merging tweets from `F` followed users using a heap. |
| `follow` |  O(1)  | Adding to a set is constant time. |
| `unfollow` | O(1)  | Removing from a set is constant time. |

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

| **Component** | **Space Complexity** | **Explanation** |
|--------------|------------------|----------------|
| `tweets` dictionary |  O(N)  | Stores tweets for each user, where  N  is the total number of tweets posted. |
| `following` dictionary |  $$O(U^2)$$  | In the worst case, every user follows every other user, leading to $$O(U^2)$$  space. However, on average, it is much lower. |
| **Min-Heap (`getNewsFeed`)** | O(F)  | Stores the latest tweet from each followed user, where  F  is the number of followed users. |

**Overall Space Complexity**

- **Worst case:** $$O(N + U^2)$$ , where:
  -  N is the number of tweets stored.
  -  U is the number of users, and in extreme cases, every user follows every other user.
- **Average case:** Typically, the number of followees per user is much smaller, making it closer to  O(N + U).

_Explanation source: [original post](https://leetcode.com/problems/design-twitter/solutions/6450077/)_

```python
class Twitter:

    def __init__(self):
        self.count=0
        self.following=defaultdict(set)
        self.post=defaultdict(list)

    def postTweet(self, userId: int, tweetId: int) -> None:
        self.post[userId].append([self.count,tweetId])
        self.count-=1

    def getNewsFeed(self, userId: int) -> List[int]:
        self.following[userId].add(userId)
        minHeap=[]
        for followee in self.following[userId]:
            i=len(self.post[followee])-1
            if i>=0:
                count,tweetId=self.post[followee][i]
                minHeap.append([count,tweetId,followee,i])
        heapq.heapify(minHeap)
        res=[]

        while minHeap and len(res)<10:
            count,tweetId,followee,index=heapq.heappop(minHeap)
            res.append(tweetId)
            if index>0:
                count,tweetId=self.post[followee][index-1]
                heapq.heappush(minHeap, [count,tweetId,followee,index-1])
        return res

    def follow(self, followerId: int, followeeId: int) -> None:
        self.following[followerId].add(followeeId)

    def unfollow(self, followerId: int, followeeId: int) -> None:
        if followeeId in self.following[followerId]:
            self.following[followerId].remove(followeeId)


# Your Twitter object will be instantiated and called as such:
# obj = Twitter()
# obj.postTweet(userId,tweetId)
# param_2 = obj.getNewsFeed(userId)
# obj.follow(followerId,followeeId)
# obj.unfollow(followerId,followeeId)
```

### 🐍 Python 2: NeetCode Python — [`Solution0355_DesignTwitter_Approach2.py`](./Solution0355_DesignTwitter_Approach2.py)

```python
class Twitter:
    def __init__(self):
        self.count = 0
        self.tweetMap = defaultdict(list)  # userId -> list of [count, tweetIds]
        self.followMap = defaultdict(set)  # userId -> set of followeeId

    def postTweet(self, userId: int, tweetId: int) -> None:
        self.tweetMap[userId].append([self.count, tweetId])
        self.count -= 1

    def getNewsFeed(self, userId: int) -> List[int]:
        res = []
        minHeap = []

        self.followMap[userId].add(userId)
        for followeeId in self.followMap[userId]:
            if followeeId in self.tweetMap:
                index = len(self.tweetMap[followeeId]) - 1
                count, tweetId = self.tweetMap[followeeId][index]
                heapq.heappush(minHeap, [count, tweetId, followeeId, index - 1])

        while minHeap and len(res) < 10:
            count, tweetId, followeeId, index = heapq.heappop(minHeap)
            res.append(tweetId)
            if index >= 0:
                count, tweetId = self.tweetMap[followeeId][index]
                heapq.heappush(minHeap, [count, tweetId, followeeId, index - 1])
        return res

    def follow(self, followerId: int, followeeId: int) -> None:
        self.followMap[followerId].add(followeeId)

    def unfollow(self, followerId: int, followeeId: int) -> None:
        if followeeId in self.followMap[followerId]:
            self.followMap[followerId].remove(followeeId)
```
