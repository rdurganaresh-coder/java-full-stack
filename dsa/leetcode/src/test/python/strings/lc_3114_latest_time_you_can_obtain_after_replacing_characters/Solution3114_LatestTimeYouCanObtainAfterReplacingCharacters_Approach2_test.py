import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3114_latest_time_you_can_obtain_after_replacing_characters/python'))

import pytest

from Solution3114_LatestTimeYouCanObtainAfterReplacingCharacters_Approach2 import Solution3114_LatestTimeYouCanObtainAfterReplacingCharacters_Approach2


def test_example1():
    assert Solution3114_LatestTimeYouCanObtainAfterReplacingCharacters_Approach2().findLatestTime('1?:?4') == '11:54'


def test_example2():
    assert Solution3114_LatestTimeYouCanObtainAfterReplacingCharacters_Approach2().findLatestTime('0?:5?') == '09:59'
