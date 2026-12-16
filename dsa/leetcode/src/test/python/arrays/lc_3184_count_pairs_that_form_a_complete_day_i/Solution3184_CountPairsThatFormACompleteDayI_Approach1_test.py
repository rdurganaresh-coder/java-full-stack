import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3184_count_pairs_that_form_a_complete_day_i/python'))

import pytest

from Solution3184_CountPairsThatFormACompleteDayI_Approach1 import Solution3184_CountPairsThatFormACompleteDayI_Approach1


def test_example1():
    assert Solution3184_CountPairsThatFormACompleteDayI_Approach1().countCompleteDayPairs([12, 12, 30, 24, 24]) == 2


def test_example2():
    assert Solution3184_CountPairsThatFormACompleteDayI_Approach1().countCompleteDayPairs([72, 48, 24, 3]) == 3
