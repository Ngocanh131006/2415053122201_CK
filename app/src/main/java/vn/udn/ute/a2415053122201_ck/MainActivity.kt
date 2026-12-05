package vn.udn.ute.a2415053122201_ck

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    private lateinit var edtMaQuay: EditText
    private lateinit var edtHoTen: EditText
    private lateinit var edtSoLuot: EditText
    private lateinit var btnThem: Button
    private lateinit var txtDangChon: TextView
    private lateinit var rvThe: RecyclerView
    private val dsThe = mutableListOf<TheLuot>()
    private lateinit var adapter: TheLuotAdapter
    private var soThuTu = 0
    private var maDangChon: String? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        edtMaQuay = findViewById(R.id.edtMaQuay)
        edtHoTen = findViewById(R.id.edtHoTen)
        edtSoLuot = findViewById(R.id.edtSoLuot)
        btnThem = findViewById(R.id.btnThem)
        txtDangChon = findViewById(R.id.txtDangChon)
        rvThe = findViewById(R.id.rvThe)
        adapter = TheLuotAdapter(dsThe) { maThe ->
            xuLyChonThe(maThe)
        }
        rvThe.layoutManager = LinearLayoutManager(this)
        rvThe.adapter = adapter

        btnThem.setOnClickListener {
            themThe_2201()
        }
    }

    private fun themThe_2201() {
        val ten = edtHoTen.text.toString().chuanHoaTen_2201()
        val soLuotStr = edtSoLuot.text.toString().trim()
        val soLuot = soLuotStr.toIntOrNull()
        var hopLe = true
        if (ten.length !in 2..40) {
            edtHoTen.error = "Tên phải từ 2 đến 40 ký tự"
            hopLe = false
        } else {
            edtHoTen.error = null
        }
        if (soLuot == null || soLuot !in 1..9) {
            edtSoLuot.error = "Lượt gốc phải là số nguyên từ 1 đến 9"
            hopLe = false
        } else {
            edtSoLuot.error = null
        }
        if (!hopLe) return

        soThuTu++
        val ma = QuyTacThe_2201.taoMaThe_2201(soThuTu)
        val vietTat = ten.vietTatTen_2201()
        val nhom = QuyTacThe_2201.phanLoai_2201(soLuot!!)
        val theMoi = TheLuot(
            maThe_2201 = ma,
            hoTen_2201 = ten,
            soLuot_2201 = soLuot,
            tenVietTat_2201 = vietTat,
            nhomLuot_2201 = nhom
        )
        dsThe.add(theMoi)
        adapter.notifyItemInserted(dsThe.size - 1)

        edtHoTen.text.clear()
        edtSoLuot.text.clear()
        edtHoTen.error = null
        edtSoLuot.error = null
    }
    private fun xuLyChonThe(maThe: String) {
        val the = dsThe.find { it.maThe_2201 == maThe } ?: return
        maDangChon = the.maThe_2201
        txtDangChon.text = "Đang chọn: ${the.maThe_2201} - ${the.hoTen_2201} (${the.soLuot_2201} lượt)"
        val noiDung = """
            Mã thẻ: ${the.maThe_2201}
            Họ tên: ${the.hoTen_2201}
            Lượt gốc: ${the.soLuot_2201}
            Tên viết tắt: ${the.tenVietTat_2201}
            Nhóm phân loại: ${the.nhomLuot_2201}
        """.trimIndent()
        AlertDialog.Builder(this)
            .setTitle("Chi tiết thẻ ${the.maThe_2201}")
            .setMessage(noiDung)
            .setPositiveButton("Đóng", null)
            .show()
    }


}