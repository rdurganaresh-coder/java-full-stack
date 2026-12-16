[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #2456 — Most Popular Video Creator (Python)

## 📖 Problem Statement

You are given two string arrays `creators` and `ids`, and an integer array `views`, all of length `n`. The `i^th` video on a platform was created by `creators[i]`, has an id of `ids[i]`, and has `views[i]` views.

The **popularity** of a creator is the **sum** of the number of views on **all** of the creator's videos. Find the creator with the **highest** popularity and the id of their **most** viewed video.

  * If multiple creators have the highest popularity, find all of them.
  * If multiple videos have the highest view count for a creator, find the lexicographically **smallest** id.



Note: It is possible for different videos to have the same `id`, meaning that `id`s do not uniquely identify a video. For example, two videos with the same ID are considered as distinct videos with their own viewcount.

Return __ a **2D array** of **strings** `answer` where `answer[i] = [creators_i, id_i]` means that `creators_i` has the **highest** popularity and `id_i` is the **id** of their most **popular** video. The answer can be returned in any order.

**Example 1:**

**Input:** creators = ["alice","bob","alice","chris"], ids = ["one","two","three","four"], views = [5,10,5,4]

**Output:** [["alice","one"],["bob","two"]]

**Explanation:**

The popularity of alice is 5 + 5 = 10.  
The popularity of bob is 10.  
The popularity of chris is 4.  
alice and bob are the most popular creators.  
For bob, the video with the highest view count is "two".  
For alice, the videos with the highest view count are "one" and "three". Since "one" is lexicographically smaller than "three", it is included in the answer.

**Example 2:**

**Input:** creators = ["alice","alice","alice"], ids = ["a","b","c"], views = [1,2,2]

**Output:** [["alice","b"]]

**Explanation:**

The videos with id "b" and "c" have the highest view count.  
Since "b" is lexicographically smaller than "c", it is included in the answer.

**Constraints:**

  * `n == creators.length == ids.length == views.length`
  * `1 <= n <= 10^5`
  * `1 <= creators[i].length, ids[i].length <= 5`
  * `creators[i]` and `ids[i]` consist only of lowercase English letters.
  * `0 <= views[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2456_MostPopularVideoCreator_Approach1_test.py`](../../../../../../test/python/heaps/lc_2456_most_popular_video_creator/Solution2456_MostPopularVideoCreator_Approach1_test.py) · [`Solution2456_MostPopularVideoCreator_Approach2_test.py`](../../../../../../test/python/heaps/lc_2456_most_popular_video_creator/Solution2456_MostPopularVideoCreator_Approach2_test.py) · [`Solution2456_MostPopularVideoCreator_Approach3_test.py`](../../../../../../test/python/heaps/lc_2456_most_popular_video_creator/Solution2456_MostPopularVideoCreator_Approach3_test.py)

### 🐍 Python 1: Simple Solution for 2456. Most Popular Video Creator - Beats 100% — [`Solution2456_MostPopularVideoCreator_Approach1.py`](./Solution2456_MostPopularVideoCreator_Approach1.py)

#### 📝 Explanation

**Intuition**

When I read the problem, I realized I needed to track three things for each creator:

1. The total views of all their videos.

2. The id of their most popular video.

3. The view count of that most popular video.

This helps me identify:

- Which creator has the highest total view count.

- The id of the most popular video for that creator.

**Approach**

1. Initialization: Use a dictionary arr to store for each creator:

    - Total views so far.

    - The id of their most popular video.

    - The view count of that video.

2. Iteration:

    - For each video at index i, check if its creator is already in the dictionary.

    - If they are:

        - Update the most popular video’s id if the current video has higher views or is lexicographically smaller in case of a tie.

        - Add the current video’s views to the total views.

    - If not, initialize the dictionary entry with this video’s data.

3. Tracking maximum popularity:

    - While iterating, also track the maximum total views seen so far.

4. Finding the answer:

    - After iterating over all videos, collect the creators who have total views equal to the maximum.

    - For each such creator, add [creator, id of their most popular video] to the result.

**Complexity**

- Time complexity: O(n)
    We iterate through the videos once (n times), updating a dictionary.

    Finally, we iterate through the creators in the dictionary to collect the final answer.

