import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_3081_replace_question_marks_in_string_to_minimize_its_value/python'))

import pytest

from Solution3081_ReplaceQuestionMarksInStringToMinimizeItsValue import Solution3081_ReplaceQuestionMarksInStringToMinimizeItsValue


def test_example1():
    assert Solution3081_ReplaceQuestionMarksInStringToMinimizeItsValue().minimizeStringValue('???') == 'abc'


def test_example2():
    assert Solution3081_ReplaceQuestionMarksInStringToMinimizeItsValue().minimizeStringValue('a?a?') == 'abac'
