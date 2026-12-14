package fr.ms.insa.ReplenishmentService;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/replenishments")
public class ReplenishmentController {

    private final ReplenishmentService service;

    public ReplenishmentController(ReplenishmentService service) {
        this.service = service;
    }

    @GetMapping
    public List<Replenishment> getAllRequests() {
        return service.getAllRequests();
    }

    @PostMapping
    public Replenishment addRequest(@RequestBody Replenishment request) {
        if (request.getRequestedQuantity() <= 0) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Quantity must be positive");
        }
        return service.addRequest(request);
    }

    @PutMapping("/{id}/complete")
    public Replenishment completeRequest(@PathVariable Long id) {
        Replenishment request = service.completeRequest(id);

        if (request == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        return request;
    }

    @DeleteMapping("/{id}")
    public void deleteRequest(@PathVariable Long id) {
        if (!service.deleteRequest(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }
}