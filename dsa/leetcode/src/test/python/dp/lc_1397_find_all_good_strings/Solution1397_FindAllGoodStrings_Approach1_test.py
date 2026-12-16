import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1397_find_all_good_strings/python'))

import pytest

from Solution1397_FindAllGoodStrings_Approach1 import Solution1397_FindAllGoodStrings_Approach1


def test_example1():
    assert Solution1397_FindAllGoodStrings_Approach1().findGoodStrings(2, 'aa', 'da', 'b') == 51


def test_example2():
    assert Solution1397_FindAllGoodStrings_Approach1().findGoodStrings(8, 'leetcode', 'leetgoes', 'leet') == 0


def test_example3():
    assert Solution1397_FindAllGoodStrings_Approach1().findGoodStrings(2, 'gx', 'gz', 'x') == 2
