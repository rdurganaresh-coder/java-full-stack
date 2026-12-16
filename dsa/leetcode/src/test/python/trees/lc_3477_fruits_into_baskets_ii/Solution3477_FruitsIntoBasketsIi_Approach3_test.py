import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3477_fruits_into_baskets_ii/python'))

import pytest

from Solution3477_FruitsIntoBasketsIi_Approach3 import Solution3477_FruitsIntoBasketsIi_Approach3


def test_example1():
    assert Solution3477_FruitsIntoBasketsIi_Approach3().numOfUnplacedFruits([4, 2, 5], [3, 5, 4]) == 1


def test_example2():
    assert Solution3477_FruitsIntoBasketsIi_Approach3().numOfUnplacedFruits([3, 6, 1], [6, 4, 7]) == 0
