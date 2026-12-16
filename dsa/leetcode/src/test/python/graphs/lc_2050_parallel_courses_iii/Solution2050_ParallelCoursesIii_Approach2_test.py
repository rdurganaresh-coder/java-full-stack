import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_2050_parallel_courses_iii/python'))

import pytest

from Solution2050_ParallelCoursesIii_Approach2 import Solution2050_ParallelCoursesIii_Approach2


def test_example1():
    assert Solution2050_ParallelCoursesIii_Approach2().minimumTime(3, [[1, 3], [2, 3]], [3, 2, 5]) == 8


def test_example2():
    assert Solution2050_ParallelCoursesIii_Approach2().minimumTime(5, [[1, 5], [2, 5], [3, 5], [3, 4], [4, 5]], [1, 2, 3, 4, 5]) == 12
