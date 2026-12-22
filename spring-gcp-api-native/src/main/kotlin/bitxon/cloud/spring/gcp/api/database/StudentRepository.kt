package bitxon.cloud.spring.gcp.api.database

import com.google.cloud.spring.data.firestore.FirestoreReactiveRepository
import org.springframework.stereotype.Repository

@Repository
interface StudentRepository : FirestoreReactiveRepository<Student>