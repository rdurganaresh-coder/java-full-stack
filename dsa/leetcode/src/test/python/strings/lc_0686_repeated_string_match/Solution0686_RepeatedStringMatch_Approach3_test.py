import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0686_repeated_string_match/python'))

import pytest

from Solution0686_RepeatedStringMatch_Approach3 import Solution0686_RepeatedStringMatch_Approach3


def test_example1():
    assert Solution0686_RepeatedStringMatch_Approach3().repeatedStringMatch('abcd', 'cdabcdab') == 3


def test_example2():
    assert Solution0686_RepeatedStringMatch_Approach3().repeatedStringMatch('a', 'aa') == 2
