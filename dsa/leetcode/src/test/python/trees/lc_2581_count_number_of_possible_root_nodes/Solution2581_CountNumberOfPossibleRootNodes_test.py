import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2581_count_number_of_possible_root_nodes/python'))

import pytest

from Solution2581_CountNumberOfPossibleRootNodes import Solution2581_CountNumberOfPossibleRootNodes


def test_example1():
    assert Solution2581_CountNumberOfPossibleRootNodes().rootCount([[0, 1], [1, 2], [1, 3], [4, 2]], [[1, 3], [0, 1], [1, 0], [2, 4]], 3) == 3


def test_example2():
    assert Solution2581_CountNumberOfPossibleRootNodes().rootCount([[0, 1], [1, 2], [2, 3], [3, 4]], [[1, 0], [3, 4], [2, 1], [3, 2]], 1) == 5
