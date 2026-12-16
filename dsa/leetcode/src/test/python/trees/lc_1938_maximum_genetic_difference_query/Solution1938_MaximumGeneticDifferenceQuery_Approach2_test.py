import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_1938_maximum_genetic_difference_query/python'))

import pytest

from Solution1938_MaximumGeneticDifferenceQuery_Approach2 import Solution1938_MaximumGeneticDifferenceQuery_Approach2


def test_example1():
    assert Solution1938_MaximumGeneticDifferenceQuery_Approach2().maxGeneticDifference([-1, 0, 1, 1], [[0, 2], [3, 2], [2, 5]]) == [2, 3, 7]


def test_example2():
    assert Solution1938_MaximumGeneticDifferenceQuery_Approach2().maxGeneticDifference([3, 7, -1, 2, 0, 7, 0, 2], [[4, 6], [1, 15], [0, 5]]) == [6, 14, 7]
