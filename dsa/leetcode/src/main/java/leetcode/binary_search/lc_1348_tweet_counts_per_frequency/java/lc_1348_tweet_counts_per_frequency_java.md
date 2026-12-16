<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1348 — Tweet Counts Per Frequency

### *Binary Search · Hash Table, String, Binary Search, Design, Sorting, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1348** | 🟡 Medium | Hash Table, String, Binary Search, Design, Sorting, Ordered Set | [`Solution1348_TweetCountsPerFrequency.java`](./Solution1348_TweetCountsPerFrequency.java) | [Open Problem](https://leetcode.com/problems/tweet-counts-per-frequency/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A social media company is trying to monitor activity on their site by analyzing the number of tweets that occur in select periods of time. These periods can be partitioned into smaller **time chunks** based on a certain frequency (every **minute** , **hour** , or **day**).

For example, the period `[10, 10000]` (in **seconds**) would be partitioned into the following **time chunks** with these frequencies:

  * Every **minute** (60-second chunks): `[10,69]`, `[70,129]`, `[130,189]`, `...`, `[9970,10000]`
  * Every **hour** (3600-second chunks): `[10,3609]`, `[3610,7209]`, `[7210,10000]`
  * Every **day** (86400-second chunks): `[10,10000]`



Notice that the last chunk may be shorter than the specified frequency's chunk size and will always end with the end time of the period (`10000` in the above example).

Design and implement an API to help the company with their analysis.

Implement the `TweetCounts` class:

  * `TweetCounts()` Initializes the `TweetCounts` object.
  * `void recordTweet(String tweetName, int time)` Stores the `tweetName` at the recorded `time` (in **seconds**).
  * `List<Integer> getTweetCountsPerFrequency(String freq, String tweetName, int startTime, int endTime)` Returns a list of integers representing the number of tweets with `tweetName` in each **time chunk** for the given period of time `[startTime, endTime]` (in **seconds**) and frequency `freq`. 
    * `freq` is one of `"minute"`, `"hour"`, or `"day"` representing a frequency of every **minute** , **hour** , or **day** respectively.



**Example:**
    
    
    **Input**
    ["TweetCounts","recordTweet","recordTweet","recordTweet","getTweetCountsPerFrequency","getTweetCountsPerFrequency","recordTweet","getTweetCountsPerFrequency"]
    [[],["tweet3",0],["tweet3",60],["tweet3",10],["minute","tweet3",0,59],["minute","tweet3",0,60],["tweet3",120],["hour","tweet3",0,210]]
    
    **Output**
    [null,null,null,null,[2],[2,1],null,[4]]
    
    **Explanation**
    TweetCounts tweetCounts = new TweetCounts();
    tweetCounts.recordTweet("tweet3", 0);                              // New tweet "tweet3" at time 0
    tweetCounts.recordTweet("tweet3", 60);                             // New tweet "tweet3" at time 60
    tweetCounts.recordTweet("tweet3", 10);                             // New tweet "tweet3" at time 10
    tweetCounts.getTweetCountsPerFrequency("minute", "tweet3", 0, 59); // return [2]; chunk [0,59] had 2 tweets
    tweetCounts.getTweetCountsPerFrequency("minute", "tweet3", 0, 60); // return [2,1]; chunk [0,59] had 2 tweets, chunk [60,60] had 1 tweet
    tweetCounts.recordTweet("tweet3", 120);                            // New tweet "tweet3" at time 120
    tweetCounts.getTweetCountsPerFrequency("hour", "tweet3", 0, 210);  // return [4]; chunk [0,210] had 4 tweets
    

**Constraints:**

  * `0 <= time, startTime, endTime <= 10^9`
  * `0 <= endTime - startTime <= 10^4`
  * There will be at most `10^4` calls **in total** to `recordTweet` and `getTweetCountsPerFrequency`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1348_TweetCountsPerFrequency.java`](./Solution1348_TweetCountsPerFrequency.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Hence this question requires a binary search to find number of tweets in a given interval, one could easily implement an array and have binary search approach to insert new tweets in the array. Implementing binary tree would cut the search and insert from O(n) to O(logn).

Take a look at the code in java below.

_Explanation source: [original post](https://leetcode.com/problems/tweet-counts-per-frequency/solutions/1103544/)_

```java
import java.util.*;

public class Solution1348_TweetCountsPerFrequency {
    class TweetCounts {
    
        public TweetCounts() {
            
        }
        
        public void recordTweet(String tweetName, int time) {
            
        }
        
        public List<Integer> getTweetCountsPerFrequency(String freq, String tweetName, int startTime, int endTime) {
            
        }
    }
    
    /**
     * Your TweetCounts object will be instantiated and called as such:
     * TweetCounts obj = new TweetCounts();
     * obj.recordTweet(tweetName,time);
     * List<Integer> param_2 = obj.getTweetCountsPerFrequency(freq,tweetName,startTime,endTime);
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1348_TweetCountsPerFrequencyTest.java`](../../../../../../test/java/leetcode/binary_search/lc_1348_tweet_counts_per_frequency/java/Solution1348_TweetCountsPerFrequencyTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
