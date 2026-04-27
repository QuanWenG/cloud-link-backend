package `fun`.quanweng.cloudlink.config

import io.swagger.v3.oas.models.OpenAPI
import io.swagger.v3.oas.models.info.Info
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class Knife4jConfig {

    @Bean
    fun customOpenAPI(): OpenAPI {
        return OpenAPI()
            .info(
                Info()
                    .title("Cloud-Link文档")
                    .version("1.0")
                    .description("Cloud-Link API文档")
            )
    }
}