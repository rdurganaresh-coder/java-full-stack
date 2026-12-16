import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1735_count_ways_to_make_array_with_product/python'))

import pytest

from Solution1735_CountWaysToMakeArrayWithProduct_Approach2 import Solution1735_CountWaysToMakeArrayWithProduct_Approach2


def test_example1():
    assert Solution1735_CountWaysToMakeArrayWithProduct_Approach2().waysToFillArray([[2, 6], [5, 1], [73, 660]]) == [4, 1, 50734910]


def test_example2():
    assert Solution1735_CountWaysToMakeArrayWithProduct_Approach2().waysToFillArray([[1, 1], [2, 2], [3, 3], [4, 4], [5, 5]]) == [1, 2, 3, 10, 5]
