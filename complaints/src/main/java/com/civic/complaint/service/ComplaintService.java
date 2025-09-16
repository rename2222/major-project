package com.civic.complaint.service;

import com.civic.complaint.model.Complaint;
import com.civic.complaint.repository.ComplaintRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ComplaintService {

    @Autowired
    private ComplaintRepository complaintRepository;

    public List<Complaint> getAllComplaints() {
        return complaintRepository.findAll();
    }

    public Optional<Complaint> getComplaintById(String id) {
        return complaintRepository.findById(id);
    }

    public Complaint createComplaint(Complaint complaint) {
        return complaintRepository.save(complaint);
    }

    public Complaint updateComplaint(String id, Complaint complaintDetails) {
        Optional<Complaint> optionalComplaint = complaintRepository.findById(id);
        if (optionalComplaint.isPresent()) {
            Complaint complaint = optionalComplaint.get();
            complaint.setTitle(complaintDetails.getTitle());
            complaint.setDescription(complaintDetails.getDescription());
            complaint.setCategory(complaintDetails.getCategory());
            complaint.setLocation(complaintDetails.getLocation());
            complaint.setReporterEmail(complaintDetails.getReporterEmail());
            complaint.setReporterPhone(complaintDetails.getReporterPhone());
            complaint.setStatus(complaintDetails.getStatus());
            complaint.setAssignedDepartment(complaintDetails.getAssignedDepartment());
            complaint.setPriority(complaintDetails.getPriority());
            complaint.setResolutionNotes(complaintDetails.getResolutionNotes());
            return complaintRepository.save(complaint);
        }
        return null;
    }

    public boolean deleteComplaint(String id) {
        if (complaintRepository.existsById(id)) {
            complaintRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Complaint> getComplaintsByStatus(String status) {
        return complaintRepository.findByStatus(status);
    }

    public List<Complaint> getComplaintsByCategory(String category) {
        return complaintRepository.findByCategory(category);
    }

    public List<Complaint> getComplaintsByEmail(String email) {
        return complaintRepository.findByReporterEmail(email);
    }

    public List<Complaint> getComplaintsByDepartment(String department) {
        return complaintRepository.findByAssignedDepartment(department);
    }

    public List<Complaint> searchComplaintsByLocation(String location) {
        return complaintRepository.findByLocationContaining(location);
    }

    public Long getComplaintCountByStatus(String status) {
        return complaintRepository.countByStatus(status);
    }

    public Complaint updateComplaintStatus(String id, String status, String resolutionNotes) {
        Optional<Complaint> optionalComplaint = complaintRepository.findById(id);
        if (optionalComplaint.isPresent()) {
            Complaint complaint = optionalComplaint.get();
            complaint.setStatus(status);
            if (resolutionNotes != null) {
                complaint.setResolutionNotes(resolutionNotes);
            }
            return complaintRepository.save(complaint);
        }
        return null;
    }
}