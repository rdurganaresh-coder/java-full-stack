import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0567_permutation_in_string/python'))

import pytest

from Solution0567_PermutationInString_Approach3 import Solution0567_PermutationInString_Approach3


def test_example1():
    assert Solution0567_PermutationInString_Approach3().checkInclusion('ab', 'eidbaooo') == True


def test_example2():
    assert Solution0567_PermutationInString_Approach3().checkInclusion('ab', 'eidboaoo') == False
