import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1888_minimum_number_of_flips_to_make_the_binary_string_alternating/python'))

import pytest

from Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach3 import Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach3


def test_example1():
    assert Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach3().minFlips('111000') == 2


def test_example2():
    assert Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach3().minFlips('010') == 0


def test_example3():
    assert Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach3().minFlips('1110') == 1
