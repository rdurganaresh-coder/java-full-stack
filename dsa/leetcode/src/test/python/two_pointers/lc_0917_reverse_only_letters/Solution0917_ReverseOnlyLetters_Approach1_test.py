import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0917_reverse_only_letters/python'))

import pytest

from Solution0917_ReverseOnlyLetters_Approach1 import Solution0917_ReverseOnlyLetters_Approach1


def test_example1():
    assert Solution0917_ReverseOnlyLetters_Approach1().reverseOnlyLetters('ab-cd') == 'dc-ba'


def test_example2():
    assert Solution0917_ReverseOnlyLetters_Approach1().reverseOnlyLetters('a-bC-dEf-ghIj') == 'j-Ih-gfE-dCba'


def test_example3():
    assert Solution0917_ReverseOnlyLetters_Approach1().reverseOnlyLetters('Test1ng-Leet=code-Q!') == 'Qedo1ct-eeLg=ntse-T!'
