import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3105_longest_strictly_increasing_or_strictly_decreasing_subarray/python'))

import pytest

from Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach2 import Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach2


def test_example1():
    assert Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach2().longestMonotonicSubarray([1, 4, 3, 3, 2]) == 2


def test_example2():
    assert Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach2().longestMonotonicSubarray([3, 3, 3, 3]) == 1


def test_example3():
    assert Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach2().longestMonotonicSubarray([3, 2, 1]) == 3
