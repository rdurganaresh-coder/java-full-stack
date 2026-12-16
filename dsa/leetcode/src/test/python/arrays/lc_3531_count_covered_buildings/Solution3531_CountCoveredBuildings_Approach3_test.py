import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3531_count_covered_buildings/python'))

import pytest

from Solution3531_CountCoveredBuildings_Approach3 import Solution3531_CountCoveredBuildings_Approach3


def test_example1():
    assert Solution3531_CountCoveredBuildings_Approach3().countCoveredBuildings(3, [[1, 2], [2, 2], [3, 2], [2, 1], [2, 3]]) == 1


def test_example2():
    assert Solution3531_CountCoveredBuildings_Approach3().countCoveredBuildings(3, [[1, 1], [1, 2], [2, 1], [2, 2]]) == 0


def test_example3():
    assert Solution3531_CountCoveredBuildings_Approach3().countCoveredBuildings(5, [[1, 3], [3, 2], [3, 3], [3, 5], [5, 3]]) == 1
