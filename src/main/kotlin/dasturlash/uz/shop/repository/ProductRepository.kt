package dasturlash.uz.shop.repository

import dasturlash.uz.shop.entity.CategoryEntity
import dasturlash.uz.shop.entity.ProductEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.*


interface ProductRepository : JpaRepository<ProductEntity, Long> {

    fun findAllByCategory(category: CategoryEntity): List<ProductEntity>

}