package rb.devspace.avani

import androidx.annotation.Keep

@Keep
data class EnquiryData(
    val id: String = "",
    val name: String = "",
    val location: String = "",
    val measurement: String = "",
    val contact: String = "",
    val timestamp: com.google.firebase.Timestamp? = null,

    )
