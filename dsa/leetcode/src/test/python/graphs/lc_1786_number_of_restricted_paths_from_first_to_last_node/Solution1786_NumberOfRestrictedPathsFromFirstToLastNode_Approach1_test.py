import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_1786_number_of_restricted_paths_from_first_to_last_node/python'))

import pytest

from Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach1 import Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach1


def test_example1():
    assert Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach1().countRestrictedPaths(5, [[1, 2, 3], [1, 3, 3], [2, 3, 1], [1, 4, 2], [5, 2, 2], [3, 5, 1], [5, 4, 10]]) == 3


def test_example2():
    assert Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach1().countRestrictedPaths(7, [[1, 3, 1], [4, 1, 2], [7, 3, 4], [2, 5, 3], [5, 6, 1], [6, 7, 2], [7, 5, 3], [2, 6, 4]]) == 1
