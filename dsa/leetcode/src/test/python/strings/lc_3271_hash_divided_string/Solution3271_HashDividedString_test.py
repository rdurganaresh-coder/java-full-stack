import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3271_hash_divided_string/python'))

import pytest

from Solution3271_HashDividedString import Solution3271_HashDividedString


def test_example1():
    assert Solution3271_HashDividedString().stringHash('abcd', 2) == 'bf'


def test_example2():
    assert Solution3271_HashDividedString().stringHash('mxz', 3) == 'i'
