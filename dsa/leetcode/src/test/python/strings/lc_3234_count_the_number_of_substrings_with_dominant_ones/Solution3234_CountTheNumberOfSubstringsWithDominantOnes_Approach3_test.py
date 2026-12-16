import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3234_count_the_number_of_substrings_with_dominant_ones/python'))

import pytest

from Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach3 import Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach3


def test_example1():
    assert Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach3().numberOfSubstrings('00011') == 5


def test_example2():
    assert Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach3().numberOfSubstrings('101101') == 16
