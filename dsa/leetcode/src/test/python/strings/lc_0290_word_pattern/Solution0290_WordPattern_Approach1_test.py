import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0290_word_pattern/python'))

import pytest

from Solution0290_WordPattern_Approach1 import Solution0290_WordPattern_Approach1


def test_example1():
    assert Solution0290_WordPattern_Approach1().wordPattern('abba', 'dog cat cat dog') == True


def test_example2():
    assert Solution0290_WordPattern_Approach1().wordPattern('abba', 'dog cat cat fish') == False


def test_example3():
    assert Solution0290_WordPattern_Approach1().wordPattern('aaaa', 'dog cat cat dog') == False
