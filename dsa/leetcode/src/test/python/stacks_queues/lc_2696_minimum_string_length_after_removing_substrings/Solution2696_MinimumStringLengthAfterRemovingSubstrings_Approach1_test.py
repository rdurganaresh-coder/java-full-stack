import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_2696_minimum_string_length_after_removing_substrings/python'))

import pytest

from Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach1 import Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach1


def test_example1():
    assert Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach1().minLength('ABFCACDB') == 2


def test_example2():
    assert Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach1().minLength('ACBBD') == 5
