import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3272_find_the_count_of_good_integers/python'))

import pytest

from Solution3272_FindTheCountOfGoodIntegers_Approach1 import Solution3272_FindTheCountOfGoodIntegers_Approach1


def test_example1():
    assert Solution3272_FindTheCountOfGoodIntegers_Approach1().countGoodIntegers(3, 5) == 27


def test_example2():
    assert Solution3272_FindTheCountOfGoodIntegers_Approach1().countGoodIntegers(1, 4) == 2


def test_example3():
    assert Solution3272_FindTheCountOfGoodIntegers_Approach1().countGoodIntegers(5, 6) == 2468
