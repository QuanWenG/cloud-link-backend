package `fun`.quanweng.cloudlink.data.pojo.contact

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "t_contact_info")
data class ContactInfoPO(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0,
    var category: String = "",
    var title: String = "",
    var email: String = "",
    var phone: String = "",
    @Column(length = 500)
    var address: String = "",
    var note: String = "",
    var sortOrder: Int = 0
)
