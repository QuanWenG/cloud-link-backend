package `fun`.quanweng.cloudlink.data.pojo.news

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.LocalDate

@Entity
@Table(name = "t_news")
data class NewsPO(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0,
    var title: String = "",
    @Column(length = 1000)
    var content: String = "",
    var imageUrl: String = "",
    var publishDate: LocalDate = LocalDate.now(),
    var linkUrl: String = "",
    var sortOrder: Int = 0
)
