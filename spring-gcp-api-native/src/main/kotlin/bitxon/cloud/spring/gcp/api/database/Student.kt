package bitxon.cloud.spring.gcp.api.database

import com.google.cloud.firestore.annotation.DocumentId
import com.google.cloud.spring.data.firestore.Document

@Document(collectionName = "students")
data class Student(
    @DocumentId
    val id: String? = null,
    var name: String = "",
    var status: String = ""
)