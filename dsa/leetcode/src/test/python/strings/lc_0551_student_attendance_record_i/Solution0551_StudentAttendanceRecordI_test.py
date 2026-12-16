import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0551_student_attendance_record_i/python'))

import pytest

from Solution0551_StudentAttendanceRecordI import Solution0551_StudentAttendanceRecordI


def test_example1():
    assert Solution0551_StudentAttendanceRecordI().checkRecord('PPALLP') == True


def test_example2():
    assert Solution0551_StudentAttendanceRecordI().checkRecord('PPALLL') == False
