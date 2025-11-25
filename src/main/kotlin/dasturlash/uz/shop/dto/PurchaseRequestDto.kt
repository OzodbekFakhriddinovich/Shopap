package dasturlash.uz.shop.dto

data class PurchaseRequestDto(
    val userId: Long,
    val items: List<TransactionItemDto>
)
