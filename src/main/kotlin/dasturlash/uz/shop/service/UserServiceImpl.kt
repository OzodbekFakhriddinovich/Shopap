package dasturlash.uz.shop.service

import dasturlash.uz.shop.dto.DepositRequestDto
import dasturlash.uz.shop.dto.UserDto
import dasturlash.uz.shop.entity.User
import dasturlash.uz.shop.entity.UserPaymentTransaction
import dasturlash.uz.shop.entity.PaymentType
import dasturlash.uz.shop.exp.ResourceNotFoundException
import dasturlash.uz.shop.repository.UserPaymentRepository
import dasturlash.uz.shop.repository.UserRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class UserServiceImpl(
    private val userRepository: UserRepository,
    private val userPaymentRepository: UserPaymentRepository
): UserService {

    // CRUD
    override fun createUser(userDto: UserDto): UserDto {
        val user = User(
            fullName = userDto.fullName,
            phone = userDto.phone,
            password = "default", // parol keyin controller orqali set qilinadi
            balance = userDto.balance ?: 0.0
        )
        val saved = userRepository.save(user)
        return toDto(saved)
    }

    override fun getUserById(id: Long): UserDto {
        val user = userRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("User with id $id not found") }
        return toDto(user)
    }

    override fun getAllUsers(): List<UserDto> =
        userRepository.findAll().map { toDto(it) }

    override fun updateUser(id: Long, userDto: UserDto): UserDto {
        val user = userRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("User with id $id not found") }
        user.fullName = userDto.fullName
        user.phone = userDto.phone
        val updated = userRepository.save(user)
        return toDto(updated)
    }

    override fun deleteUser(id: Long) {
        val user = userRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("User with id $id not found") }
        userRepository.delete(user)
    }

    // Biznes logika
    @Transactional
    override fun deposit(depositRequest: DepositRequestDto): UserDto {
        val user = userRepository.findById(depositRequest.userId)
            .orElseThrow { ResourceNotFoundException("User with id ${depositRequest.userId} not found") }

        user.balance += depositRequest.amount
        userRepository.save(user)

        val transaction = UserPaymentTransaction(
            user = user,
            amount = depositRequest.amount,
            type = PaymentType.DEPOSIT
        )
        userPaymentRepository.save(transaction)

        return toDto(user)
    }

    override fun getDepositHistory(userId: Long): List<UserPaymentTransaction> {
        val user = userRepository.findById(userId)
            .orElseThrow { ResourceNotFoundException("User with id $userId not found") }
        return userPaymentRepository.findAllByUser(user)
    }

    private fun toDto(user: User): UserDto =
        UserDto(
            id = user.id,
            fullName = user.fullName,
            phone = user.phone,
            balance = user.balance
        )
}
