package vn.udn.ute.a2415053122201_ck

data class TheLuot (
    val maThe_2201: String,
    val hoTen_2201: String,
    val soLuot_2201: Int,
    val tenVietTat_2201: String,
    val nhomLuot_2201: String,
    var soHienCo_2201: Int = soLuot_2201,
    var daGiam_2201: Int = 0,
    var daNhan_2201: Int = 0,
    var soGiaoDichDi_2201: Int = 0,
    var ghiChuMoiNhat_2201: String = ""
)
fun String.chuanHoaTen_2201(): String {
    return this.trim()
}
fun String.vietTatTen_2201(): String {
    val sach = this.trim()
    if (sach.isEmpty()) return ""
    return sach.split(Regex("\\s+"))
        .map { it.first().uppercaseChar() }
        .joinToString("")
}
object QuyTacThe_2201 {
    fun taoMaThe_2201(soThuTu: Int): String {
        return "T$soThuTu"
    }
    fun phanLoai_2201(soLuot: Int): String {
        return when (soLuot) {
            in 1..3 -> "Ít lượt"
            in 4..6 -> "Vừa lượt"
            in 7..9 -> "Nhiều lượt"
            else -> "Không hợp lệ"
        }
    }
}

