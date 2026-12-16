import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0557_reverse_words_in_a_string_iii/python'))

import pytest

from Solution0557_ReverseWordsInAStringIii_Approach1 import Solution0557_ReverseWordsInAStringIii_Approach1


def test_example1():
    assert Solution0557_ReverseWordsInAStringIii_Approach1().reverseWords("Let's take LeetCode contest") == "s'teL ekat edoCteeL tsetnoc"


def test_example2():
    assert Solution0557_ReverseWordsInAStringIii_Approach1().reverseWords('Mr Ding') == 'rM gniD'
