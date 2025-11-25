package dasturlash.uz.shop.repository

import dasturlash.uz.shop.entity.User
import org.springframework.data.jpa.repository.JpaRepository

interface UserRepository : JpaRepository<User, Long> {

    fun findByPhone(phone: String): User?

}