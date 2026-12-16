import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2493_divide_nodes_into_the_maximum_number_of_groups/python'))

import pytest

from Solution2493_DivideNodesIntoTheMaximumNumberOfGroups_Approach3 import Solution2493_DivideNodesIntoTheMaximumNumberOfGroups_Approach3


def test_example1():
    assert Solution2493_DivideNodesIntoTheMaximumNumberOfGroups_Approach3().magnificentSets(6, [[1, 2], [1, 4], [1, 5], [2, 6], [2, 3], [4, 6]]) == 4


def test_example2():
    assert Solution2493_DivideNodesIntoTheMaximumNumberOfGroups_Approach3().magnificentSets(3, [[1, 2], [2, 3], [3, 1]]) == -1
