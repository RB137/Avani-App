package rb.devspace.avani.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import rb.devspace.avani.R
import rb.devspace.avani.EnquiryData

class EnquiryAdapter(private var enquiryList: List<EnquiryData>) :
    RecyclerView.Adapter<EnquiryAdapter.EnquiryViewHolder>() {

    class EnquiryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nameTextView: TextView = itemView.findViewById(R.id.tvName)
        val locationTextView: TextView = itemView.findViewById(R.id.tvLocation)
        val measurementTextView: TextView = itemView.findViewById(R.id.tvMeasurement)
        val contactTextView: TextView = itemView.findViewById(R.id.tvContact)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EnquiryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_enquiry_card, parent, false)
        return EnquiryViewHolder(view)
    }

    override fun onBindViewHolder(holder: EnquiryViewHolder, position: Int) {
        val enquiry = enquiryList[position]
        holder.nameTextView.text = "Name: ${enquiry.name}"
        holder.locationTextView.text = "Location: ${enquiry.location}"
        holder.measurementTextView.text = "Land Holdings: ${enquiry.measurement} (Acres)"
        holder.contactTextView.text = "Contact: +91 ${enquiry.contact}"

    }

    override fun getItemCount(): Int = enquiryList.size

    fun updateList(newList: List<EnquiryData>) {
        enquiryList = newList
        notifyDataSetChanged()
    }
}
