package dasturlash.uz.shop.controller

import dasturlash.uz.shop.dto.PurchaseRequestDto
import dasturlash.uz.shop.dto.TransactionDto
import dasturlash.uz.shop.service.TransactionService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/transactions")
class TransactionController(
    private val transactionService: TransactionService
) {

    @PostMapping("/purchase")
    fun purchase(@RequestBody request: PurchaseRequestDto): ResponseEntity<TransactionDto> {
        val transaction = transactionService.purchase(request)
        return ResponseEntity.status(HttpStatus.CREATED).body(transaction)
    }

    @GetMapping("/user/{userId}")
    fun getUserTransactions(@PathVariable userId: Long): ResponseEntity<List<TransactionDto>> {
        return ResponseEntity.ok(transactionService.getUserTransactions(userId))
    }

    @GetMapping("/{transactionId}/items")
    fun getTransactionItems(@PathVariable transactionId: Long): ResponseEntity<List<TransactionDto>> {
        return ResponseEntity.ok(transactionService.getTransactionItems(transactionId))
    }

    @GetMapping("/all")
    fun getAllTransactions(): ResponseEntity<List<TransactionDto>> {
        return ResponseEntity.ok(transactionService.getAllTransactions())
    }
}
