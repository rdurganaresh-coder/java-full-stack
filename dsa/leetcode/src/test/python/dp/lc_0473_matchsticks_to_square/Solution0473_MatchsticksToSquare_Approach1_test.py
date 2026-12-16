import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0473_matchsticks_to_square/python'))

import pytest

from Solution0473_MatchsticksToSquare_Approach1 import Solution0473_MatchsticksToSquare_Approach1


def test_example1():
    assert Solution0473_MatchsticksToSquare_Approach1().makesquare([1, 1, 2, 2, 2]) == True


def test_example2():
    assert Solution0473_MatchsticksToSquare_Approach1().makesquare([3, 3, 3, 3, 4]) == False
