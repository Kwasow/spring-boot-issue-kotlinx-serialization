package pl.kwasow.demo

import com.fasterxml.jackson.annotation.JsonProperty
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.Transient
import kotlinx.serialization.json.Json
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class DemoController() {
    val json = Json

    // This uses kotlinx.serialization
    @GetMapping("/demo1")
    fun getDemo1(): DemoEntity {
        val result = DemoEntity(1, "test1")

        println("Custom sval is: ${result.customSval}")
        println("Serialized result: ${json.encodeToString(result)}")

        return result
    }

    // This uses kotlinx.serialization
    @GetMapping("/demo2")
    fun getDemo2(): Map<Int, DemoEntity> {
        val result = mapOf(
            1 to DemoEntity(1, "test1"),
            2 to DemoEntity(2, "test2"),
            3 to DemoEntity(3, "test3"),
        )

        println("Custom sval is: ${result[1]?.customSval}")
        println("Serialized result: ${json.encodeToString(result)}")

        return result
    }

    // This uses kotlinx.serialization
    @GetMapping("/demo3")
    fun getDemo3(): List<DemoEntity> {
        val result = listOf(
            DemoEntity(1, "test1"),
            DemoEntity(2, "test2"),
            DemoEntity(3, "test3"),
        )

        println("Custom sval is: ${result[0].customSval}")
        println("Serialized result: ${json.encodeToString(result)}")

        return result
    }

    // This doesn't use kotlinx.serialization (uses Jackson)
    @GetMapping("/demo4")
    fun getDemo4(): Map<Int, List<DemoEntity>> {
        val result = mapOf(
            1 to listOf(DemoEntity(1, "test1")),
            2 to listOf(DemoEntity(2, "test2")),
            3 to listOf(DemoEntity(3, "test3")),
        )

        println("Custom sval is: ${result[1]?.get(0)?.customSval}")
        println("Serialized result: ${json.encodeToString(result)}")

        return result
    }
}

@Serializable
data class DemoEntity(
    val id: Int = -1,
    @SerialName("sval_kotlinx")
    @JsonProperty("sval_jackson")
    val sval: String,
) {
    val customSval: String
        get() = "CUSTOM!$sval"
}
