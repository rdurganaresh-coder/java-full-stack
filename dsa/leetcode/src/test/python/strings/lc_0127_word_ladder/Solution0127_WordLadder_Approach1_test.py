import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0127_word_ladder/python'))

import pytest

from Solution0127_WordLadder_Approach1 import Solution0127_WordLadder_Approach1


def test_example1():
    assert Solution0127_WordLadder_Approach1().ladderLength('hit', 'cog', ['hot', 'dot', 'dog', 'lot', 'log', 'cog']) == 5


def test_example2():
    assert Solution0127_WordLadder_Approach1().ladderLength('hit', 'cog', ['hot', 'dot', 'dog', 'lot', 'log']) == 0
