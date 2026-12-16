import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2924_find_champion_ii/python'))

import pytest

from Solution2924_FindChampionIi import Solution2924_FindChampionIi


def test_example1():
    assert Solution2924_FindChampionIi().findChampion(3, [[0, 1], [1, 2]]) == 0


def test_example2():
    assert Solution2924_FindChampionIi().findChampion(4, [[0, 2], [1, 3], [1, 2]]) == -1
