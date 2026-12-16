import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1900_the_earliest_and_latest_rounds_where_players_compete/python'))

import pytest

from Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach1 import Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach1


def test_example1():
    assert Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach1().earliestAndLatest(11, 2, 4) == [3, 4]


def test_example2():
    assert Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach1().earliestAndLatest(5, 1, 5) == [1, 1]
