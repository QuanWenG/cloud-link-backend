package `fun`.quanweng.cloudlink.data.pojo.order

import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.LocalDateTime
import java.util.UUID

@Entity
@Table(name = "t_order")
data class OrderPO(
    @Id
    var id: String = UUID.randomUUID().toString(),
    var productId: Long = 0,
    var productName: String = "",
    var cpu: String = "",
    var gpu: String = "",
    var ram: String = "",
    var ssd: String = "",
    var bandWidth: String = "",
    var dataCharges: String = "",
    var address: String = "",
    var billingCycle: Int = 1,
    var quantity: Int = 1,
    var customerName: String = "",
    var phone: String = "",
    var email: String = "",
    var remark: String = "",
    var totalAmount: Double = 0.0,
    var status: String = "待确认",
    var createdAt: LocalDateTime = LocalDateTime.now()
)
