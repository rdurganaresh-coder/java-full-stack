import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0377_combination_sum_iv/python'))

import pytest

from Solution0377_CombinationSumIv_Approach2 import Solution0377_CombinationSumIv_Approach2


def test_example1():
    assert Solution0377_CombinationSumIv_Approach2().combinationSum4([1, 2, 3], 4) == 7


def test_example2():
    assert Solution0377_CombinationSumIv_Approach2().combinationSum4([9], 3) == 0
