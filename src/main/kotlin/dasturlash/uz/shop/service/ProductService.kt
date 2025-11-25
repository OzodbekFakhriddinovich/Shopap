package dasturlash.uz.shop.service

import dasturlash.uz.shop.dto.ProductDto

interface ProductService {
    fun createProduct(dto: ProductDto): ProductDto
    fun getProductById(id: Long): ProductDto
    fun getAllProducts(): List<ProductDto>
    fun updateProduct(id: Long, dto: ProductDto): ProductDto
    fun deleteProduct(id: Long)
}
