import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_3357_minimize_the_maximum_adjacent_element_difference/python'))

import pytest

from Solution3357_MinimizeTheMaximumAdjacentElementDifference import Solution3357_MinimizeTheMaximumAdjacentElementDifference


def test_example1():
    assert Solution3357_MinimizeTheMaximumAdjacentElementDifference().minDifference([1, 2, -1, 10, 8]) == 4


def test_example2():
    assert Solution3357_MinimizeTheMaximumAdjacentElementDifference().minDifference([-1, -1, -1]) == 0


def test_example3():
    assert Solution3357_MinimizeTheMaximumAdjacentElementDifference().minDifference([-1, 10, -1, 8]) == 1
