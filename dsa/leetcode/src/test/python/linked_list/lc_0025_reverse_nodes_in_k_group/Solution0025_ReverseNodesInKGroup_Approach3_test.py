import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/linked_list/lc_0025_reverse_nodes_in_k_group/python'))

import pytest

from Solution0025_ReverseNodesInKGroup_Approach3 import Solution0025_ReverseNodesInKGroup_Approach3


def test_example1():
    assert Solution0025_ReverseNodesInKGroup_Approach3().reverseKGroup([1, 2, 3, 4, 5], 2) == [2, 1, 4, 3, 5]


def test_example2():
    assert Solution0025_ReverseNodesInKGroup_Approach3().reverseKGroup([1, 2, 3, 4, 5], 3) == [3, 2, 1, 4, 5]
