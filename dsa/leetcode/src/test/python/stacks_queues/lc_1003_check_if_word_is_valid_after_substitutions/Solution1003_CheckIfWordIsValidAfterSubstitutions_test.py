import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_1003_check_if_word_is_valid_after_substitutions/python'))

import pytest

from Solution1003_CheckIfWordIsValidAfterSubstitutions import Solution1003_CheckIfWordIsValidAfterSubstitutions


def test_example1():
    assert Solution1003_CheckIfWordIsValidAfterSubstitutions().isValid('aabcbc') == True


def test_example2():
    assert Solution1003_CheckIfWordIsValidAfterSubstitutions().isValid('abcabcababcc') == True


def test_example3():
    assert Solution1003_CheckIfWordIsValidAfterSubstitutions().isValid('abccba') == False
