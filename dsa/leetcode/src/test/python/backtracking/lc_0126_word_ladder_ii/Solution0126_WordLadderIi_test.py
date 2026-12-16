import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_0126_word_ladder_ii/python'))

import pytest

from Solution0126_WordLadderIi import Solution0126_WordLadderIi


def test_example1():
    assert Solution0126_WordLadderIi().findLadders('hit', 'cog', ['hot', 'dot', 'dog', 'lot', 'log', 'cog']) == [['hit', 'hot', 'dot', 'dog', 'cog'], ['hit', 'hot', 'lot', 'log', 'cog']]


def test_example2():
    assert Solution0126_WordLadderIi().findLadders('hit', 'cog', ['hot', 'dot', 'dog', 'lot', 'log']) == []
