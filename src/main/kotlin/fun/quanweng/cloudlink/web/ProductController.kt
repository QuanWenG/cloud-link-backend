package `fun`.quanweng.cloudlink.web

import `fun`.quanweng.cloudlink.data.pojo.product.ProductPO
import `fun`.quanweng.cloudlink.data.repository.ProductRepository
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.server.ResponseStatusException

@RestController
@RequestMapping("/api/products")
class ProductController(
    private val productRepository: ProductRepository
) {
    @GetMapping
    fun list(): List<ProductPO> = productRepository.findAll()

    @GetMapping("/{id}")
    fun detail(@PathVariable id: Long): ProductPO =
        productRepository.findById(id)
            .orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "产品不存在") }
}
