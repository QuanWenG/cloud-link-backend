package `fun`.quanweng.cloudlink.data.repository

import `fun`.quanweng.cloudlink.data.pojo.admin.AdminPO
import org.springframework.data.jpa.repository.JpaRepository

interface AdminRepository : JpaRepository<AdminPO, Long> {
    fun findByUsername(username: String): AdminPO?
}
