<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #355 — Design Twitter

### *Linked Lists · Hash Table, Linked List, Design, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#355** | 🟡 Medium | Hash Table, Linked List, Design, Heap (Priority Queue) | [`Solution0355_DesignTwitter_Approach1.java`](./Solution0355_DesignTwitter_Approach1.java) · [`Solution0355_DesignTwitter_Approach2.java`](./Solution0355_DesignTwitter_Approach2.java) · [`Solution0355_DesignTwitter_Approach3.java`](./Solution0355_DesignTwitter_Approach3.java) | [Open Problem](https://leetcode.com/problems/design-twitter/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: CPP / JAVA ||🫅Design ||👍100% beats ||😊Easy to understand — [`Solution0355_DesignTwitter_Approach1.java`](./Solution0355_DesignTwitter_Approach1.java)

#### 📝 Explanation

**💡 Intuition**

We need to design a simplified version of Twitter that supports basic features:
- Posting tweets
- Following/unfollowing users
- Retrieving the 10 most recent tweets from the user and their followees

The main idea is to use maps to track tweets and follower relationships efficiently.

---

**🛠️ Approach**

We use:
- A counter `count` to assign timestamps to each tweet for sorting.
- A map `m` to store tweets posted by each user in the format `(timestamp, tweetId)`.
- A map `m1` to manage follow relationships, mapping a `(follower, followee)` pair to a count.

For `getNewsFeed`, we:
- Collect all tweets of the user and their followees.
- Sort them by timestamp in descending order.
- Return the top 10 tweet IDs.

---

**📊 Complexity**

- **Time Complexity:**
  - `postTweet`: $$O(1)$$
  - `follow` / `unfollow`: $$O(1)$$
  - `getNewsFeed`: $$O(k \log k)$$ where `k` is the total tweets from user and followees

- **Space Complexity:** $$O(n)$$ where `n` is the number of tweets and follow relationships

---

---

