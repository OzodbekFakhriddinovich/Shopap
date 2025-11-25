package dasturlash.uz.shop.dto

import java.time.LocalDateTime

data class TransactionDto(
    val id: Long,
    val userId: Long,
    val totalPrice: Double,
    val status: String,
    val createdAt: LocalDateTime,
    val items: List<TransactionItemDto>
)
