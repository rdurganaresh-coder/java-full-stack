<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1024 — Video Stitching

### *Dynamic Programming · Array, Dynamic Programming, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1024** | 🟡 Medium | Array, Dynamic Programming, Greedy | [`Solution1024_VideoStitching.java`](./Solution1024_VideoStitching.java) | [Open Problem](https://leetcode.com/problems/video-stitching/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a series of video clips from a sporting event that lasted `time` seconds. These video clips can be overlapping with each other and have varying lengths.

Each video clip is described by an array `clips` where `clips[i] = [start_i, end_i]` indicates that the ith clip started at `start_i` and ended at `end_i`.

We can cut these clips into segments freely.

  * For example, a clip `[0, 7]` can be cut into segments `[0, 1] + [1, 3] + [3, 7]`.



Return _the minimum number of clips needed so that we can cut the clips into segments that cover the entire sporting event_ `[0, time]`. If the task is impossible, return `-1`.

**Example 1:**
    
    
    **Input:** clips = [[0,2],[4,6],[8,10],[1,9],[1,5],[5,9]], time = 10
    **Output:** 3
    **Explanation:** We take the clips [0,2], [8,10], [1,9]; a total of 3 clips.
    Then, we can reconstruct the sporting event as follows:
    We cut [1,9] into segments [1,2] + [2,8] + [8,9].
    Now we have segments [0,2] + [2,8] + [8,10] which cover the sporting event [0, 10].
    

**Example 2:**
    
    
    **Input:** clips = [[0,1],[1,2]], time = 5
    **Output:** -1
    **Explanation:** We cannot cover [0,5] with only [0,1] and [1,2].
    

**Example 3:**
    
    
    **Input:** clips = [[0,1],[6,8],[0,2],[5,6],[0,4],[0,3],[6,7],[1,3],[4,7],[1,4],[2,5],[2,6],[3,4],[4,5],[5,7],[6,9]], time = 9
    **Output:** 3
    **Explanation:** We can take clips [0,4], [4,7], and [6,9].
    

**Constraints:**

  * `1 <= clips.length <= 100`
  * `0 <= start_i <= end_i <= 100`
  * `1 <= time <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1024_VideoStitching.java`](./Solution1024_VideoStitching.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**1024. Video Stitching**

**1326. Minimum Number of Taps to Open to Water a Garden**

_Explanation source: [original post](https://leetcode.com/problems/video-stitching/solutions/2176584/)_

```java
import java.util.*;

public class Solution1024_VideoStitching {
    public int videoStitching(int[][] clips, int time) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1024_VideoStitchingTest.java`](../../../../../../test/java/leetcode/dp/lc_1024_video_stitching/java/Solution1024_VideoStitchingTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
