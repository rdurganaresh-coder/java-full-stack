import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0459_repeated_substring_pattern/python'))

import pytest

from Solution0459_RepeatedSubstringPattern_Approach2 import Solution0459_RepeatedSubstringPattern_Approach2


def test_example1():
    assert Solution0459_RepeatedSubstringPattern_Approach2().repeatedSubstringPattern('abab') == True


def test_example2():
    assert Solution0459_RepeatedSubstringPattern_Approach2().repeatedSubstringPattern('aba') == False


def test_example3():
    assert Solution0459_RepeatedSubstringPattern_Approach2().repeatedSubstringPattern('abcabcabcabc') == True
