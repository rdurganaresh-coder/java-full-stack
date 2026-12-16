import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2956_find_common_elements_between_two_arrays/python'))

import pytest

from Solution2956_FindCommonElementsBetweenTwoArrays_Approach2 import Solution2956_FindCommonElementsBetweenTwoArrays_Approach2


def test_example1():
    assert Solution2956_FindCommonElementsBetweenTwoArrays_Approach2().findIntersectionValues([2, 3, 2], [1, 2]) == [2, 1]


def test_example2():
    assert Solution2956_FindCommonElementsBetweenTwoArrays_Approach2().findIntersectionValues([4, 3, 2, 3, 1], [2, 2, 5, 2, 3, 6]) == [3, 4]


def test_example3():
    assert Solution2956_FindCommonElementsBetweenTwoArrays_Approach2().findIntersectionValues([3, 4, 2, 3], [1, 5]) == [0, 0]
