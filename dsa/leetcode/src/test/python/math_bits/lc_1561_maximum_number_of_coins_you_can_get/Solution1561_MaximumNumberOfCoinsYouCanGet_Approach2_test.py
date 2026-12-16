import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1561_maximum_number_of_coins_you_can_get/python'))

import pytest

from Solution1561_MaximumNumberOfCoinsYouCanGet_Approach2 import Solution1561_MaximumNumberOfCoinsYouCanGet_Approach2


def test_example1():
    assert Solution1561_MaximumNumberOfCoinsYouCanGet_Approach2().maxCoins([2, 4, 1, 2, 7, 8]) == 9


def test_example2():
    assert Solution1561_MaximumNumberOfCoinsYouCanGet_Approach2().maxCoins([2, 4, 5]) == 4


def test_example3():
    assert Solution1561_MaximumNumberOfCoinsYouCanGet_Approach2().maxCoins([9, 8, 7, 6, 5, 1, 2, 3, 4]) == 18
