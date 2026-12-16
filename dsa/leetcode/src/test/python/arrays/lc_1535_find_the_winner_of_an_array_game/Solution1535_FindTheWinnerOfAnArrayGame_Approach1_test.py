import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1535_find_the_winner_of_an_array_game/python'))

import pytest

from Solution1535_FindTheWinnerOfAnArrayGame_Approach1 import Solution1535_FindTheWinnerOfAnArrayGame_Approach1


def test_example1():
    assert Solution1535_FindTheWinnerOfAnArrayGame_Approach1().getWinner([2, 1, 3, 5, 4, 6, 7], 2) == 5


def test_example2():
    assert Solution1535_FindTheWinnerOfAnArrayGame_Approach1().getWinner([3, 2, 1], 10) == 3
