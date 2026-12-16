import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3407_substring_matching_pattern/python'))

import pytest

from Solution3407_SubstringMatchingPattern_Approach2 import Solution3407_SubstringMatchingPattern_Approach2


def test_example1():
    assert Solution3407_SubstringMatchingPattern_Approach2().hasMatch('leetcode', 'ee*e') == True


def test_example2():
    assert Solution3407_SubstringMatchingPattern_Approach2().hasMatch('car', 'c*v') == False


def test_example3():
    assert Solution3407_SubstringMatchingPattern_Approach2().hasMatch('luck', 'u*') == True
