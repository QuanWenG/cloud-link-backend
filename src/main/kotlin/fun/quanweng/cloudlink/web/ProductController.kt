package `fun`.quanweng.cloudlink.web

import `fun`.quanweng.cloudlink.data.pojo.product.ProductPO
import `fun`.quanweng.cloudlink.data.repository.ProductRepository
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/products")
class ProductController(
    private val productRepository: ProductRepository
) {
    @GetMapping
    fun list(): List<ProductPO> = productRepository.findAll()
}
