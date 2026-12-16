import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3559_number_of_ways_to_assign_edge_weights_ii/python'))

import pytest

from Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach1 import Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach1


def test_example1():
    assert Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach1().assignEdgeWeights([[1, 2]], [[1, 1], [1, 2]]) == [0, 1]


def test_example2():
    assert Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach1().assignEdgeWeights([[1, 2], [1, 3], [3, 4], [3, 5]], [[1, 4], [3, 4], [2, 5]]) == [2, 1, 4]
