import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1560_most_visited_sector_in_a_circular_track/python'))

import pytest

from Solution1560_MostVisitedSectorInACircularTrack import Solution1560_MostVisitedSectorInACircularTrack


def test_example1():
    assert Solution1560_MostVisitedSectorInACircularTrack().mostVisited(4, [1, 3, 1, 2]) == [1, 2]


def test_example2():
    assert Solution1560_MostVisitedSectorInACircularTrack().mostVisited(2, [2, 1, 2, 1, 2, 1, 2, 1, 2]) == [2]


def test_example3():
    assert Solution1560_MostVisitedSectorInACircularTrack().mostVisited(7, [1, 3, 5, 7]) == [1, 2, 3, 4, 5, 6, 7]
