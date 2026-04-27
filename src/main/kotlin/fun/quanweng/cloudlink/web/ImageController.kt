package `fun`.quanweng.cloudlink.web

import org.springframework.core.io.ClassPathResource
import org.springframework.core.io.Resource
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/images")
class ImageController {
    @GetMapping("/news/{fileName:.+}")
    fun newsImage(@PathVariable fileName: String): ResponseEntity<Resource> {
        val resource = ClassPathResource("static/news/$fileName")

        if (!resource.exists()) {
            return ResponseEntity.notFound().build()
        }

        return ResponseEntity.ok()
            .contentType(resolveMediaType(fileName))
            .body(resource)
    }

    private fun resolveMediaType(fileName: String): MediaType {
        return when (fileName.substringAfterLast('.', "").lowercase()) {
            "jpg", "jpeg" -> MediaType.IMAGE_JPEG
            "gif" -> MediaType.IMAGE_GIF
            else -> MediaType.IMAGE_PNG
        }
    }
}
