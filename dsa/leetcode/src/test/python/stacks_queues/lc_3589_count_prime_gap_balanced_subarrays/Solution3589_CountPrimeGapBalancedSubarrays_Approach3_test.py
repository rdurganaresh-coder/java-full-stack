import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_3589_count_prime_gap_balanced_subarrays/python'))

import pytest

from Solution3589_CountPrimeGapBalancedSubarrays_Approach3 import Solution3589_CountPrimeGapBalancedSubarrays_Approach3


def test_example1():
    assert Solution3589_CountPrimeGapBalancedSubarrays_Approach3().primeSubarray([1, 2, 3], 1) == 2


def test_example2():
    assert Solution3589_CountPrimeGapBalancedSubarrays_Approach3().primeSubarray([2, 3, 5, 7], 3) == 4
