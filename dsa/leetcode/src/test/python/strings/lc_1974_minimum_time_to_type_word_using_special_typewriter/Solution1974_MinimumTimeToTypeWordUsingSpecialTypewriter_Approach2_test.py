import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1974_minimum_time_to_type_word_using_special_typewriter/python'))

import pytest

from Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach2 import Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach2


def test_example1():
    assert Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach2().minTimeToType('abc') == 5


def test_example2():
    assert Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach2().minTimeToType('bza') == 7


def test_example3():
    assert Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach2().minTimeToType('zjpc') == 34
