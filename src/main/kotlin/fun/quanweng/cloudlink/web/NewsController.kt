package `fun`.quanweng.cloudlink.web

import `fun`.quanweng.cloudlink.data.pojo.news.NewsPO
import `fun`.quanweng.cloudlink.data.repository.NewsRepository
import `fun`.quanweng.cloudlink.web.dto.PageResult
import org.springframework.data.domain.PageRequest
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/news")
class NewsController(
    private val newsRepository: NewsRepository
) {
    @GetMapping
    fun page(
        @RequestParam(defaultValue = "1") page: Int,
        @RequestParam(defaultValue = "5") size: Int
    ): PageResult<NewsPO> {
        val pageIndex = (page - 1).coerceAtLeast(0)
        val safeSize = size.coerceIn(1, 20)
        val result = newsRepository.findAllByOrderBySortOrderAscPublishDateDesc(PageRequest.of(pageIndex, safeSize))

        return PageResult(
            content = result.content,
            page = pageIndex + 1,
            size = safeSize,
            totalElements = result.totalElements,
            totalPages = result.totalPages
        )
    }
}
