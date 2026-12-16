import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_2818_apply_operations_to_maximize_score/python'))

import pytest

from Solution2818_ApplyOperationsToMaximizeScore_Approach3 import Solution2818_ApplyOperationsToMaximizeScore_Approach3


def test_example1():
    assert Solution2818_ApplyOperationsToMaximizeScore_Approach3().maximumScore([8, 3, 9, 3, 8], 2) == 81


def test_example2():
    assert Solution2818_ApplyOperationsToMaximizeScore_Approach3().maximumScore([19, 12, 14, 6, 10, 18], 3) == 4788
