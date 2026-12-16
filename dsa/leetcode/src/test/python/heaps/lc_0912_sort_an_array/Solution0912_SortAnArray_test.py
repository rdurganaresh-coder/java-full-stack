import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_0912_sort_an_array/python'))

import pytest

from Solution0912_SortAnArray import Solution0912_SortAnArray


def test_example1():
    assert Solution0912_SortAnArray().sortArray([5, 2, 3, 1]) == [1, 2, 3, 5]


def test_example2():
    assert Solution0912_SortAnArray().sortArray([5, 1, 1, 2, 0, 0]) == [0, 0, 1, 1, 2, 5]
