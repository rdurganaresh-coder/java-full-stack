# Problem: Course Schedule II
# Approach: Kahn's Algorithm | Beats 100% | O(n + m) Time & Space | Python + Java
# Source: https://leetcode.com/problems/course-schedule-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import deque


class Solution0210_CourseScheduleIi_Approach2:
    def findOrder(self, numCourses: int, prerequisites: List[List[int]]) -> List[int]:
        adjacency_list = [[] for _ in range(numCourses)]
        in_degree = [0] * numCourses
        courses_completed = 0
        course_order = []


        for course, prerequisite in prerequisites:
            adjacency_list[prerequisite].append(course)
            in_degree[course] += 1


        q = deque([i for i in range(numCourses) if in_degree[i] == 0])


        while q:
            course = q.popleft()
            courses_completed += 1
            course_order.append(course)


            for neighbour in adjacency_list[course]:
                in_degree[neighbour] -= 1


                if in_degree[neighbour] == 0:
                    q.append(neighbour)


        return course_order if courses_completed == numCourses else []
