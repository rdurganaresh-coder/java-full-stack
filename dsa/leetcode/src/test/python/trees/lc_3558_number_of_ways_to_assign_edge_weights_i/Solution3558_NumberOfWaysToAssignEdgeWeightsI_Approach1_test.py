import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3558_number_of_ways_to_assign_edge_weights_i/python'))

import pytest

from Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach1 import Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach1


def test_example1():
    assert Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach1().assignEdgeWeights([[1, 2]]) == 1


def test_example2():
    assert Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach1().assignEdgeWeights([[1, 2], [1, 3], [3, 4], [3, 5]]) == 2
