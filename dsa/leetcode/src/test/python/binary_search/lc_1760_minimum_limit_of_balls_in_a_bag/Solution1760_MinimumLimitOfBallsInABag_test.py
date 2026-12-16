import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1760_minimum_limit_of_balls_in_a_bag/python'))

import pytest

from Solution1760_MinimumLimitOfBallsInABag import Solution1760_MinimumLimitOfBallsInABag


def test_example1():
    assert Solution1760_MinimumLimitOfBallsInABag().minimumSize([9], 2) == 3


def test_example2():
    assert Solution1760_MinimumLimitOfBallsInABag().minimumSize([2, 4, 8, 2], 4) == 2
