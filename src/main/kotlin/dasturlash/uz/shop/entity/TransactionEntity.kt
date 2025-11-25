package dasturlash.uz.shop.entity

import dasturlash.uz.shop.enums.TransactionStatus
import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
data class TransactionEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @ManyToOne
    val user: User,

    val totalPrice: Double,

    @Enumerated(EnumType.STRING)
    var status: TransactionStatus = TransactionStatus.SUCCESS,

    val createdAt: LocalDateTime = LocalDateTime.now()
)
