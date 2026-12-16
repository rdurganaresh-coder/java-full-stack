import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_2281_sum_of_total_strength_of_wizards/python'))

import pytest

from Solution2281_SumOfTotalStrengthOfWizards import Solution2281_SumOfTotalStrengthOfWizards


def test_example1():
    assert Solution2281_SumOfTotalStrengthOfWizards().totalStrength([1, 3, 1, 2]) == 44


def test_example2():
    assert Solution2281_SumOfTotalStrengthOfWizards().totalStrength([5, 4, 6]) == 213
