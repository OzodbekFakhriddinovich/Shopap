package dasturlash.uz.shop.repository

import dasturlash.uz.shop.entity.CategoryEntity
import org.springframework.data.jpa.repository.JpaRepository

interface CategoryRepository : JpaRepository<CategoryEntity, Long>
