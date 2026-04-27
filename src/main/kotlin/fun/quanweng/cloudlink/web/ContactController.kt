package `fun`.quanweng.cloudlink.web

import `fun`.quanweng.cloudlink.data.pojo.contact.ContactInfoPO
import `fun`.quanweng.cloudlink.data.pojo.contact.ContactMessagePO
import `fun`.quanweng.cloudlink.data.repository.ContactInfoRepository
import `fun`.quanweng.cloudlink.data.repository.ContactMessageRepository
import `fun`.quanweng.cloudlink.web.dto.ContactMessageRequest
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/contact")
class ContactController(
    private val contactInfoRepository: ContactInfoRepository,
    private val contactMessageRepository: ContactMessageRepository
) {
    @GetMapping("/info")
    fun info(): List<ContactInfoPO> = contactInfoRepository.findAllByOrderBySortOrderAscIdAsc()

    @PostMapping("/messages")
    @ResponseStatus(HttpStatus.CREATED)
    fun createMessage(@RequestBody request: ContactMessageRequest): ContactMessagePO {
        return contactMessageRepository.save(
            ContactMessagePO(
                name = request.name.trim(),
                phone = request.phone.trim(),
                email = request.email.trim(),
                message = request.message.trim()
            )
        )
    }
}
