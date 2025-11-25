package dasturlash.uz.shop.service

import dasturlash.uz.shop.dto.PurchaseRequestDto
import dasturlash.uz.shop.dto.TransactionDto

interface TransactionService {

    fun purchase(request: PurchaseRequestDto): TransactionDto

    fun getUserTransactions(userId: Long): List<TransactionDto>

    fun getTransactionItems(transactionId: Long): List<TransactionDto>

    fun getAllTransactions(): List<TransactionDto> // Admin uchun
}
