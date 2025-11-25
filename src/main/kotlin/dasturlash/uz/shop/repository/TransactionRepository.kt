package dasturlash.uz.shop.repository

import dasturlash.uz.shop.entity.TransactionEntity
import dasturlash.uz.shop.entity.User
import org.springframework.data.jpa.repository.JpaRepository

interface TransactionRepository : JpaRepository<TransactionEntity, Long> {

    fun findAllByUser(user: User): List<TransactionEntity>

}