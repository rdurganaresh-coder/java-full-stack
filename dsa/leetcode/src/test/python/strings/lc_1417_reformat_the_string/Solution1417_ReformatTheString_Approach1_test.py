import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1417_reformat_the_string/python'))

import pytest

from Solution1417_ReformatTheString_Approach1 import Solution1417_ReformatTheString_Approach1


def test_example1():
    assert Solution1417_ReformatTheString_Approach1().reformat('a0b1c2') == '0a1b2c'


def test_example2():
    assert Solution1417_ReformatTheString_Approach1().reformat('leetcode') == ''


def test_example3():
    assert Solution1417_ReformatTheString_Approach1().reformat('1229857369') == ''
