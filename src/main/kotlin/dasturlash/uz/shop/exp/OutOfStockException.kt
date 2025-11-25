package dasturlash.uz.shop.exp

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.ResponseStatus

@ResponseStatus(HttpStatus.BAD_REQUEST)
class OutOfStockException(message: String): RuntimeException(message)
