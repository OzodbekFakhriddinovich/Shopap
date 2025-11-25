package dasturlash.uz.shop.service.impl

import dasturlash.uz.shop.dto.PurchaseRequestDto
import dasturlash.uz.shop.dto.TransactionDto
import dasturlash.uz.shop.dto.TransactionItemDto
import dasturlash.uz.shop.entity.TransactionEntity
import dasturlash.uz.shop.entity.TransactionItemEntity
import dasturlash.uz.shop.enums.TransactionStatus
import dasturlash.uz.shop.exp.InsufficientBalanceException
import dasturlash.uz.shop.exp.OutOfStockException
import dasturlash.uz.shop.exp.ResourceNotFoundException
import dasturlash.uz.shop.repository.ProductRepository
import dasturlash.uz.shop.repository.TransactionItemRepository
import dasturlash.uz.shop.repository.TransactionRepository
import dasturlash.uz.shop.repository.UserRepository
import dasturlash.uz.shop.service.TransactionService
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class TransactionServiceImpl(
    private val userRepository: UserRepository,
    private val productRepository: ProductRepository,
    private val transactionRepository: TransactionRepository,
    private val transactionItemRepository: TransactionItemRepository
) : TransactionService {

    @Transactional
    override fun purchase(request: PurchaseRequestDto): TransactionDto {
        val user = userRepository.findById(request.userId)
            .orElseThrow { ResourceNotFoundException("User with id ${request.userId} not found") }

        // Umumiy summa hisoblash va zaxirani tekshirish
        var total = 0.0
        request.items.forEach { item ->
            val product = productRepository.findById(item.productId)
                .orElseThrow { ResourceNotFoundException("Product with id ${item.productId} not found") }

            if (product.quantity < item.quantity)
                throw OutOfStockException("Product ${product.name} out of stock")

            total += product.price * item.quantity
        }

        if (user.balance < total)
            throw InsufficientBalanceException("User balance is not enough")

        // Transaction yaratish
        val transaction = TransactionEntity(
            user = user,
            totalPrice = total,
            status = TransactionStatus.SUCCESS
        )
        val savedTransaction = transactionRepository.save(transaction)

        // TransactionItem yaratish va mahsulot zaxirasini kamaytirish
        request.items.forEach { item ->
            val product = productRepository.findById(item.productId)
                .orElseThrow { ResourceNotFoundException("Product with id ${item.productId} not found") }

            val transactionItem = TransactionItemEntity(
                transaction = savedTransaction,
                product = product,
                quantity = item.quantity,
                price = product.price
            )
            transactionItemRepository.save(transactionItem)

            product.quantity -= item.quantity
            productRepository.save(product)
        }

        // Foydalanuvchi balansini kamaytirish
        user.balance -= total
        userRepository.save(user)

        return toTransactionDto(savedTransaction)
    }

    override fun getUserTransactions(userId: Long): List<TransactionDto> {
        val user = userRepository.findById(userId)
            .orElseThrow { ResourceNotFoundException("User with id $userId not found") }

        return transactionRepository.findAllByUser(user).map { toTransactionDto(it) }
    }

    override fun getTransactionItems(transactionId: Long): List<TransactionDto> {
        val transaction = transactionRepository.findById(transactionId)
            .orElseThrow { ResourceNotFoundException("Transaction with id $transactionId not found") }

        return listOf(toTransactionDto(transaction))
    }

    override fun getAllTransactions(): List<TransactionDto> =
        transactionRepository.findAll().map { toTransactionDto(it) }

    private fun toTransactionDto(transaction: TransactionEntity): TransactionDto {
        val items = transactionItemRepository.findAllByTransaction(transaction).map {
            TransactionItemDto(
                productId = it.product.id,
                quantity = it.quantity,
                price = it.price
            )
        }

        return TransactionDto(
            id = transaction.id,
            userId = transaction.user.id,
            totalPrice = transaction.totalPrice,
            status = transaction.status.name,
            createdAt = transaction.createdAt,
            items = items
        )
    }
}
