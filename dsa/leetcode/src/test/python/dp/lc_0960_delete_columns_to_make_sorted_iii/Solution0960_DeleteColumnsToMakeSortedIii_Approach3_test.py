import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0960_delete_columns_to_make_sorted_iii/python'))

import pytest

from Solution0960_DeleteColumnsToMakeSortedIii_Approach3 import Solution0960_DeleteColumnsToMakeSortedIii_Approach3


def test_example1():
    assert Solution0960_DeleteColumnsToMakeSortedIii_Approach3().minDeletionSize(['babca', 'bbazb']) == 3


def test_example2():
    assert Solution0960_DeleteColumnsToMakeSortedIii_Approach3().minDeletionSize(['edcba']) == 4


def test_example3():
    assert Solution0960_DeleteColumnsToMakeSortedIii_Approach3().minDeletionSize(['ghi', 'def', 'abc']) == 0
