package dasturlash.uz.shop.repository

import dasturlash.uz.shop.entity.User
import dasturlash.uz.shop.entity.UserPaymentTransaction
import org.springframework.data.jpa.repository.JpaRepository

interface UserPaymentRepository : JpaRepository<UserPaymentTransaction, Long> {

    fun findAllByUser(user: User): List<UserPaymentTransaction>

}