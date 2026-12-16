import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0685_redundant_connection_ii/python'))

import pytest

from Solution0685_RedundantConnectionIi import Solution0685_RedundantConnectionIi


def test_example1():
    assert Solution0685_RedundantConnectionIi().findRedundantDirectedConnection([[1, 2], [1, 3], [2, 3]]) == [2, 3]


def test_example2():
    assert Solution0685_RedundantConnectionIi().findRedundantDirectedConnection([[1, 2], [2, 3], [3, 4], [4, 1], [1, 5]]) == [4, 1]
