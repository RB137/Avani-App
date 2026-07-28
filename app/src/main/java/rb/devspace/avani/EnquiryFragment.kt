package rb.devspace.avani

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import rb.devspace.avani.adapter.EnquiryAdapter

class EnquiryFragment : Fragment() {
    private lateinit var enquiryRecyclerView: RecyclerView
    private lateinit var enquiryAdapter: EnquiryAdapter
    private val firestore = FirebaseFirestore.getInstance()
    private var listenerRegistration: ListenerRegistration? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_enquiry, container, false)
        enquiryRecyclerView = view.findViewById(R.id.rvEnquiryList)

        enquiryAdapter = EnquiryAdapter(emptyList())
        enquiryRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        enquiryRecyclerView.adapter = enquiryAdapter

        fetchEnquiryData()
        return view
    }

    private fun fetchEnquiryData() {
        listenerRegistration = firestore.collection("enquiries")
            .orderBy("timestamp", com.google.firebase.firestore.Query.Direction.DESCENDING)
            .addSnapshotListener { snapshots, e ->
                if (e != null) {
                    Log.e("EnquiryFragment", "Error fetching enquiries data", e)
                    return@addSnapshotListener
                }

                val enquiryList = mutableListOf<EnquiryData>()
                for (document in snapshots!!) {
                    val enquiry = document.toObject(EnquiryData::class.java)
                    enquiryList.add(enquiry)
                }
                enquiryAdapter.updateList(enquiryList)
            }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        listenerRegistration?.remove()
    }
}
