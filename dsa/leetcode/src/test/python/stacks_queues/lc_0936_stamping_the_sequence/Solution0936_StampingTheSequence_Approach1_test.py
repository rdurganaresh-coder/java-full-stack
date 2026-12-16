import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0936_stamping_the_sequence/python'))

import pytest

from Solution0936_StampingTheSequence_Approach1 import Solution0936_StampingTheSequence_Approach1


def test_example1():
    assert Solution0936_StampingTheSequence_Approach1().movesToStamp('abc', 'ababc') == [0, 2]


def test_example2():
    assert Solution0936_StampingTheSequence_Approach1().movesToStamp('abca', 'aabcaca') == [3, 0, 1]
