import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2486_append_characters_to_string_to_make_subsequence/python'))

import pytest

from Solution2486_AppendCharactersToStringToMakeSubsequence import Solution2486_AppendCharactersToStringToMakeSubsequence


def test_example1():
    assert Solution2486_AppendCharactersToStringToMakeSubsequence().appendCharacters('coaching', 'coding') == 4


def test_example2():
    assert Solution2486_AppendCharactersToStringToMakeSubsequence().appendCharacters('abcde', 'a') == 0


def test_example3():
    assert Solution2486_AppendCharactersToStringToMakeSubsequence().appendCharacters('z', 'abcde') == 5
