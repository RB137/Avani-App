package rb.devspace.avani

import android.graphics.BitmapFactory
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import android.widget.ImageView
import android.widget.TextView
import java.io.File


class ReportFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_report, container, false)

        // Load 3D image
        val imageView = view.findViewById<ImageView>(R.id.iv_3d_image)
        val imagePath = requireContext().filesDir.absolutePath + "/ic_3dmodel.png"
        val imageFile = File(imagePath)
        if (imageFile.exists()) {
            val bitmap = BitmapFactory.decodeFile(imageFile.absolutePath)
            imageView.setImageBitmap(bitmap)
        } else {
            imageView.setImageResource(R.drawable.ic_3dmodel) // Use a placeholder if not found
        }

        // Load summary text
        val summaryTextView = view.findViewById<TextView>(R.id.tv_summary)
        summaryTextView.text = "The site analysis shows 32% of the area is ideal for tree plantations, improving air quality and reducing heat by 2.8°C. 28% is suitable for sustainable construction, while 19% faces flood risks, requiring better drainage. 15% of underutilized land is recommended for green infrastructure to enhance sustainability."

        return view
    }
}

