import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1200_minimum_absolute_difference/python'))

import pytest

from Solution1200_MinimumAbsoluteDifference_Approach2 import Solution1200_MinimumAbsoluteDifference_Approach2


def test_example1():
    assert Solution1200_MinimumAbsoluteDifference_Approach2().minimumAbsDifference([4, 2, 1, 3]) == [[1, 2], [2, 3], [3, 4]]


def test_example2():
    assert Solution1200_MinimumAbsoluteDifference_Approach2().minimumAbsDifference([1, 3, 6, 10, 15]) == [[1, 3]]


def test_example3():
    assert Solution1200_MinimumAbsoluteDifference_Approach2().minimumAbsDifference([3, 8, -10, 23, 19, -4, -14, 27]) == [[-14, -10], [19, 23], [23, 27]]
