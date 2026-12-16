import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3137_minimum_number_of_operations_to_make_word_k_periodic/python'))

import pytest

from Solution3137_MinimumNumberOfOperationsToMakeWordKPeriodic import Solution3137_MinimumNumberOfOperationsToMakeWordKPeriodic


def test_example1():
    assert Solution3137_MinimumNumberOfOperationsToMakeWordKPeriodic().minimumOperationsToMakeKPeriodic('leetcodeleet', 4) == 1


def test_example2():
    assert Solution3137_MinimumNumberOfOperationsToMakeWordKPeriodic().minimumOperationsToMakeKPeriodic('leetcoleet', 2) == 3
