import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0757_set_intersection_size_at_least_two/python'))

import pytest

from Solution0757_SetIntersectionSizeAtLeastTwo_Approach1 import Solution0757_SetIntersectionSizeAtLeastTwo_Approach1


def test_example1():
    assert Solution0757_SetIntersectionSizeAtLeastTwo_Approach1().intersectionSizeTwo([[1, 3], [3, 7], [8, 9]]) == 5


def test_example2():
    assert Solution0757_SetIntersectionSizeAtLeastTwo_Approach1().intersectionSizeTwo([[1, 3], [1, 4], [2, 5], [3, 5]]) == 3


def test_example3():
    assert Solution0757_SetIntersectionSizeAtLeastTwo_Approach1().intersectionSizeTwo([[1, 2], [2, 3], [2, 4], [4, 5]]) == 5
