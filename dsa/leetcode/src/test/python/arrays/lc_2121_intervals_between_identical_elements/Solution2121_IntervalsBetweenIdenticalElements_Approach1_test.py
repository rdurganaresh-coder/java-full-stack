import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2121_intervals_between_identical_elements/python'))

import pytest

from Solution2121_IntervalsBetweenIdenticalElements_Approach1 import Solution2121_IntervalsBetweenIdenticalElements_Approach1


def test_example1():
    assert Solution2121_IntervalsBetweenIdenticalElements_Approach1().getDistances([2, 1, 3, 1, 2, 3, 3]) == [4, 2, 7, 2, 4, 4, 5]


def test_example2():
    assert Solution2121_IntervalsBetweenIdenticalElements_Approach1().getDistances([10, 5, 10, 10]) == [5, 0, 3, 4]
