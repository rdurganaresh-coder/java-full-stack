import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2242_maximum_score_of_a_node_sequence/python'))

import pytest

from Solution2242_MaximumScoreOfANodeSequence_Approach2 import Solution2242_MaximumScoreOfANodeSequence_Approach2


def test_example1():
    assert Solution2242_MaximumScoreOfANodeSequence_Approach2().maximumScore([5, 2, 9, 8, 4], [[0, 1], [1, 2], [2, 3], [0, 2], [1, 3], [2, 4]]) == 24


def test_example2():
    assert Solution2242_MaximumScoreOfANodeSequence_Approach2().maximumScore([9, 20, 6, 4, 11, 12], [[0, 3], [5, 3], [2, 4], [1, 3]]) == -1