_Explanation source: [original post](https://leetcode.com/problems/design-twitter/solutions/6750476/)_

```java
import java.util.*;

public class Solution0355_DesignTwitter_Approach1 {
    class Twitter {
        private static int timestamp = 0;
        private Map<Integer, List<int[]>> tweets = new HashMap<>();
        private Map<Integer, Set<Integer>> followMap = new HashMap<>();
    
        public void postTweet(int userId, int tweetId) {
            tweets.putIfAbsent(userId, new ArrayList<>());
            tweets.get(userId).add(new int[]{timestamp++, tweetId});
        }
    
        public List<Integer> getNewsFeed(int userId) {
            PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> b[0] - a[0]);
            Set<Integer> followees = followMap.getOrDefault(userId, new HashSet<>());
            followees.add(userId);
    
            for (int followee : followees) {
                List<int[]> tweetList = tweets.getOrDefault(followee, new ArrayList<>());
                maxHeap.addAll(tweetList);
            }
    
            List<Integer> res = new ArrayList<>();
            while (!maxHeap.isEmpty() && res.size() < 10) {
                res.add(maxHeap.poll()[1]);
            }
            return res;
        }
    
        public void follow(int followerId, int followeeId) {
            followMap.putIfAbsent(followerId, new HashSet<>());
            followMap.get(followerId).add(followeeId);
        }
    
        public void unfollow(int followerId, int followeeId) {
            if (followMap.containsKey(followerId)) {
                followMap.get(followerId).remove(followeeId);
            }
        }
    }
}
```

### 💡 Approach 2: 2 Approaches in Java: Push-Based and Pull-Based with Detailed Explanation — [`Solution0355_DesignTwitter_Approach2.java`](./Solution0355_DesignTwitter_Approach2.java)

#### 📝 Explanation

**Push-Based Approach**

**Approach**

When a user posts a tweet, it is broadcasted to all of their followers' news feed caches as well as the user's own news feed cache. The tweet is added to the front of the cache to ensure that the most recent tweet appears first.

When the user wants to retrieve the top 10 most recent tweets, they can simply access their news feed cache and retrieve the first 10 entries.

However, challenges arise when a user A follows user B. In this case, all of user B’s tweets must be merged into user A’s news feed cache to keep it up-to-date. Similarly, when a user unfollows another user, all of the followed user's tweets need to be removed from the follower's news feed cache.

**Time complexity**

**postTweet**: O(F), where F is no. of followers
**getNewsFeed**: O(10) = O(1)
**follow and unfollow**: O(N + T), where N is size of user's news feed cache and T is no. of followee's tweets

**Pull-Based Approach**

**Approach**

Each user maintains a personal tweet list implemented as a singly linked list, where new tweets are always added to the front.

When a user requests their news feed, it pulls tweets from the user’s own tweet list as well as from the lists of users they follow. This operation is conceptually similar to merging k sorted linked lists, where each list is sorted by descending timestamp. To efficiently retrieve the 10 most recent tweets across these lists, a max heap (priority queue) is used to always select the tweet with the latest timestamp.

**Time complexity**

**postTweet**: O(1)
**getNewsFeed**: O(10 log k), where k = number of tweet sources (user + followees)
**follow and unfollow**: O(1)

_Explanation source: [original post](https://leetcode.com/problems/design-twitter/solutions/6647272/)_

```java
import java.util.*;

public class Solution0355_DesignTwitter_Approach2 {
    class Tweet{
        private int tweetId;
        private int timestamp;
    
        public Tweet(int tweetId, int timestamp){
            this.tweetId = tweetId;
            this.timestamp = timestamp;
        }
    
        public int getTweetId(){
            return this.tweetId;
        }
    
        public int getTimestamp(){
            return this.timestamp;
        }
    }
    
    class User{
        private int userId;
        private Set<User> following;
        private Set<User> followers;
        private LinkedList<Tweet> tweets;
        private LinkedList<Tweet> newsFeedCache;
    
        public User(int userId){
            this.userId = userId;
            this.following = new HashSet<>();
            this.followers = new HashSet<>();
            this.tweets = new LinkedList<>();
            this.newsFeedCache = new LinkedList<>();
        }
    
        public Set<User> getFollowing(){
            return this.following;
        }
    
        public void addFollowee(User followee){
            this.following.add(followee);
        }
    
        public void removeFollowee(User followee){
            this.following.remove(followee);
        }
    
        public Set<User> getFollowers(){
            return this.followers;
        }
    
        public void addFollower(User follower){
            this.followers.add(follower);
        }
    
        public void removeFollower(User follower){
            this.followers.remove(follower);
        }
    
        public LinkedList<Tweet> getTweets(){
            return this.tweets;
        }
    
        public Tweet postTweet(int tweetId, int timestamp){
            Tweet new_tweet = new Tweet(tweetId, timestamp);
    
            // Add the new tweet to the front of the user's tweet list (most recent first)
            this.tweets.addFirst(new_tweet);
        
            return new_tweet;
        }
    
        public LinkedList<Tweet> getNewsFeedCache(){
            return this.newsFeedCache;
        }
    
        public void addTweetIntoCache(Tweet tweet){
            this.newsFeedCache.addFirst(tweet);
        }
    
        /**
        * Merges a list of tweets from a followee into the existing cached news feed,
        * maintaining descending order based on timestamp (latest first).
        */
        public void mergeTweetsIntoCache(LinkedList<Tweet> followee_tweets){
            LinkedList<Tweet> merged_list = new LinkedList<>();
    
            Iterator<Tweet> it1 = this.newsFeedCache.iterator();
            Iterator<Tweet> it2 = followee_tweets.iterator();
    
            Tweet t1 = it1.hasNext() ? it1.next() : null;
            Tweet t2 = it2.hasNext() ? it2.next() : null;
    
            while(t1 != null || t2 != null){
                if(t2 == null || (t1 != null && t1.getTimestamp() >= t2.getTimestamp())){
                    merged_list.add(t1);
                    t1 = it1.hasNext() ? it1.next() : null;
                }
                else if(t1 == null || (t2 != null && t1.getTimestamp() < t2.getTimestamp())){
                    merged_list.add(t2);
                    t2 = it2.hasNext() ? it2.next() : null;
                }
            }
    
            this.newsFeedCache = merged_list;
        }
    
        /*
        * Removes tweets posted by a followee from the cached news feed.
        */
        public void removeTweetsFromCache(LinkedList<Tweet> followee_tweets){
            if(followee_tweets == null){
                return;
            }
            
            Set<Integer> followee_tweets_id = new HashSet<>();
    
            for(Tweet followee_tweet : followee_tweets){
                followee_tweets_id.add(followee_tweet.getTweetId());
            }
    
            Iterator<Tweet> it = this.newsFeedCache.iterator();
            while(it.hasNext()){
                Tweet tweet = it.next();
                if(followee_tweets_id.contains(tweet.getTweetId())){
                    it.remove();
                }
            }
        }
    }
    
    class UserStore{
        Map<Integer, User> user_mapper;
    
        public UserStore(){
            user_mapper = new HashMap<>();
        }
    
        public User getUserById(int userId){
            user_mapper.putIfAbsent(userId, new User(userId));
            return user_mapper.get(userId);
        }
    }
    
    class Twitter {
        static int curr_timestamp = 0;
        final int NEWS_FEED_LIMIT = 10;
        UserStore user_store;
    
        public Twitter() {
            user_store = new UserStore();
        }
        
        /*
        * Posts a tweet for a given user and adds it to the news feed cache of the user and all their followers.
        */
        public void postTweet(int userId, int tweetId) {
            User user = user_store.getUserById(userId);
            Tweet new_tweet = user.postTweet(tweetId, curr_timestamp++);
    
            user.addTweetIntoCache(new_tweet);
    
            Set<User> followers = user.getFollowers();
            for(User follower : followers){
                follower.addTweetIntoCache(new_tweet);
            }
        }
        
        /**
        * Retrieves the news feed for a given user, consisting of the latest tweets in the user's cache.
        * It limits the number of tweets returned by the constant NEWS_FEED_LIMIT.
        */
        public List<Integer> getNewsFeed(int userId) {
            List<Integer> news_feed = new ArrayList<>();
        
            User user = user_store.getUserById(userId);
            LinkedList<Tweet> newsFeedCache = user.getNewsFeedCache();
    
            for(Tweet tweet : newsFeedCache){
                news_feed.add(tweet.getTweetId());
                if(news_feed.size() == NEWS_FEED_LIMIT){
                    break;
                }
            }
    
            return news_feed;
        }
        
        public void follow(int followerId, int followeeId) {
            User follower = user_store.getUserById(followerId);
            User followee = user_store.getUserById(followeeId);
    
            if(follower.getFollowing().contains(followee)){
                return;
            }
    
            follower.addFollowee(followee);
            followee.addFollower(follower);
    
            follower.mergeTweetsIntoCache(followee.getTweets());
        }
        
        public void unfollow(int followerId, int followeeId) {
            User follower = user_store.getUserById(followerId);
            User followee = user_store.getUserById(followeeId);
    
            if(!follower.getFollowing().contains(followee)){
                return;
            }
    
            follower.removeFollowee(followee);
            followee.removeFollower(follower);
    
            follower.removeTweetsFromCache(followee.getTweets());
        }
    }
    
    /**
     * Your Twitter object will be instantiated and called as such:
     * Twitter obj = new Twitter();
     * obj.postTweet(userId,tweetId);
     * List<Integer> param_2 = obj.getNewsFeed(userId);
     * obj.follow(followerId,followeeId);
     * obj.unfollow(followerId,followeeId);
     */
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0355_DesignTwitter_Approach3.java`](./Solution0355_DesignTwitter_Approach3.java)

```java
import java.util.*;

public class Solution0355_DesignTwitter_Approach3 {
    class Twitter {
      int count;
      HashMap<Integer, List<int[]>> tweetMap;
      HashMap<Integer, HashSet<Integer>> followerMap;
        
      public Twitter() {
        count = 0;
        tweetMap = new HashMap<>();
        followerMap = new HashMap<>();
      }
        
      public void postTweet(int userId, int tweetId) {
        tweetMap.computeIfAbsent(userId,
          k -> new ArrayList<>()
        );
    
        tweetMap.computeIfPresent(userId, (k, v) -> {
          v.add(new int[]{count, tweetId});
          return v;
        });
    
        ++count;
      }
        
      public List<Integer> getNewsFeed(int userId) {
        List<Integer> res = new ArrayList<>();
    
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> 
          Integer.compare(b[0], a[0])
        );
    
        followerMap.computeIfAbsent(userId,
          k -> new HashSet<>()
        );
    
        followerMap.get(userId).add(userId);
    
        followerMap.get(userId).forEach((followeeId) -> {
          if (tweetMap.containsKey(followeeId)) {
            int i = tweetMap.get(followeeId).size() - 1;
            int[] tweet = tweetMap.get(followeeId).get(i);
            pq.offer(new int[]{tweet[0], tweet[1], 
              followeeId, --i});  
          }
        });
    
        while (!pq.isEmpty() && res.size() < 10) {
          int[] data = pq.poll();
          res.add(data[1]);
    
          if (data[3] >= 0) {
            int[] tweet = tweetMap.get(data[2]).get(data[3]);
            pq.offer(new int[]{tweet[0], tweet[1], 
              data[2], --data[3]});
          }
        }
    
        return res;
      }
        
      public void follow(int followerId, int followeeId) {
        followerMap.computeIfAbsent(followerId, 
          k -> new HashSet<>());
    
        followerMap.computeIfPresent(followerId, (k, v) -> {
          v.add(followeeId);
          return v;
        }); 
      }
        
      public void unfollow(int followerId, int followeeId) {
        HashSet<Integer> set = followerMap.computeIfAbsent(followerId, 
          k -> new HashSet<>());
    
        if (set.contains(followeeId)) {
          set.remove(followeeId);
        }
      }
    }
    
    /**
     * Your Twitter object will be instantiated and called as such:
     * Twitter obj = new Twitter();
     * obj.postTweet(userId,tweetId);
     * List<Integer> param_2 = obj.getNewsFeed(userId);
     * obj.follow(followerId,followeeId);
     * obj.unfollow(followerId,followeeId);
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0355_DesignTwitter_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0355_design_twitter/java/Solution0355_DesignTwitter_Approach1Test.java)
- [`Solution0355_DesignTwitter_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0355_design_twitter/java/Solution0355_DesignTwitter_Approach2Test.java)
- [`Solution0355_DesignTwitter_Approach3Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0355_design_twitter/java/Solution0355_DesignTwitter_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
