package `fun`.quanweng.cloudlink.web.dto

data class PageResult<T>(
    val content: List<T>,
    val page: Int,
    val size: Int,
    val totalElements: Long,
    val totalPages: Int
)

data class ContactMessageRequest(
    val name: String = "",
    val phone: String = "",
    val email: String = "",
    val message: String = ""
)

data class OrderRequest(
    val productId: Long = 0,
    val billingCycle: Int = 1,
    val quantity: Int = 1,
    val customerName: String = "",
    val phone: String = "",
    val email: String = "",
    val remark: String = ""
)
