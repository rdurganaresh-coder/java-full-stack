import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_1455_check_if_a_word_occurs_as_a_prefix_of_any_word_in_a_sentence/python'))

import pytest

from Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach2 import Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach2


def test_example1():
    assert Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach2().isPrefixOfWord('i love eating burger', 'burg') == 4


def test_example2():
    assert Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach2().isPrefixOfWord('this problem is an easy problem', 'pro') == 2


def test_example3():
    assert Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach2().isPrefixOfWord('i am tired', 'you') == -1
