import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_1823_find_the_winner_of_the_circular_game/python'))

import pytest

from Solution1823_FindTheWinnerOfTheCircularGame_Approach2 import Solution1823_FindTheWinnerOfTheCircularGame_Approach2


def test_example1():
    assert Solution1823_FindTheWinnerOfTheCircularGame_Approach2().findTheWinner(5, 2) == 3


def test_example2():
    assert Solution1823_FindTheWinnerOfTheCircularGame_Approach2().findTheWinner(6, 5) == 1
