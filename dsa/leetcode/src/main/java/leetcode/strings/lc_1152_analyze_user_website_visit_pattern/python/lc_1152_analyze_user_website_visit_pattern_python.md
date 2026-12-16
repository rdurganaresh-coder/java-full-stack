[← Back to Strings](../../README.md)

# 🧩 #1152 — Analyze User Website Visit Pattern (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/analyze-user-website-visit-pattern/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution1152_AnalyzeUserWebsiteVisitPattern_test.py`](../../../../../../test/python/strings/lc_1152_analyze_user_website_visit_pattern/Solution1152_AnalyzeUserWebsiteVisitPattern_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1152_AnalyzeUserWebsiteVisitPattern.py`](./Solution1152_AnalyzeUserWebsiteVisitPattern.py)

```python
class Node:
    def __init__(self, name, timestamp, website):
        self.name = name
        self.timestamp = timestamp
        self.website = website


class Solution1152_AnalyzeUserWebsiteVisitPattern:
    def mostVisitedPattern(
        self, username: List[str], timestamp: List[int], website: List[str]
    ) -> List[str]:
        nodes = [
            Node(name, ts, site)
            for name, ts, site in zip(username, timestamp, website)
        ]
        nodes.sort(key=lambda x: x.timestamp)
        user_visits = defaultdict(list)
        for node in nodes:
            user_visits[node.name].append(node)

        route = defaultdict(int)
        for visits in user_visits.values():
            tmp = set()
            for i, j, k in combinations(range(len(visits)), 3):
                path = (visits[i].website, visits[j].website, visits[k].website)
                tmp.add(path)
            for path in tmp:
                route[path] += 1

        max_count = -1
        result = ()
        for path, count in route.items():
            if count > max_count or (count == max_count and path < result):
                max_count = count
                result = path
        return list(result)
```
