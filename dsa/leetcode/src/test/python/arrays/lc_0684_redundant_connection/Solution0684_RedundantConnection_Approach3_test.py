import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0684_redundant_connection/python'))

import pytest

from Solution0684_RedundantConnection_Approach3 import Solution0684_RedundantConnection_Approach3


def test_example1():
    assert Solution0684_RedundantConnection_Approach3().findRedundantConnection([[1, 2], [1, 3], [2, 3]]) == [2, 3]


def test_example2():
    assert Solution0684_RedundantConnection_Approach3().findRedundantConnection([[1, 2], [2, 3], [3, 4], [1, 4], [1, 5]]) == [1, 4]
