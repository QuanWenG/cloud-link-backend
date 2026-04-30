package `fun`.quanweng.cloudlink.data.pojo.admin

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.LocalDateTime

@Entity
@Table(name = "t_admin")
data class AdminPO(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0,
    var username: String = "",
    var password: String = "",
    var displayName: String = "",
    var role: String = "管理员",
    var enabled: Boolean = true,
    var createdAt: LocalDateTime = LocalDateTime.now()
)
