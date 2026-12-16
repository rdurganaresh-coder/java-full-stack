import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_2333_minimum_sum_of_squared_difference/python'))

import pytest

from Solution2333_MinimumSumOfSquaredDifference_Approach2 import Solution2333_MinimumSumOfSquaredDifference_Approach2


def test_example1():
    assert Solution2333_MinimumSumOfSquaredDifference_Approach2().minSumSquareDiff([1, 2, 3, 4], [2, 10, 20, 19], 0, 0) == 579


def test_example2():
    assert Solution2333_MinimumSumOfSquaredDifference_Approach2().minSumSquareDiff([1, 4, 10, 12], [5, 8, 6, 9], 1, 1) == 43
