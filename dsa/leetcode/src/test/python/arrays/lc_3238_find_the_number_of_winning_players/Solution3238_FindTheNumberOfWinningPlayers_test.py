import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3238_find_the_number_of_winning_players/python'))

import pytest

from Solution3238_FindTheNumberOfWinningPlayers import Solution3238_FindTheNumberOfWinningPlayers


def test_example1():
    assert Solution3238_FindTheNumberOfWinningPlayers().winningPlayerCount(4, [[0, 0], [1, 0], [1, 0], [2, 1], [2, 1], [2, 0]]) == 2


def test_example2():
    assert Solution3238_FindTheNumberOfWinningPlayers().winningPlayerCount(5, [[1, 1], [1, 2], [1, 3], [1, 4]]) == 0


def test_example3():
    assert Solution3238_FindTheNumberOfWinningPlayers().winningPlayerCount(5, [[1, 1], [2, 4], [2, 4], [2, 4]]) == 1
