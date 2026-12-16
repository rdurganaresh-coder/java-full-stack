import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2660_determine_the_winner_of_a_bowling_game/python'))

import pytest

from Solution2660_DetermineTheWinnerOfABowlingGame_Approach1 import Solution2660_DetermineTheWinnerOfABowlingGame_Approach1


def test_example1():
    assert Solution2660_DetermineTheWinnerOfABowlingGame_Approach1().isWinner([5, 10, 3, 2], [6, 5, 7, 3]) == 1


def test_example2():
    assert Solution2660_DetermineTheWinnerOfABowlingGame_Approach1().isWinner([3, 5, 7, 6], [8, 10, 10, 2]) == 2


def test_example3():
    assert Solution2660_DetermineTheWinnerOfABowlingGame_Approach1().isWinner([2, 3], [4, 1]) == 0


def test_example4():
    assert Solution2660_DetermineTheWinnerOfABowlingGame_Approach1().isWinner([1, 1, 1, 10, 10, 10, 10], [10, 10, 10, 10, 1, 1, 1]) == 2
