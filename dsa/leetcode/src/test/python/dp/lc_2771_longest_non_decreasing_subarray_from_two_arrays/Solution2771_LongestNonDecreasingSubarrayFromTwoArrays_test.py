import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2771_longest_non_decreasing_subarray_from_two_arrays/python'))

import pytest

from Solution2771_LongestNonDecreasingSubarrayFromTwoArrays import Solution2771_LongestNonDecreasingSubarrayFromTwoArrays


def test_example1():
    assert Solution2771_LongestNonDecreasingSubarrayFromTwoArrays().maxNonDecreasingLength([2, 3, 1], [1, 2, 1]) == 2


def test_example2():
    assert Solution2771_LongestNonDecreasingSubarrayFromTwoArrays().maxNonDecreasingLength([1, 3, 2, 1], [2, 2, 3, 4]) == 4


def test_example3():
    assert Solution2771_LongestNonDecreasingSubarrayFromTwoArrays().maxNonDecreasingLength([1, 1], [2, 2]) == 2
