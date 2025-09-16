package com.civic.complaint.controller;

import com.civic.complaint.model.Complaint;
import com.civic.complaint.service.ComplaintService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/complaints")
@CrossOrigin(origins = "*")
public class ComplaintController {

    @Autowired
    private ComplaintService complaintService;

    @GetMapping
    public List<Complaint> getAllComplaints() {
        return complaintService.getAllComplaints();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Complaint> getComplaintById(@PathVariable String id) {
        Optional<Complaint> complaint = complaintService.getComplaintById(id);
        return complaint.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Complaint createComplaint(@Valid @RequestBody Complaint complaint) {
        return complaintService.createComplaint(complaint);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Complaint> updateComplaint(@PathVariable String id,
                                                     @Valid @RequestBody Complaint complaintDetails) {
        Complaint updatedComplaint = complaintService.updateComplaint(id, complaintDetails);
        if (updatedComplaint != null) {
            return ResponseEntity.ok(updatedComplaint);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteComplaint(@PathVariable String id) {
        if (complaintService.deleteComplaint(id)) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/status/{status}")
    public List<Complaint> getComplaintsByStatus(@PathVariable String status) {
        return complaintService.getComplaintsByStatus(status);
    }

    @GetMapping("/category/{category}")
    public List<Complaint> getComplaintsByCategory(@PathVariable String category) {
        return complaintService.getComplaintsByCategory(category);
    }

    @GetMapping("/email/{email}")
    public List<Complaint> getComplaintsByEmail(@PathVariable String email) {
        return complaintService.getComplaintsByEmail(email);
    }

    @GetMapping("/department/{department}")
    public List<Complaint> getComplaintsByDepartment(@PathVariable String department) {
        return complaintService.getComplaintsByDepartment(department);
    }

    @GetMapping("/search/location")
    public List<Complaint> searchComplaintsByLocation(@RequestParam String location) {
        return complaintService.searchComplaintsByLocation(location);
    }

    @GetMapping("/stats/status/{status}")
    public ResponseEntity<Long> getComplaintCountByStatus(@PathVariable String status) {
        Long count = complaintService.getComplaintCountByStatus(status);
        return ResponseEntity.ok(count);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Complaint> updateComplaintStatus(@PathVariable String id,
                                                           @RequestParam String status,
                                                           @RequestParam(required = false) String resolutionNotes) {
        Complaint updatedComplaint = complaintService.updateComplaintStatus(id, status, resolutionNotes);
        if (updatedComplaint != null) {
            return ResponseEntity.ok(updatedComplaint);
        }
        return ResponseEntity.notFound().build();
    }
}