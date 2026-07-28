package rb.devspace.avani



import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import rb.devspace.avani.adapter.ProblemAdapter
import rb.devspace.avani.adapter.ProblemItem
import rb.devspace.avani.adapter.TeamAdapter
import rb.devspace.avani.adapter.TeamMember

class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        // Solution RecyclerView (Grid)
        val solutionRecyclerView: RecyclerView = view.findViewById(R.id.problemRecyclerView)
        val solutionList = listOf(
            ProblemItem("Loss Of Green Spaces", "Rapid Urban Expansion Is Reducing Tree Cover And Open Spaces.", R.drawable.ic_pr),
            ProblemItem("Poor Air Quality & Biodiversity Loss", "Rapid Urban Expansion Is Reducing Tree Cover And Open Spaces.", R.drawable.ic_pr),
            ProblemItem("Lack of Data-Driven Insights", "Rapid Urban Expansion Is Reducing Tree Cover And Open Spaces.", R.drawable.ic_pr),
            ProblemItem("Flooding & Soil Erosion", "Rapid Urban Expansion Is Reducing Tree Cover And Open Spaces.", R.drawable.ic_pr),
            ProblemItem("Inefficient Land Use Planning", "Rapid Urban Expansion Is Reducing Tree Cover And Open Spaces.", R.drawable.ic_pr),
            ProblemItem("Limited Real-Time Public Awareness", "Lack of public access to real-time environmental data limits engagement in sustainable practices.", R.drawable.ic_pr),

            )
        solutionRecyclerView.layoutManager = GridLayoutManager(requireContext(), 2)
        solutionRecyclerView.adapter = ProblemAdapter(requireContext(), solutionList)
        solutionRecyclerView.setHasFixedSize(true)

        // Team RecyclerView (Horizontal Swipe)
        val teamRecyclerView: RecyclerView = view.findViewById(R.id.teamRecyclerView)
        teamRecyclerView.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)

        // Add horizontal spacing (e.g., 16dp)
        teamRecyclerView.addItemDecoration(HorizontalSpaceItemDecoration(20))



        val teamList = listOf(
            TeamMember("IoT & ML Engineeer", R.drawable.ic_gpp, "Guru Prasad Panda"),
            TeamMember("UI/UX Designer", R.drawable.ic_rkb, "Ratikanta Behera"),
            TeamMember("Android Devloper", R.drawable.ic_rb, "Rameswar Bisoyi"),
            TeamMember("Web Devloper", R.drawable.ic_aps, "Aditya Prasad Sahu"),
            TeamMember("Backend Devloper", R.drawable.ic_an, " Aishwarya Nayak"),
            TeamMember("Front-End Devloper", R.drawable.ic_rp, "Runjhun Pradhan"),
            )

        val teamAdapter = TeamAdapter(requireContext(), teamList)
        teamRecyclerView.adapter = teamAdapter
        teamRecyclerView.setHasFixedSize(true)

        return view
    }
}
