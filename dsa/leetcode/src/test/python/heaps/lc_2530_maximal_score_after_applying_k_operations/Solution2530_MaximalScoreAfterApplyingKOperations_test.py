import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_2530_maximal_score_after_applying_k_operations/python'))

import pytest

from Solution2530_MaximalScoreAfterApplyingKOperations import Solution2530_MaximalScoreAfterApplyingKOperations


def test_example1():
    assert Solution2530_MaximalScoreAfterApplyingKOperations().maxKelements([10, 10, 10, 10, 10], 5) == 50


def test_example2():
    assert Solution2530_MaximalScoreAfterApplyingKOperations().maxKelements([1, 10, 3, 3, 3], 3) == 17