- Space complexity: O(n)
    The dictionary stores data for each unique creator. In the worst case (all unique creators), it will have n entries.

_Explanation source: [original post](https://leetcode.com/problems/most-popular-video-creator/solutions/6817783/)_

```python
class Solution2456_MostPopularVideoCreator_Approach1:
    def mostPopularCreator(self, creators: List[str], ids: List[str], views: List[int]) -> List[List[str]]:
        arr = {} # creator -> [total views, most popular video id, most popular video views]
        max_views = 0
        for i in range(len(creators)):
            if creators[i] in arr:
                if arr[creators[i]][2] < views[i] or (arr[creators[i]][2] == views[i] and ids[i] < arr[creators[i]][1]):
                    arr[creators[i]][2] = views[i]
                    arr[creators[i]][1] = ids[i]
                arr[creators[i]][0] += views[i]
            else:
                arr[creators[i]] = [views[i], ids[i], views[i]]

            if arr[creators[i]][0] > max_views:
                max_views = arr[creators[i]][0]

        return [[creator, arr[creator][1]] for creator in arr if arr[creator][0] == max_views]
```

### 🐍 Python 2: Python | C++ HashMap — [`Solution2456_MostPopularVideoCreator_Approach2.py`](./Solution2456_MostPopularVideoCreator_Approach2.py)

#### 📝 Explanation

**Complexity**

- Time complexity: O(N)

- Space complexity: O(N)

_Explanation source: [original post](https://leetcode.com/problems/most-popular-video-creator/solutions/7198796/)_

```python
class Solution2456_MostPopularVideoCreator_Approach2:
    def mostPopularCreator(self, creators: List[str], ids: List[str], views: List[int]) -> List[List[str]]:
        videos: dict[str, int] = dict()
        authors: dict[str, int] = dict()
        bound: int = 0
        for i in range(len(creators)):
            authors[creators[i]] = authors.get(creators[i], 0) + views[i]
            bound = max(bound, authors[creators[i]])
            if creators[i] not in videos: videos[creators[i]] = i
            elif views[videos[creators[i]]] < views[i]: videos[creators[i]] = i
            elif views[videos[creators[i]]] == views[i] and ids[videos[creators[i]]] > ids[i]: videos[creators[i]] = i
        output: list[list[str]] = []
        for author, views in authors.items():
            if views != bound: continue
            output.append([author, ids[videos[author]]])
        return output
```

### 🐍 Python 3: Python | Line by line comment | Very easy to understand — [`Solution2456_MostPopularVideoCreator_Approach3.py`](./Solution2456_MostPopularVideoCreator_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: $O(N)$, we have $len(creators) = len(ids) = len(videos) = N$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $O(C)$ where $C$ is the number of unique creators, because we have 2 dictionaries to keep track creators' information
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/most-popular-video-creator/solutions/6880300/)_

```python
class Solution2456_MostPopularVideoCreator_Approach3:
    def mostPopularCreator(self, creators: List[str], ids: List[str], views: List[int]) -> List[List[str]]:
        n = len(creators)
        creator_views = defaultdict(int)  # Store total video views for each creator
        creator_hot_video = dict()  # Store the video with highest views for each creator in format (video, views)
        for i in range(n):
            creator_name = creators[i]  # Get creator name
            creator_views[creator_name] += views[i]  # Add views to creator's total views
            # For each video, there are 3 cases that we can treat this is the highest views video of its creator
            # 1. There are not any video exist for this creator yet
            # 2. Views of this video is higher than the last highest views video of this creator
            # 3. Views equals to the last highest views video but the id is smaller (lexicographically order)
            if creators[i] not in creator_hot_video or \
                    views[i] > creator_hot_video[creator_name][1] or \
                    (views[i] == creator_hot_video[creator_name][1] and \
                        ids[i] < creator_hot_video[creator_name][0]):
                creator_hot_video[creator_name] = (ids[i], views[i])

        highest_views = max(creator_views.values())  # Get the highest total views of all creators
        # Find all creators who have total views equals to the highest views
        best_creators = [creator for creator in creator_views if creator_views[creator] == highest_views]
        # Return the creators with their best video
        return [[creator, creator_hot_video[creator][0]] for creator in best_creators]
```
