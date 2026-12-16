import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1224_maximum_equal_frequency/python'))

import pytest

from Solution1224_MaximumEqualFrequency import Solution1224_MaximumEqualFrequency


def test_example1():
    assert Solution1224_MaximumEqualFrequency().maxEqualFreq([2, 2, 1, 1, 5, 3, 3, 5]) == 7


def test_example2():
    assert Solution1224_MaximumEqualFrequency().maxEqualFreq([1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5]) == 13
