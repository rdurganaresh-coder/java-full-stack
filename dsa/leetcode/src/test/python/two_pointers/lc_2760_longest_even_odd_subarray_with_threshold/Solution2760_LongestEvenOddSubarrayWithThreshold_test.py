import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2760_longest_even_odd_subarray_with_threshold/python'))

import pytest

from Solution2760_LongestEvenOddSubarrayWithThreshold import Solution2760_LongestEvenOddSubarrayWithThreshold


def test_example1():
    assert Solution2760_LongestEvenOddSubarrayWithThreshold().longestAlternatingSubarray([3, 2, 5, 4], 5) == 3


def test_example2():
    assert Solution2760_LongestEvenOddSubarrayWithThreshold().longestAlternatingSubarray([1, 2], 2) == 1


def test_example3():
    assert Solution2760_LongestEvenOddSubarrayWithThreshold().longestAlternatingSubarray([2, 3, 4, 5], 4) == 3
