package dasturlash.uz.shop.service

import dasturlash.uz.shop.dto.ProductDto
import dasturlash.uz.shop.entity.ProductEntity
import dasturlash.uz.shop.exp.ResourceNotFoundException
import dasturlash.uz.shop.repository.CategoryRepository
import dasturlash.uz.shop.repository.ProductRepository
import org.springframework.stereotype.Service

@Service
class ProductServiceImpl(
    private val productRepository: ProductRepository,
    private val categoryRepository: CategoryRepository
): ProductService {

    override fun createProduct(dto: ProductDto): ProductDto {
        val category = categoryRepository.findById(dto.categoryId)
            .orElseThrow { ResourceNotFoundException("Category with id ${dto.categoryId} not found") }

        val product = ProductEntity(
            name = dto.name,
            price = dto.price,
            quantity = dto.quantity,
            category = category
        )
        val saved = productRepository.save(product)
        return toDto(saved)
    }

    override fun getProductById(id: Long): ProductDto {
        val product = productRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Product with id $id not found") }
        return toDto(product)
    }

    override fun getAllProducts(): List<ProductDto> =
        productRepository.findAll().map { toDto(it) }

    override fun updateProduct(id: Long, dto: ProductDto): ProductDto {
        val product = productRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Product with id $id not found") }

        val category = categoryRepository.findById(dto.categoryId)
            .orElseThrow { ResourceNotFoundException("Category with id ${dto.categoryId} not found") }

        product.name = dto.name
        product.price = dto.price
        product.quantity = dto.quantity
        product.category = category

        val updated = productRepository.save(product)
        return toDto(updated)
    }

    override fun deleteProduct(id: Long) {
        val product = productRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Product with id $id not found") }
        productRepository.delete(product)
    }

    private fun toDto(product: ProductEntity): ProductDto =
        ProductDto(
            id = product.id,
            name = product.name,
            price = product.price,
            quantity = product.quantity,
            categoryId = product.category.id
        )
}
