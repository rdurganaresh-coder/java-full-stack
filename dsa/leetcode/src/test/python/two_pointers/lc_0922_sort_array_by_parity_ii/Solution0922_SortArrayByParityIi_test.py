import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0922_sort_array_by_parity_ii/python'))

import pytest

from Solution0922_SortArrayByParityIi import Solution0922_SortArrayByParityIi


def test_example1():
    assert Solution0922_SortArrayByParityIi().sortArrayByParityII([4, 2, 5, 7]) == [4, 5, 2, 7]


def test_example2():
    assert Solution0922_SortArrayByParityIi().sortArrayByParityII([2, 3]) == [2, 3]
