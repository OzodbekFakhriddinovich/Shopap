package dasturlash.uz.shop.repository

import dasturlash.uz.shop.entity.TransactionEntity
import dasturlash.uz.shop.entity.TransactionItemEntity
import org.springframework.data.jpa.repository.JpaRepository

interface TransactionItemRepository : JpaRepository<TransactionItemEntity, Long> {

    fun findAllByTransaction(transaction: TransactionEntity): List<TransactionItemEntity>

}