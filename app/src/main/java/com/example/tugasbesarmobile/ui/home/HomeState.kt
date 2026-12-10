package com.example.tugasbesarmobile.ui.home

enum class WorkType(val label: String) {
    WFO("Work From Office"),
    WFH("Work From Home")
}

enum class AttendanceStatus(val label: String) {
    TEPAT_WAKTU("Tepat Waktu"),
    TERLAMBAT("Terlambat"),
    IZIN("Izin / Cuti"),
    ALPA("Alpa"),
    BELUM_PRESENSI("Belum Presensi")
}

data class UserProfile(
    val name: String = "Ahmad Fauzi",
    val employeeId: String = "EMP-2024089",
    val role: String = "Software Engineer",
    val department: String = "IT & Digital Solution",
    val avatarUrl: String? = null
)

data class AttendanceRecord(
    val date: String = "",
    val checkInTime: String? = null,
    val checkInLocation: String? = null,
    val checkInStatus: AttendanceStatus = AttendanceStatus.BELUM_PRESENSI,
    val checkOutTime: String? = null,
    val checkOutLocation: String? = null,
    val isCheckInCompleted: Boolean = false,
    val isCheckOutCompleted: Boolean = false,
    val workType: WorkType = WorkType.WFO
)

data class MonthlySummary(
    val hadirCount: Int = 18,
    val terlambatCount: Int = 1,
    val izinCount: Int = 2,
    val alpaCount: Int = 0,
    val totalHariKerja: Int = 21
)

data class ShiftInfo(
    val shiftName: String = "Shift Pagi (Reguler)",
    val shiftHours: String = "08:00 - 17:00 WIB",
    val officeName: String = "Kantor Pusat Sudirman",
    val isWithinRadius: Boolean = true,
    val distanceMeter: Int = 25,
    val radiusStatus: String = "Dalam Radius (25m)"
)

data class ActivityLog(
    val id: String,
    val title: String,
    val time: String,
    val status: String,
    val location: String,
    val isCheckIn: Boolean
)

data class HomeUiState(
    val isLoading: Boolean = false,
    val userProfile: UserProfile = UserProfile(),
    val attendanceRecord: AttendanceRecord = AttendanceRecord(),
    val monthlySummary: MonthlySummary = MonthlySummary(),
    val shiftInfo: ShiftInfo = ShiftInfo(),
    val activityLogs: List<ActivityLog> = emptyList(),
    val currentTimeString: String = "",
    val currentDateString: String = "",
    val unreadNotificationsCount: Int = 3,
    val showCheckInSuccessDialog: Boolean = false,
    val dialogMessage: String = "",
    val selectedTab: Int = 0
)
