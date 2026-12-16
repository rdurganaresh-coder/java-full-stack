import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2616_minimize_the_maximum_difference_of_pairs/python'))

import pytest

from Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach1 import Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach1


def test_example1():
    assert Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach1().minimizeMax([10, 1, 2, 7, 1, 3], 2) == 1


def test_example2():
    assert Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach1().minimizeMax([4, 2, 1, 2], 1) == 0
