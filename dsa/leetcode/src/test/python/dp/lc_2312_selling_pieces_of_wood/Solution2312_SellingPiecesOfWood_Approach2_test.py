import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2312_selling_pieces_of_wood/python'))

import pytest

from Solution2312_SellingPiecesOfWood_Approach2 import Solution2312_SellingPiecesOfWood_Approach2


def test_example1():
    assert Solution2312_SellingPiecesOfWood_Approach2().sellingWood(3, 5, [[1, 4, 2], [2, 2, 7], [2, 1, 3]]) == 19


def test_example2():
    assert Solution2312_SellingPiecesOfWood_Approach2().sellingWood(4, 6, [[3, 2, 10], [1, 4, 2], [4, 1, 3]]) == 32
