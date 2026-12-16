import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0955_delete_columns_to_make_sorted_ii/python'))

import pytest

from Solution0955_DeleteColumnsToMakeSortedIi_Approach2 import Solution0955_DeleteColumnsToMakeSortedIi_Approach2


def test_example1():
    assert Solution0955_DeleteColumnsToMakeSortedIi_Approach2().minDeletionSize(['ca', 'bb', 'ac']) == 1


def test_example2():
    assert Solution0955_DeleteColumnsToMakeSortedIi_Approach2().minDeletionSize(['xc', 'yb', 'za']) == 0


def test_example3():
    assert Solution0955_DeleteColumnsToMakeSortedIi_Approach2().minDeletionSize(['zyx', 'wvu', 'tsr']) == 3
