import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_3567_minimum_absolute_difference_in_sliding_submatrix/python'))

import pytest

from Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach2 import Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach2


def test_example1():
    assert Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach2().minAbsDiff([[1, 8], [3, -2]], 2) == [[2]]


def test_example2():
    assert Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach2().minAbsDiff([[3, -1]], 1) == [[0, 0]]


def test_example3():
    assert Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach2().minAbsDiff([[1, -2, 3], [2, 3, 5]], 2) == [[1, 2]]
