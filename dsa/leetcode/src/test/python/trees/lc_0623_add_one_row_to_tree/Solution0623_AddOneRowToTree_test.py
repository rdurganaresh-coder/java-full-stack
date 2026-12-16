import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0623_add_one_row_to_tree/python'))

import pytest

from Solution0623_AddOneRowToTree import Solution0623_AddOneRowToTree


def test_example1():
    assert Solution0623_AddOneRowToTree().addOneRow([4, 2, 6, 3, 1, 5], 1, 2) == [4, 1, 1, 2, None, None, 6, 3, 1, 5]


def test_example2():
    assert Solution0623_AddOneRowToTree().addOneRow([4, 2, None, 3, 1], 1, 3) == [4, 2, None, 1, 1, 3, None, None, 1]
