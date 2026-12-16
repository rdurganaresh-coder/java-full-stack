import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2937_make_three_strings_equal/python'))

import pytest

from Solution2937_MakeThreeStringsEqual import Solution2937_MakeThreeStringsEqual


def test_example1():
    assert Solution2937_MakeThreeStringsEqual().findMinimumOperations('abc', 'abb', 'ab') == 2


def test_example2():
    assert Solution2937_MakeThreeStringsEqual().findMinimumOperations('dac', 'bac', 'cac') == -1
