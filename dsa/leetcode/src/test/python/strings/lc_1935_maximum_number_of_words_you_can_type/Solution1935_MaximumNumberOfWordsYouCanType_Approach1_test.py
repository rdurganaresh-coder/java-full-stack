import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1935_maximum_number_of_words_you_can_type/python'))

import pytest

from Solution1935_MaximumNumberOfWordsYouCanType_Approach1 import Solution1935_MaximumNumberOfWordsYouCanType_Approach1


def test_example1():
    assert Solution1935_MaximumNumberOfWordsYouCanType_Approach1().canBeTypedWords('hello world', 'ad') == 1


def test_example2():
    assert Solution1935_MaximumNumberOfWordsYouCanType_Approach1().canBeTypedWords('leet code', 'lt') == 1


def test_example3():
    assert Solution1935_MaximumNumberOfWordsYouCanType_Approach1().canBeTypedWords('leet code', 'e') == 0
