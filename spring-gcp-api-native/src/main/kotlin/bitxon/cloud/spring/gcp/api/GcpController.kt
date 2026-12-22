package bitxon.cloud.spring.gcp.api

import bitxon.cloud.spring.gcp.api.database.Student
import bitxon.cloud.spring.gcp.api.database.StudentRepository
import bitxon.cloud.spring.gcp.api.storage.Diploma
import bitxon.cloud.spring.gcp.api.storage.DiplomaStorage
import org.springframework.http.HttpStatus.*
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.server.ResponseStatusException

@RestController
class GcpController(
    private val repository: StudentRepository,
    private val storage: DiplomaStorage
){

    @GetMapping("/students/{id}")
    fun getStudent(@PathVariable id: String): Student {
        return repository.findById(id).block() ?: throw ResponseStatusException(NOT_FOUND)
    }

    @PostMapping("/students")
    fun postStudent(@RequestBody student: Student): Student {
        return repository.save(student).block() ?: throw ResponseStatusException(INTERNAL_SERVER_ERROR)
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