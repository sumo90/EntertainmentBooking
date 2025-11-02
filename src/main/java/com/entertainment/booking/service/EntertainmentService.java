package com.entertainment.booking.service;
import org.springframework.stereotype.Service;
import com.entertainment.booking.repository.EntertainmentRepository;
import com.entertainment.booking.model.Entertainment;
import java.util.List;
@Service
public class EntertainmentService {
    private final EntertainmentRepository repo;
    public EntertainmentService(EntertainmentRepository repo){ this.repo = repo; }
    public List<Entertainment> all() { return repo.findAll(); }
    public Entertainment get(Long id) { return repo.findById(id).orElse(null); }
    public Entertainment save(Entertainment e) { return repo.save(e); }
    public void delete(Long id) { repo.deleteById(id); }
}