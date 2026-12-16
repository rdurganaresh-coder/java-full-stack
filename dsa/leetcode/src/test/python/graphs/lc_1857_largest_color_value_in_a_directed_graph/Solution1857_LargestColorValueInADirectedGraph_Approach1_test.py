import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_1857_largest_color_value_in_a_directed_graph/python'))

import pytest

from Solution1857_LargestColorValueInADirectedGraph_Approach1 import Solution1857_LargestColorValueInADirectedGraph_Approach1


def test_example1():
    assert Solution1857_LargestColorValueInADirectedGraph_Approach1().largestPathValue('abaca', [[0, 1], [0, 2], [2, 3], [3, 4]]) == 3


def test_example2():
    assert Solution1857_LargestColorValueInADirectedGraph_Approach1().largestPathValue('a', [[0, 0]]) == -1
