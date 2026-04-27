package `fun`.quanweng.cloudlink.data.repository

import `fun`.quanweng.cloudlink.data.pojo.news.NewsPO
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository

interface NewsRepository : JpaRepository<NewsPO, Long> {
    fun findAllByOrderBySortOrderAscPublishDateDesc(pageable: Pageable): Page<NewsPO>
}
