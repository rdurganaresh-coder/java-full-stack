import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0805_split_array_with_same_average/python'))

import pytest

from Solution0805_SplitArrayWithSameAverage import Solution0805_SplitArrayWithSameAverage


def test_example1():
    assert Solution0805_SplitArrayWithSameAverage().splitArraySameAverage([1, 2, 3, 4, 5, 6, 7, 8]) == True


def test_example2():
    assert Solution0805_SplitArrayWithSameAverage().splitArraySameAverage([3, 1]) == False
