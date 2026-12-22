package bitxon.cloud.spring.azure.api

import bitxon.cloud.spring.azure.api.database.Student
import bitxon.cloud.spring.azure.api.database.StudentRepository
import bitxon.cloud.spring.azure.api.storage.Diploma
import bitxon.cloud.spring.azure.api.storage.DiplomaStorage
import org.springframework.http.HttpStatus.*
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.server.ResponseStatusException
import kotlin.jvm.optionals.getOrElse

@RestController
class AzureController(
    private val repository: StudentRepository,
    private val storage: DiplomaStorage
){

    @GetMapping("/students/{id}")
    fun getStudent(@PathVariable id: String): Student {
        return repository.findById(id).getOrElse { throw ResponseStatusException(NOT_FOUND) }
    }

    @PostMapping("/students")
    fun postStudent(@RequestBody student: Student): Student {
        return repository.save(student)
    }

    @GetMapping("/diplomas")
    fun getDiplomas(): List<Diploma> {
        return storage.readDiplomasArchive()
    }

    @PostMapping("/diplomas")
    fun postDiplomas(@RequestBody diplomas: List<Diploma>): List<Diploma> {
        return storage.writeDiplomasArchive(diplomas)
    }
}