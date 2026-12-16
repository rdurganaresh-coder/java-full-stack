import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2410_maximum_matching_of_players_with_trainers/python'))

import pytest

from Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach2 import Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach2


def test_example1():
    assert Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach2().matchPlayersAndTrainers([4, 7, 9], [8, 2, 5, 8]) == 2


def test_example2():
    assert Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach2().matchPlayersAndTrainers([1, 1, 1], [10]) == 1
