import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3547_maximum_sum_of_edge_values_in_a_graph/python'))

import pytest

from Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach2 import Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach2


def test_example1():
    assert Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach2().maxScore(4, [[0, 1], [1, 2], [2, 3]]) == 23


def test_example2():
    assert Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach2().maxScore(6, [[0, 3], [4, 5], [2, 0], [1, 3], [2, 4], [1, 5]]) == 82
