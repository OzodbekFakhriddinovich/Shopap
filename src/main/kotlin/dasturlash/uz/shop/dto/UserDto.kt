package dasturlash.uz.shop.dto

data class UserDto(
    val id: Long? = null,
    val fullName: String,
    val phone: String,
    val balance: Double? = 0.0
)
