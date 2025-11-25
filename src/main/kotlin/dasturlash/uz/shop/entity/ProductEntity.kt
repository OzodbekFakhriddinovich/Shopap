package dasturlash.uz.shop.entity

import jakarta.persistence.*


@Entity
data class ProductEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    var name: String,

    var price: Double,

    var quantity: Int,

    @ManyToOne
    var category: CategoryEntity
)