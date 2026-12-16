import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_0017_letter_combinations_of_a_phone_number/python'))

import pytest

from Solution0017_LetterCombinationsOfAPhoneNumber_Approach1 import Solution0017_LetterCombinationsOfAPhoneNumber_Approach1


def test_example1():
    assert sorted(map(repr, Solution0017_LetterCombinationsOfAPhoneNumber_Approach1().letterCombinations('23'))) == sorted(map(repr, ['ad', 'ae', 'af', 'bd', 'be', 'bf', 'cd', 'ce', 'cf']))


def test_example2():
    assert sorted(map(repr, Solution0017_LetterCombinationsOfAPhoneNumber_Approach1().letterCombinations('2'))) == sorted(map(repr, ['a', 'b', 'c']))
