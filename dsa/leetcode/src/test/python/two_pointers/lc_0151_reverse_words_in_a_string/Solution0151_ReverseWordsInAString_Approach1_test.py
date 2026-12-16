import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0151_reverse_words_in_a_string/python'))

import pytest

from Solution0151_ReverseWordsInAString_Approach1 import Solution0151_ReverseWordsInAString_Approach1


def test_example1():
    assert Solution0151_ReverseWordsInAString_Approach1().reverseWords('the sky is blue') == 'blue is sky the'


def test_example2():
    assert Solution0151_ReverseWordsInAString_Approach1().reverseWords('  hello world  ') == 'world hello'


def test_example3():
    assert Solution0151_ReverseWordsInAString_Approach1().reverseWords('a good   example') == 'example good a'
