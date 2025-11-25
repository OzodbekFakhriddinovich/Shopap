package dasturlash.uz.shop.dto

data class ProductDto(
    val id: Long? = null,
    val name: String,
    val price: Double,
    val quantity: Int,
    val categoryId: Long
)
