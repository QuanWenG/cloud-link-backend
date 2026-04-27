package `fun`.quanweng.cloudlink.data.repository

import `fun`.quanweng.cloudlink.data.pojo.product.ProductPO
import org.springframework.data.jpa.repository.JpaRepository

interface ProductRepository : JpaRepository<ProductPO, Long>
