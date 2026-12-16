import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2318_number_of_distinct_roll_sequences/python'))

import pytest

from Solution2318_NumberOfDistinctRollSequences_Approach2 import Solution2318_NumberOfDistinctRollSequences_Approach2


def test_example1():
    assert Solution2318_NumberOfDistinctRollSequences_Approach2().distinctSequences(4) == 184


def test_example2():
    assert Solution2318_NumberOfDistinctRollSequences_Approach2().distinctSequences(2) == 22
