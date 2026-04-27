package `fun`.quanweng.cloudlink.data.pojo.product

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import lombok.AllArgsConstructor
import lombok.NoArgsConstructor

@Entity
@Table(name = "t_product")
data class ProductPO (
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id : Int = 0,
    var type : Int = 0,
    var name : String = "",
    var cpu : String = "",
    var gpu : String = "",
    var ram : String = "",
    var ssd : String = "",
    var bandWidth : String = "",
    var dataCharges : String = "",
    var address : String = "",
    var feature : String = "",
    var price : Double = 0.0
)