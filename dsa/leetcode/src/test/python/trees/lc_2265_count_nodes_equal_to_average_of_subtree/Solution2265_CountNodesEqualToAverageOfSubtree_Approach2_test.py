import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2265_count_nodes_equal_to_average_of_subtree/python'))

import pytest

from Solution2265_CountNodesEqualToAverageOfSubtree_Approach2 import Solution2265_CountNodesEqualToAverageOfSubtree_Approach2


def test_example1():
    assert Solution2265_CountNodesEqualToAverageOfSubtree_Approach2().averageOfSubtree([4, 8, 5, 0, 1, None, 6]) == 5


def test_example2():
    assert Solution2265_CountNodesEqualToAverageOfSubtree_Approach2().averageOfSubtree([1]) == 1
