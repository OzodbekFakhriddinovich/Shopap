package dasturlash.uz.shop.entity

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "users")
data class User(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    var fullName: String,

    @Column(unique = true)
    var phone: String,

    val password: String,

    var balance: Double = 0.0,

    val createdAt: LocalDateTime = LocalDateTime.now()
)