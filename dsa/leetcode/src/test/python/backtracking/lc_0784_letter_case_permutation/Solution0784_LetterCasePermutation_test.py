import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_0784_letter_case_permutation/python'))

import pytest

from Solution0784_LetterCasePermutation import Solution0784_LetterCasePermutation


def test_example1():
    assert sorted(map(repr, Solution0784_LetterCasePermutation().letterCasePermutation('a1b2'))) == sorted(map(repr, ['a1b2', 'a1B2', 'A1b2', 'A1B2']))


def test_example2():
    assert sorted(map(repr, Solution0784_LetterCasePermutation().letterCasePermutation('3z4'))) == sorted(map(repr, ['3z4', '3Z4']))
