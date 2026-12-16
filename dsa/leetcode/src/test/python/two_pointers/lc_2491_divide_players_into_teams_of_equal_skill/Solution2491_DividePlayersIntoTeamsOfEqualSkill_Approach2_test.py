import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2491_divide_players_into_teams_of_equal_skill/python'))

import pytest

from Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach2 import Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach2


def test_example1():
    assert Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach2().dividePlayers([3, 2, 5, 1, 3, 4]) == 22


def test_example2():
    assert Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach2().dividePlayers([3, 4]) == 12


def test_example3():
    assert Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach2().dividePlayers([1, 1, 2, 3]) == -1
