import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3479_fruits_into_baskets_iii/python'))

import pytest

from Solution3479_FruitsIntoBasketsIii_Approach2 import Solution3479_FruitsIntoBasketsIii_Approach2


def test_example1():
    assert Solution3479_FruitsIntoBasketsIii_Approach2().numOfUnplacedFruits([4, 2, 5], [3, 5, 4]) == 1


def test_example2():
    assert Solution3479_FruitsIntoBasketsIii_Approach2().numOfUnplacedFruits([3, 6, 1], [6, 4, 7]) == 0
