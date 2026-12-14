package fr.ms.insa.ReplenishmentService;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ReplenishmentService {

    private final ReplenishmentRepository repository;

    public ReplenishmentService(ReplenishmentRepository repository) {
        this.repository = repository;
    }

    public List<Replenishment> getAllRequests() {
        return repository.findAll();
    }

    public Replenishment addRequest(Replenishment request) {
        request.setId(null);
        request.setStatus("PENDING");
        return repository.save(request);
    }

    public Replenishment completeRequest(Long id) {
        Replenishment request = repository.findById(id).orElse(null);

        if (request == null) {
            return null;
        }

        request.setStatus("COMPLETED");
        return repository.save(request);
    }

    public boolean deleteRequest(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }
}