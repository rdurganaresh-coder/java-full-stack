import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0944_delete_columns_to_make_sorted/python'))

import pytest

from Solution0944_DeleteColumnsToMakeSorted_Approach2 import Solution0944_DeleteColumnsToMakeSorted_Approach2


def test_example1():
    assert Solution0944_DeleteColumnsToMakeSorted_Approach2().minDeletionSize(['cba', 'daf', 'ghi']) == 1


def test_example2():
    assert Solution0944_DeleteColumnsToMakeSorted_Approach2().minDeletionSize(['a', 'b']) == 0


def test_example3():
    assert Solution0944_DeleteColumnsToMakeSorted_Approach2().minDeletionSize(['zyx', 'wvu', 'tsr']) == 3
