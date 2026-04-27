package `fun`.quanweng.cloudlink.data.pojo.contact

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.LocalDateTime

@Entity
@Table(name = "t_contact_message")
data class ContactMessagePO(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0,
    var name: String = "",
    var phone: String = "",
    var email: String = "",
    @Column(length = 1000)
    var message: String = "",
    var createdAt: LocalDateTime = LocalDateTime.now()
)
