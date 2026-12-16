import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2401_longest_nice_subarray/python'))

import pytest

from Solution2401_LongestNiceSubarray_Approach2 import Solution2401_LongestNiceSubarray_Approach2


def test_example1():
    assert Solution2401_LongestNiceSubarray_Approach2().longestNiceSubarray([1, 3, 8, 48, 10]) == 3


def test_example2():
    assert Solution2401_LongestNiceSubarray_Approach2().longestNiceSubarray([3, 1, 5, 11, 13]) == 1
