import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2374_node_with_highest_edge_score/python'))

import pytest

from Solution2374_NodeWithHighestEdgeScore_Approach1 import Solution2374_NodeWithHighestEdgeScore_Approach1


def test_example1():
    assert Solution2374_NodeWithHighestEdgeScore_Approach1().edgeScore([1, 0, 0, 0, 0, 7, 7, 5]) == 7


def test_example2():
    assert Solution2374_NodeWithHighestEdgeScore_Approach1().edgeScore([2, 0, 0, 2]) == 0
