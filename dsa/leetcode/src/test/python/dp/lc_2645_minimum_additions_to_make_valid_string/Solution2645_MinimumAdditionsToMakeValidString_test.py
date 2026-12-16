import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2645_minimum_additions_to_make_valid_string/python'))

import pytest

from Solution2645_MinimumAdditionsToMakeValidString import Solution2645_MinimumAdditionsToMakeValidString


def test_example1():
    assert Solution2645_MinimumAdditionsToMakeValidString().addMinimum('b') == 2


def test_example2():
    assert Solution2645_MinimumAdditionsToMakeValidString().addMinimum('aaa') == 6


def test_example3():
    assert Solution2645_MinimumAdditionsToMakeValidString().addMinimum('abc') == 0
