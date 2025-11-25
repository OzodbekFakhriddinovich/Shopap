package dasturlash.uz.shop.service

import dasturlash.uz.shop.dto.DepositRequestDto
import dasturlash.uz.shop.dto.UserDto
import dasturlash.uz.shop.entity.UserPaymentTransaction

interface UserService {

    fun createUser(userDto: UserDto): UserDto
    fun getUserById(id: Long): UserDto
    fun getAllUsers(): List<UserDto>
    fun updateUser(id: Long, userDto: UserDto): UserDto
    fun deleteUser(id: Long)

    fun deposit(depositRequest: DepositRequestDto): UserDto
    fun getDepositHistory(userId: Long): List<UserPaymentTransaction>
}
