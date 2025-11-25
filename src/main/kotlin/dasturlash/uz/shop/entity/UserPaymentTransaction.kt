package dasturlash.uz.shop.entity

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
data class UserPaymentTransaction(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @ManyToOne
    val user: User,

    val amount: Double,

    @Enumerated(EnumType.STRING)
    val type: PaymentType,

    val timestamp: LocalDateTime = LocalDateTime.now()
)

enum class PaymentType {
    DEPOSIT, WITHDRAW
}