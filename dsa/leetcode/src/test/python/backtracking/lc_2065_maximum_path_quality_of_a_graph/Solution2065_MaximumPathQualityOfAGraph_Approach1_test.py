import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_2065_maximum_path_quality_of_a_graph/python'))

import pytest

from Solution2065_MaximumPathQualityOfAGraph_Approach1 import Solution2065_MaximumPathQualityOfAGraph_Approach1


def test_example1():
    assert Solution2065_MaximumPathQualityOfAGraph_Approach1().maximalPathQuality([0, 32, 10, 43], [[0, 1, 10], [1, 2, 15], [0, 3, 10]], 49) == 75


def test_example2():
    assert Solution2065_MaximumPathQualityOfAGraph_Approach1().maximalPathQuality([5, 10, 15, 20], [[0, 1, 10], [1, 2, 10], [0, 3, 10]], 30) == 25


def test_example3():
    assert Solution2065_MaximumPathQualityOfAGraph_Approach1().maximalPathQuality([1, 2, 3, 4], [[0, 1, 10], [1, 2, 11], [2, 3, 12], [1, 3, 13]], 50) == 7
