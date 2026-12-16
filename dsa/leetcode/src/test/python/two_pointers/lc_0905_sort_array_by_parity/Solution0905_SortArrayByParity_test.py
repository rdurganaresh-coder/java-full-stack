import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0905_sort_array_by_parity/python'))

import pytest

from Solution0905_SortArrayByParity import Solution0905_SortArrayByParity


def test_example1():
    assert Solution0905_SortArrayByParity().sortArrayByParity([3, 1, 2, 4]) == [2, 4, 3, 1]


def test_example2():
    assert Solution0905_SortArrayByParity().sortArrayByParity([0]) == [0]
