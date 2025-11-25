package dasturlash.uz.shop.controller

import dasturlash.uz.shop.dto.DepositRequestDto
import dasturlash.uz.shop.dto.UserDto
import dasturlash.uz.shop.service.UserService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/users")
class UserController(
    private val userService: UserService
) {

    @PostMapping
    fun createUser(@RequestBody userDto: UserDto): ResponseEntity<UserDto> {
        val createdUser = userService.createUser(userDto)
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUser)
    }

    @GetMapping
    fun getAllUsers(): ResponseEntity<List<UserDto>> {
        return ResponseEntity.ok(userService.getAllUsers())
    }

    @GetMapping("/{id}")
    fun getUserById(@PathVariable id: Long): ResponseEntity<UserDto> {
        return ResponseEntity.ok(userService.getUserById(id))
    }

    @PutMapping("/{id}")
    fun updateUser(@PathVariable id: Long, @RequestBody userDto: UserDto): ResponseEntity<UserDto> {
        val updatedUser = userService.updateUser(id, userDto)
        return ResponseEntity.ok(updatedUser)
    }

    @DeleteMapping("/{id}")
    fun deleteUser(@PathVariable id: Long): ResponseEntity<Void> {
        userService.deleteUser(id)
        return ResponseEntity.noContent().build()
    }

    @PostMapping("/deposit")
    fun deposit(@RequestBody depositRequest: DepositRequestDto): ResponseEntity<UserDto> {
        val updatedUser = userService.deposit(depositRequest)
        return ResponseEntity.ok(updatedUser)
    }

    @GetMapping("/{id}/deposits")
    fun getDepositHistory(@PathVariable id: Long): ResponseEntity<Any> {
        val history = userService.getDepositHistory(id)
        return ResponseEntity.ok(history)
    }
}
