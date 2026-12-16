import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3474_lexicographically_smallest_generated_string/python'))

import pytest

from Solution3474_LexicographicallySmallestGeneratedString_Approach1 import Solution3474_LexicographicallySmallestGeneratedString_Approach1


def test_example1():
    assert Solution3474_LexicographicallySmallestGeneratedString_Approach1().generateString('TFTF', 'ab') == 'ababa'


def test_example2():
    assert Solution3474_LexicographicallySmallestGeneratedString_Approach1().generateString('TFTF', 'abc') == ''


def test_example3():
    assert Solution3474_LexicographicallySmallestGeneratedString_Approach1().generateString('F', 'd') == 'a'
