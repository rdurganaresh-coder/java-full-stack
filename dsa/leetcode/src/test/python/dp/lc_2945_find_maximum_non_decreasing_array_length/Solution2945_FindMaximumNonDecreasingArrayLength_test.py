import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2945_find_maximum_non_decreasing_array_length/python'))

import pytest

from Solution2945_FindMaximumNonDecreasingArrayLength import Solution2945_FindMaximumNonDecreasingArrayLength


def test_example1():
    assert Solution2945_FindMaximumNonDecreasingArrayLength().findMaximumLength([5, 2, 2]) == 1


def test_example2():
    assert Solution2945_FindMaximumNonDecreasingArrayLength().findMaximumLength([1, 2, 3, 4]) == 4


def test_example3():
    assert Solution2945_FindMaximumNonDecreasingArrayLength().findMaximumLength([4, 3, 2, 6]) == 3
