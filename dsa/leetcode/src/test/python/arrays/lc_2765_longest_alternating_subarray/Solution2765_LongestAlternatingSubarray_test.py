import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2765_longest_alternating_subarray/python'))

import pytest

from Solution2765_LongestAlternatingSubarray import Solution2765_LongestAlternatingSubarray


def test_example1():
    assert Solution2765_LongestAlternatingSubarray().alternatingSubarray([2, 3, 4, 3, 4]) == 4


def test_example2():
    assert Solution2765_LongestAlternatingSubarray().alternatingSubarray([4, 5, 6]) == 2
