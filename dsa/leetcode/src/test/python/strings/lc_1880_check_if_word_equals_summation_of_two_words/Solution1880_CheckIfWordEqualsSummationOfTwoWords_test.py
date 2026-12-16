import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1880_check_if_word_equals_summation_of_two_words/python'))

import pytest

from Solution1880_CheckIfWordEqualsSummationOfTwoWords import Solution1880_CheckIfWordEqualsSummationOfTwoWords


def test_example1():
    assert Solution1880_CheckIfWordEqualsSummationOfTwoWords().isSumEqual('acb', 'cba', 'cdb') == True


def test_example2():
    assert Solution1880_CheckIfWordEqualsSummationOfTwoWords().isSumEqual('aaa', 'a', 'aab') == False


def test_example3():
    assert Solution1880_CheckIfWordEqualsSummationOfTwoWords().isSumEqual('aaa', 'a', 'aaaa') == True
