import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2682_find_the_losers_of_the_circular_game/python'))

import pytest

from Solution2682_FindTheLosersOfTheCircularGame import Solution2682_FindTheLosersOfTheCircularGame


def test_example1():
    assert Solution2682_FindTheLosersOfTheCircularGame().circularGameLosers(5, 2) == [4, 5]


def test_example2():
    assert Solution2682_FindTheLosersOfTheCircularGame().circularGameLosers(4, 4) == [2, 3, 4]
