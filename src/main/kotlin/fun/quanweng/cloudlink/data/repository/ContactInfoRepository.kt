package `fun`.quanweng.cloudlink.data.repository

import `fun`.quanweng.cloudlink.data.pojo.contact.ContactInfoPO
import org.springframework.data.jpa.repository.JpaRepository

interface ContactInfoRepository : JpaRepository<ContactInfoPO, Long> {
    fun findAllByOrderBySortOrderAscIdAsc(): List<ContactInfoPO>
}
