import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0483_smallest_good_base/python'))

import pytest

from Solution0483_SmallestGoodBase_Approach1 import Solution0483_SmallestGoodBase_Approach1


def test_example1():
    assert Solution0483_SmallestGoodBase_Approach1().smallestGoodBase('13') == '3'


def test_example2():
    assert Solution0483_SmallestGoodBase_Approach1().smallestGoodBase('4681') == '8'


def test_example3():
    assert Solution0483_SmallestGoodBase_Approach1().smallestGoodBase('1000000000000000000') == '999999999999999999'
