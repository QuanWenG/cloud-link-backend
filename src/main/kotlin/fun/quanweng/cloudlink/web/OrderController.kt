package `fun`.quanweng.cloudlink.web

import `fun`.quanweng.cloudlink.data.pojo.order.OrderPO
import `fun`.quanweng.cloudlink.data.repository.OrderRepository
import `fun`.quanweng.cloudlink.data.repository.ProductRepository
import `fun`.quanweng.cloudlink.web.dto.OrderRequest
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.server.ResponseStatusException
import java.time.LocalDateTime
import kotlin.math.max

@RestController
@RequestMapping("/api/orders")
class OrderController(
    private val orderRepository: OrderRepository,
    private val productRepository: ProductRepository
) {
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@RequestBody request: OrderRequest): OrderPO {
        val product = productRepository.findById(request.productId)
            .orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "产品不存在") }
        val billingCycle = max(request.billingCycle, 1)
        val quantity = max(request.quantity, 1)

        val order = OrderPO(
            productId = product.id,
            productName = product.name,
            cpu = product.cpu,
            gpu = product.gpu,
            ram = product.ram,
            ssd = product.ssd,
            bandWidth = product.bandWidth,
            dataCharges = product.dataCharges,
            address = product.address,
            billingCycle = billingCycle,
            quantity = quantity,
            customerName = request.customerName.trim(),
            phone = request.phone.trim(),
            email = request.email.trim(),
            remark = request.remark.trim(),
            totalAmount = product.price * billingCycle * quantity,
            createdAt = LocalDateTime.now()
        )

        return orderRepository.save(order)
    }
}
