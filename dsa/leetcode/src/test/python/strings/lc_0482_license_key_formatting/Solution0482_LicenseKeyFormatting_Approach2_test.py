import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0482_license_key_formatting/python'))

import pytest

from Solution0482_LicenseKeyFormatting_Approach2 import Solution0482_LicenseKeyFormatting_Approach2


def test_example1():
    assert Solution0482_LicenseKeyFormatting_Approach2().licenseKeyFormatting('5F3Z-2e-9-w', 4) == '5F3Z-2E9W'


def test_example2():
    assert Solution0482_LicenseKeyFormatting_Approach2().licenseKeyFormatting('2-5g-3-J', 2) == '2-5G-3J'
