import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1678_goal_parser_interpretation/python'))

import pytest

from Solution1678_GoalParserInterpretation import Solution1678_GoalParserInterpretation


def test_example1():
    assert Solution1678_GoalParserInterpretation().interpret('G()(al)') == 'Goal'


def test_example2():
    assert Solution1678_GoalParserInterpretation().interpret('G()()()()(al)') == 'Gooooal'


def test_example3():
    assert Solution1678_GoalParserInterpretation().interpret('(al)G(al)()()G') == 'alGalooG'
