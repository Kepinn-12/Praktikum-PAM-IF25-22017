package Profile
data class ProfileUiState(
    val name: String = "Jhon Kevin H. Tambun",
    val bio: String = "Mahasiswa Teknik Informatika ITERA",
    val email: String = "jhon.124140024@student.itera.ac.id",
    val phone: String = "+62 812-6509-8971",
    val location: String = "Lampung, Indonesia",
    val isDarkMode: Boolean = false,
    val showExtraDetails: Boolean = false,
    val isEditing: Boolean = false,
    val editName: String = "",
    val editBio: String = ""
) {
    val canSave: Boolean
        get() = editName.trim().isNotEmpty() && editBio.trim().isNotEmpty()
}