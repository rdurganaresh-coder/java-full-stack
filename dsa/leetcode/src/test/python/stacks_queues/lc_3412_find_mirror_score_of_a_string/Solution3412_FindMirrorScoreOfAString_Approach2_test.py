import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_3412_find_mirror_score_of_a_string/python'))

import pytest

from Solution3412_FindMirrorScoreOfAString_Approach2 import Solution3412_FindMirrorScoreOfAString_Approach2


def test_example1():
    assert Solution3412_FindMirrorScoreOfAString_Approach2().calculateScore('aczzx') == 5


def test_example2():
    assert Solution3412_FindMirrorScoreOfAString_Approach2().calculateScore('abcdef') == 0
