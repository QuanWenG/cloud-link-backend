package `fun`.quanweng.cloudlink.data.repository

import `fun`.quanweng.cloudlink.data.pojo.order.OrderPO
import org.springframework.data.jpa.repository.JpaRepository

interface OrderRepository : JpaRepository<OrderPO, String>
