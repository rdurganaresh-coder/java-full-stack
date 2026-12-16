import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2745_construct_the_longest_new_string/python'))

import pytest

from Solution2745_ConstructTheLongestNewString import Solution2745_ConstructTheLongestNewString


def test_example1():
    assert Solution2745_ConstructTheLongestNewString().longestString(2, 5, 1) == 12


def test_example2():
    assert Solution2745_ConstructTheLongestNewString().longestString(3, 2, 2) == 14
