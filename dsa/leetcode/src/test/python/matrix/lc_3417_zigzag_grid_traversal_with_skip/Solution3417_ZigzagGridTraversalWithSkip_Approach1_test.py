import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_3417_zigzag_grid_traversal_with_skip/python'))

import pytest

from Solution3417_ZigzagGridTraversalWithSkip_Approach1 import Solution3417_ZigzagGridTraversalWithSkip_Approach1


def test_example1():
    assert Solution3417_ZigzagGridTraversalWithSkip_Approach1().zigzagTraversal([[1, 2], [3, 4]]) == [1, 4]


def test_example2():
    assert Solution3417_ZigzagGridTraversalWithSkip_Approach1().zigzagTraversal([[2, 1], [2, 1], [2, 1]]) == [2, 1, 2]


def test_example3():
    assert Solution3417_ZigzagGridTraversalWithSkip_Approach1().zigzagTraversal([[1, 2, 3], [4, 5, 6], [7, 8, 9]]) == [1, 3, 5, 7, 9]
