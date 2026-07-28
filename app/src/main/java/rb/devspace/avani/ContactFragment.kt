package rb.devspace.avani

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.firebase.firestore.FirebaseFirestore

class ContactFragment : Fragment() {

    private lateinit var firestore: FirebaseFirestore

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_contact, container, false)

        // Initialize Firestore
        firestore = FirebaseFirestore.getInstance()

        val etName = view.findViewById<EditText>(R.id.etName)
        val etLocation = view.findViewById<EditText>(R.id.etLocation)
        val etMeasurement = view.findViewById<EditText>(R.id.etMeasurement)
        val etContact = view.findViewById<EditText>(R.id.etContact)
        val btnSubmit = view.findViewById<Button>(R.id.btnSubmit)

        btnSubmit.setOnClickListener {
            val name = etName.text.toString().trim()
            val location = etLocation.text.toString().trim()
            val measurement = etMeasurement.text.toString().trim()
            val contact = etContact.text.toString().trim()
            val timestamp = com.google.firebase.Timestamp.now()

            if (name.isEmpty() || location.isEmpty() || measurement.isEmpty()) {
                Toast.makeText(requireContext(), "All fields are required!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Create an enquiry object
            val enquiry = hashMapOf(
                "name" to name,
                "location" to location,
                "measurement" to measurement,
                "contact" to contact,
                "timestamp" to timestamp
            )

            // Store data in Firestore
            firestore.collection("enquiries")
                .add(enquiry)
                .addOnSuccessListener {
                    Toast.makeText(requireContext(), "Enquiry submitted successfully!", Toast.LENGTH_SHORT).show()
                    etName.text.clear()
                    etLocation.text.clear()
                    etMeasurement.text.clear()
                    etContact.text.clear()
                }
                .addOnFailureListener { e ->
                    Toast.makeText(requireContext(), "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                }
        }

        return view
    }
}
