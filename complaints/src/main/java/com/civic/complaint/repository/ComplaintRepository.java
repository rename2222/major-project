package com.civic.complaint.repository;

import com.civic.complaint.model.Complaint;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ComplaintRepository extends MongoRepository<Complaint, String> {

    List<Complaint> findByStatus(String status);

    List<Complaint> findByCategory(String category);

    List<Complaint> findByReporterEmail(String reporterEmail);

    List<Complaint> findByAssignedDepartment(String department);

    List<Complaint> findByPriority(Integer priority);

    @Query("{'location': {$regex: ?0, $options: 'i'}}")
    List<Complaint> findByLocationContaining(String location);

    Long countByStatus(String status);
}
