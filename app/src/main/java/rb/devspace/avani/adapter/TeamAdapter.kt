package rb.devspace.avani.adapter



import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import rb.devspace.avani.R

class TeamAdapter(teamList1: Context, private val teamList: List<TeamMember>) :
    RecyclerView.Adapter<TeamAdapter.TeamViewHolder>() {

    class TeamViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val roleText: TextView = view.findViewById(R.id.teamRole)
        val profileImage: ImageView = view.findViewById(R.id.teamImage)
        val nameText: TextView = view.findViewById(R.id.teamName)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TeamViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_team_member, parent, false)
        return TeamViewHolder(view)
    }

    override fun onBindViewHolder(holder: TeamViewHolder, position: Int) {
        val teamMember = teamList[position]
        holder.roleText.text = teamMember.role
        holder.profileImage.setImageResource(teamMember.imageResId)
        holder.nameText.text = teamMember.name
    }

    override fun getItemCount(): Int = teamList.size
}
