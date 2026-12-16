import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2841_maximum_sum_of_almost_unique_subarray/python'))

import pytest

from Solution2841_MaximumSumOfAlmostUniqueSubarray import Solution2841_MaximumSumOfAlmostUniqueSubarray


def test_example1():
    assert Solution2841_MaximumSumOfAlmostUniqueSubarray().maxSum([2, 6, 7, 3, 1, 7], 3, 4) == 18


def test_example2():
    assert Solution2841_MaximumSumOfAlmostUniqueSubarray().maxSum([5, 9, 9, 2, 4, 5, 4], 1, 3) == 23


def test_example3():
    assert Solution2841_MaximumSumOfAlmostUniqueSubarray().maxSum([1, 2, 1, 2, 1, 2, 1], 3, 3) == 0
