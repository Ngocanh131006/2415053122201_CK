package vn.udn.ute.a2415053122201_ck
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
class TheLuotAdapter (
    private val dsThe: List<TheLuot>,

    private val onChonThe: (String) -> Unit
) : RecyclerView.Adapter<TheLuotAdapter.TheViewHolder>() {
    class TheViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtDongChinh: TextView = itemView.findViewById(R.id.txtDongChinh)
        val txtDongPhu: TextView = itemView.findViewById(R.id.txtDongPhu)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TheViewHolder {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_the, parent, false)
        return TheViewHolder(v)
    }
    override fun onBindViewHolder(holder: TheViewHolder, position: Int) {
        val the = dsThe[position]
        holder.txtDongChinh.text = "${the.maThe_2201} - ${the.hoTen_2201} | Gốc: ${the.soLuot_2201} | Hiện có: ${the.soHienCo_2201}"
        holder.txtDongPhu.text = "VT: ${the.tenVietTat_2201} | ${the.nhomLuot_2201} | Giảm: ${the.daGiam_2201} | Nhận: ${the.daNhan_2201} | GC: ${the.ghiChuMoiNhat_2201}"
        holder.itemView.setOnClickListener {
            onChonThe(the.maThe_2201)
        }
    }
    override fun getItemCount(): Int = dsThe.size
}
