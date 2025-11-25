package dasturlash.uz.shop.entity

import jakarta.persistence.*

@Entity
data class TransactionItemEntity(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @ManyToOne
    val transaction: TransactionEntity,

    @ManyToOne
    val product: ProductEntity,

    val quantity: Int,
    val price: Double
)
