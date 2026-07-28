package rb.devspace.avani.adapter



data class TeamMember(
    val role: String,    // Role of the team member (e.g., Founder, Developer)
    val imageResId: Int, // Profile picture (Drawable resource ID)
    val name: String     // Name of the team member
)
