import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_2285_maximum_total_importance_of_roads/python'))

import pytest

from Solution2285_MaximumTotalImportanceOfRoads import Solution2285_MaximumTotalImportanceOfRoads


def test_example1():
    assert Solution2285_MaximumTotalImportanceOfRoads().maximumImportance(5, [[0, 1], [1, 2], [2, 3], [0, 2], [1, 3], [2, 4]]) == 43


def test_example2():
    assert Solution2285_MaximumTotalImportanceOfRoads().maximumImportance(5, [[0, 3], [2, 4], [1, 3]]) == 20
