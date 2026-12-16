import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_2923_find_champion_i/python'))

import pytest

from Solution2923_FindChampionI import Solution2923_FindChampionI


def test_example1():
    assert Solution2923_FindChampionI().findChampion([[0, 1], [0, 0]]) == 0


def test_example2():
    assert Solution2923_FindChampionI().findChampion([[0, 0, 1], [1, 0, 1], [0, 0, 0]]) == 1
