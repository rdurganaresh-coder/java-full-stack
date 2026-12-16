[← Back to Dynamic Programming](../../README.md)

# 🧩 #1024 — Video Stitching (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution1024_VideoStitching_Approach1_test.py`](../../../../../../test/python/dp/lc_1024_video_stitching/Solution1024_VideoStitching_Approach1_test.py) · [`Solution1024_VideoStitching_Approach2_test.py`](../../../../../../test/python/dp/lc_1024_video_stitching/Solution1024_VideoStitching_Approach2_test.py)

### 🐍 Python 1: Python 3   ||   11 lines,  w/ explanation   ||   T/S: 99% / 69% — [`Solution1024_VideoStitching_Approach1.py`](./Solution1024_VideoStitching_Approach1.py)

#### 📝 Explanation

Here's the plan:
- We sort `clip` by increasing `start` and then by decreasing `end` for those clips with same `start`.
- We initiate `t` to keep track of the`end`of the most recent clip we use. If and when `t` equals or exceeds `time`, we return the number of clips. If we run out of clips before that happens, then we return `-1`.
- We iterate through clips. First, grabbing the initial clip in the sorted list. Second, we discard all clips that end before that clip's`end`.
- Third, we acrete all clips that start before `t` in `cSet`and then select from`cSet`the clip with the greatest`end`as the new most recent clip.
- Fouth, we increment`ans`, flush`cSet`, and check whether we are finished.

Notes: Originally I checked whether a clip starting at zero did actually exist, but the code passed without the check, so I removed it. Also, I have paid heed to the excellent suggestions in the comments below.

[https://leetcode.com/problems/video-stitching/submissions/1756366307/](https://leetcode.com/problems/video-stitching/submissions/1756366307/)

I could be wrong, but I think that time complexity is *O*(*N*log*N*) and space complexity is  *O*(*N*), in which *N* ~ `len(clips)`.

_Explanation source: [original post](https://leetcode.com/problems/video-stitching/solutions/3032762/)_

```python
class Solution1024_VideoStitching_Approach1:
    def videoStitching(self, clips: List[List[int]], time: int) -> int:

        clips = deque(sorted(clips, key = lambda x: (x[0],-x[1])))

        t, cSet, ans = 0, set(), 0

        while clips:
            while clips and clips[0][1] <= t: clips.popleft()
            while clips and clips[0][0] <= t: cSet.add(clips.popleft()[1])

            if clips and not cSet: return -1
            t = max(cSet, default = t)
            ans+= 1
            if t >= time: return ans 
            cSet.clear()

        return -1
```

### 🐍 Python 2: Python3 | Detailed Optimal Greedy Solution 🔥🔥🔥 — [`Solution1024_VideoStitching_Approach2.py`](./Solution1024_VideoStitching_Approach2.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
I solved this problem with a greedy approach. This question is very similar to the Jump Game series, so we can use a similar approach.

We first sort the list `clips` by their start value in each box. Then we set up two loops to iterate in. The first one make keeps us within the total time, inside the first loop, we create a variable `prev_farthest` which temperary tracks `farthest`. While the current index is valid and the start value of the current index is within the range of `end`, we update `farthest`. After the inner loop, if we noticed that `farthest` hasn't increased, it means we do not have the valid clips to stich a video, so we return -1 immediately. Otherwise, we update `end` to the new farthest value and increase `res`.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(nlogn)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$
**PLEASE UPVOTE IF THIS WAS HELPFUL!!!**

_Explanation source: [original post](https://leetcode.com/problems/video-stitching/solutions/7611639/)_

```python
class Solution1024_VideoStitching_Approach2:
    def videoStitching(self, clips: List[List[int]], time: int) -> int:
        clips.sort(key=lambda x: x[0])
        end = 0
        farthest = 0
        res = 0
        i = 0
        while farthest < time:
            prev_farthest = farthest
            while i < len(clips) and clips[i][0] <= end:
                farthest = max(farthest, clips[i][1])
                i += 1
            if farthest == prev_farthest:
                return -1
            end = farthest
            res += 1
        return res
```
