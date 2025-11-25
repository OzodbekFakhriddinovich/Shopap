package dasturlash.uz.shop.service

import dasturlash.uz.shop.dto.CategoryDto

interface CategoryService {
    fun createCategory(dto: CategoryDto): CategoryDto
    fun getCategoryById(id: Long): CategoryDto
    fun getAllCategories(): List<CategoryDto>
    fun updateCategory(id: Long, dto: CategoryDto): CategoryDto
    fun deleteCategory(id: Long)
}
