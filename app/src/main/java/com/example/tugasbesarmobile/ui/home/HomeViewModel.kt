package com.example.tugasbesarmobile.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class HomeViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        startClock()
        loadInitialData()
    }

    private fun startClock() {
        viewModelScope.launch {
            val idLocale = Locale.forLanguageTag("id-ID")
            val timeFormat = SimpleDateFormat("HH:mm:ss 'WIB'", idLocale)
            val dateFormat = SimpleDateFormat("EEEE, dd MMMM yyyy", idLocale)
            
            while (true) {
                val now = Date()
                val formattedTime = timeFormat.format(now)
                val formattedDate = dateFormat.format(now)
                
                _uiState.update { currentState ->
                    currentState.copy(
                        currentTimeString = formattedTime,
                        currentDateString = formattedDate
                    )
                }
                delay(1000)
            }
        }
    }

    private fun loadInitialData() {
        val initialLogs = listOf(
            ActivityLog(
                id = "1",
                title = "Presensi MasukKemarin",
                time = "Kemarin, 07:55 WIB",
                status = "Tepat Waktu",
                location = "Kantor Pusat Sudirman",
                isCheckIn = true
            ),
            ActivityLog(
                id = "2",
                title = "Presensi Pulang Kemarin",
                time = "Kemarin, 17:05 WIB",
                status = "Selesai Shift",
                location = "Kantor Pusat Sudirman",
                isCheckIn = false
            )
        )
        
        _uiState.update { 
            it.copy(
                activityLogs = initialLogs,
                attendanceRecord = AttendanceRecord(
                    date = SimpleDateFormat("dd MMMM yyyy", Locale.forLanguageTag("id-ID")).format(Date())
                )
            )
        }
    }

    fun onWorkTypeChanged(newWorkType: WorkType) {
        _uiState.update { currentState ->
            val updatedRecord = currentState.attendanceRecord.copy(workType = newWorkType)
            val updatedShiftInfo = currentState.shiftInfo.copy(
                officeName = if (newWorkType == WorkType.WFO) "Kantor Pusat Sudirman" else "Lokasi Rumah (WFH)",
                radiusStatus = if (newWorkType == WorkType.WFO) "Dalam Radius (25m)" else "Mode WFH Aktif"
            )
            currentState.copy(
                attendanceRecord = updatedRecord,
                shiftInfo = updatedShiftInfo
            )
        }
    }

    fun handleAttendanceAction() {
        val idLocale = Locale.forLanguageTag("id-ID")
        val currentRecord = _uiState.value.attendanceRecord
        val timeNow = SimpleDateFormat("HH:mm 'WIB'", idLocale).format(Date())
        val locationNow = if (currentRecord.workType == WorkType.WFO) "Kantor Pusat Sudirman, Jakarta" else "Rumah (WFH - GPS Verified)"

        if (!currentRecord.isCheckInCompleted) {
            // Check In logic
            val isLate = false // Mock determination
            val newStatus = if (isLate) AttendanceStatus.TERLAMBAT else AttendanceStatus.TEPAT_WAKTU
            
            val updatedRecord = currentRecord.copy(
                checkInTime = timeNow,
                checkInLocation = locationNow,
                checkInStatus = newStatus,
                isCheckInCompleted = true
            )
            
            val newLog = ActivityLog(
                id = System.currentTimeMillis().toString(),
                title = "Presensi Masuk",
                time = "Hari Ini, $timeNow",
                status = newStatus.label,
                location = locationNow,
                isCheckIn = true
            )
            
            val updatedSummary = _uiState.value.monthlySummary.copy(
                hadirCount = _uiState.value.monthlySummary.hadirCount + 1
            )
            
            _uiState.update { 
                it.copy(
                    attendanceRecord = updatedRecord,
                    monthlySummary = updatedSummary,
                    activityLogs = listOf(newLog) + it.activityLogs,
                    showCheckInSuccessDialog = true,
                    dialogMessage = "Berhasil Presensi Masuk pada pukul $timeNow"
                )
            }
        } else if (!currentRecord.isCheckOutCompleted) {
            // Check Out logic
            val updatedRecord = currentRecord.copy(
                checkOutTime = timeNow,
                checkOutLocation = locationNow,
                isCheckOutCompleted = true
            )
            
            val newLog = ActivityLog(
                id = System.currentTimeMillis().toString(),
                title = "Presensi Pulang",
                time = "Hari Ini, $timeNow",
                status = "Selesai Shift",
                location = locationNow,
                isCheckIn = false
            )
            
            _uiState.update { 
                it.copy(
                    attendanceRecord = updatedRecord,
                    activityLogs = listOf(newLog) + it.activityLogs,
                    showCheckInSuccessDialog = true,
                    dialogMessage = "Berhasil Presensi Pulang pada pukul $timeNow. Terima kasih atas kerja keras Anda!"
                )
            }
        }
    }

    fun dismissDialog() {
        _uiState.update { it.copy(showCheckInSuccessDialog = false, dialogMessage = "") }
    }

    fun onTabSelected(index: Int) {
        _uiState.update { it.copy(selectedTab = index) }
    }
}
