package `fun`.quanweng.cloudlink.web

import `fun`.quanweng.cloudlink.data.pojo.admin.AdminPO
import `fun`.quanweng.cloudlink.data.pojo.contact.ContactInfoPO
import `fun`.quanweng.cloudlink.data.pojo.contact.ContactMessagePO
import `fun`.quanweng.cloudlink.data.pojo.news.NewsPO
import `fun`.quanweng.cloudlink.data.pojo.order.OrderPO
import `fun`.quanweng.cloudlink.data.pojo.product.ProductPO
import `fun`.quanweng.cloudlink.data.repository.AdminRepository
import `fun`.quanweng.cloudlink.data.repository.ContactInfoRepository
import `fun`.quanweng.cloudlink.data.repository.ContactMessageRepository
import `fun`.quanweng.cloudlink.data.repository.NewsRepository
import `fun`.quanweng.cloudlink.data.repository.OrderRepository
import `fun`.quanweng.cloudlink.data.repository.ProductRepository
import `fun`.quanweng.cloudlink.web.dto.AdminLoginRequest
import `fun`.quanweng.cloudlink.web.dto.AdminLoginResponse
import `fun`.quanweng.cloudlink.web.dto.AdminSafeView
import org.springframework.data.domain.Sort
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.server.ResponseStatusException

@RestController
@RequestMapping("/api/admin")
class AdminController(
    private val adminRepository: AdminRepository,
    private val productRepository: ProductRepository,
    private val newsRepository: NewsRepository,
    private val contactInfoRepository: ContactInfoRepository,
    private val contactMessageRepository: ContactMessageRepository,
    private val orderRepository: OrderRepository
) {
    @PostMapping("/login")
    fun login(@RequestBody request: AdminLoginRequest): AdminLoginResponse {
        val admin = adminRepository.findByUsername(request.username.trim())

        return if (admin != null && admin.enabled && admin.password == request.password) {
            AdminLoginResponse(true, "登录成功", admin.toSafeView())
        } else {
            AdminLoginResponse(false, "账号或密码错误")
        }
    }

    @GetMapping("/admins")
    fun admins(): List<AdminSafeView> =
        adminRepository.findAll(Sort.by(Sort.Direction.ASC, "id")).map { it.toSafeView() }

    @PostMapping("/admins")
    @ResponseStatus(HttpStatus.CREATED)
    fun createAdmin(@RequestBody admin: AdminPO): AdminSafeView =
        adminRepository.save(
            AdminPO(
                username = admin.username.trim(),
                password = admin.password.ifBlank { "admin" },
                displayName = admin.displayName.trim(),
                role = admin.role.ifBlank { "管理员" },
                enabled = admin.enabled
            )
        ).toSafeView()

    @PutMapping("/admins/{id}")
    fun updateAdmin(@PathVariable id: Long, @RequestBody request: AdminPO): AdminSafeView {
        val current = adminRepository.findById(id)
            .orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "管理员不存在") }

        current.username = request.username.trim()
        current.password = request.password.ifBlank { current.password }
        current.displayName = request.displayName.trim()
        current.role = request.role.ifBlank { "管理员" }
        current.enabled = request.enabled

        return adminRepository.save(current).toSafeView()
    }

    @DeleteMapping("/admins/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deleteAdmin(@PathVariable id: Long) {
        adminRepository.deleteById(id)
    }

    @GetMapping("/products")
    fun products(): List<ProductPO> = productRepository.findAll(Sort.by(Sort.Direction.ASC, "id"))

    @PostMapping("/products")
    @ResponseStatus(HttpStatus.CREATED)
    fun createProduct(@RequestBody product: ProductPO): ProductPO =
        productRepository.save(product.copy(id = 0))

    @PutMapping("/products/{id}")
    fun updateProduct(@PathVariable id: Long, @RequestBody product: ProductPO): ProductPO {
        if (!productRepository.existsById(id)) {
            throw ResponseStatusException(HttpStatus.NOT_FOUND, "服务器信息不存在")
        }
        return productRepository.save(product.copy(id = id))
    }

    @DeleteMapping("/products/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deleteProduct(@PathVariable id: Long) {
        productRepository.deleteById(id)
    }

    @GetMapping("/news")
    fun news(): List<NewsPO> = newsRepository.findAll(Sort.by(Sort.Direction.ASC, "sortOrder", "id"))

    @PostMapping("/news")
    @ResponseStatus(HttpStatus.CREATED)
    fun createNews(@RequestBody news: NewsPO): NewsPO =
        newsRepository.save(news.copy(id = 0))

    @PutMapping("/news/{id}")
    fun updateNews(@PathVariable id: Long, @RequestBody news: NewsPO): NewsPO {
        if (!newsRepository.existsById(id)) {
            throw ResponseStatusException(HttpStatus.NOT_FOUND, "新闻不存在")
        }
        return newsRepository.save(news.copy(id = id))
    }

    @DeleteMapping("/news/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deleteNews(@PathVariable id: Long) {
        newsRepository.deleteById(id)
    }

    @GetMapping("/contact-info")
    fun contactInfo(): List<ContactInfoPO> = contactInfoRepository.findAllByOrderBySortOrderAscIdAsc()

    @PostMapping("/contact-info")
    @ResponseStatus(HttpStatus.CREATED)
    fun createContactInfo(@RequestBody info: ContactInfoPO): ContactInfoPO =
        contactInfoRepository.save(info.copy(id = 0))

    @PutMapping("/contact-info/{id}")
    fun updateContactInfo(@PathVariable id: Long, @RequestBody info: ContactInfoPO): ContactInfoPO {
        if (!contactInfoRepository.existsById(id)) {
            throw ResponseStatusException(HttpStatus.NOT_FOUND, "联系信息不存在")
        }
        return contactInfoRepository.save(info.copy(id = id))
    }

    @DeleteMapping("/contact-info/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deleteContactInfo(@PathVariable id: Long) {
        contactInfoRepository.deleteById(id)
    }

    @GetMapping("/messages")
    fun messages(): List<ContactMessagePO> =
        contactMessageRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt"))

    @GetMapping("/orders")
    fun orders(): List<OrderPO> = orderRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt"))

    private fun AdminPO.toSafeView(): AdminSafeView =
        AdminSafeView(
            id = id,
            username = username,
            displayName = displayName,
            role = role,
            enabled = enabled
        )
}
