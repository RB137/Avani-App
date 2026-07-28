package rb.devspace.avani.adapter





import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import rb.devspace.avani.R

class ProblemAdapter(
    private val context: Context,
    private val problemList: List<ProblemItem>
) : RecyclerView.Adapter<ProblemAdapter.ProblemViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProblemViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.problem_item, parent, false)
        return ProblemViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProblemViewHolder, position: Int) {
        val item = problemList[position]
        holder.title.text = item.title
        holder.description.text = item.description
        holder.imageView.setImageResource(item.imageResId)
    }

    override fun getItemCount(): Int = problemList.size

    inner class ProblemViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.problemTitle)
        val description: TextView = itemView.findViewById(R.id.problemDesc)
        val imageView: ImageView = itemView.findViewById(R.id.problemImage)
//        val cardView: CardView = itemView.findViewById(R.id.solutionCard)
    }
}
