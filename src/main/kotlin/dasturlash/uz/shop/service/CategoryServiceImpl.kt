package dasturlash.uz.shop.service

import dasturlash.uz.shop.dto.CategoryDto
import dasturlash.uz.shop.entity.CategoryEntity
import dasturlash.uz.shop.exp.ResourceNotFoundException
import dasturlash.uz.shop.repository.CategoryRepository
import org.springframework.stereotype.Service

@Service
class CategoryServiceImpl(
    private val categoryRepository: CategoryRepository
): CategoryService {

    override fun createCategory(dto: CategoryDto): CategoryDto {
        val category = CategoryEntity(name = dto.name, description = dto.description)
        val saved = categoryRepository.save(category)
        return toDto(saved)
    }

    override fun getCategoryById(id: Long): CategoryDto {
        val category = categoryRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Category with id $id not found") }
        return toDto(category)
    }

    override fun getAllCategories(): List<CategoryDto> =
        categoryRepository.findAll().map { toDto(it) }

    override fun updateCategory(id: Long, dto: CategoryDto): CategoryDto {
        val category = categoryRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Category with id $id not found") }
        category.name = dto.name
        category.description = dto.description
        val updated = categoryRepository.save(category)
        return toDto(updated)
    }

    override fun deleteCategory(id: Long) {
        val category = categoryRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Category with id $id not found") }
        categoryRepository.delete(category)
    }

    private fun toDto(category: CategoryEntity): CategoryDto =
        CategoryDto(id = category.id, name = category.name, description = category.description)
}
