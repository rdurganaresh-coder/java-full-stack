import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2420_find_all_good_indices/python'))

import pytest

from Solution2420_FindAllGoodIndices import Solution2420_FindAllGoodIndices


def test_example1():
    assert Solution2420_FindAllGoodIndices().goodIndices([2, 1, 1, 1, 3, 4, 1], 2) == [2, 3]


def test_example2():
    assert Solution2420_FindAllGoodIndices().goodIndices([2, 1, 1, 2], 2) == []
