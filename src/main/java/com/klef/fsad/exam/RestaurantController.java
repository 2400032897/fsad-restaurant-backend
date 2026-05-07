package com.klef.fsad.exam;

import com.klef.fsad.exam.Restaurant.Status;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Map;

/**
 * REST endpoints that the frontend calls.
 */
@RestController
@RequestMapping("/api/restaurants")
@CrossOrigin
public class RestaurantController {

    private final RestaurantService restaurantService;

    public RestaurantController(RestaurantService restaurantService) {
        this.restaurantService = restaurantService;
    }

    /**
     * Insert a new Restaurant using persistent objects.
     */
    @PostMapping("/insert")
    public ResponseEntity<?> insert(@RequestBody Map<String, String> body) {
        String name = body.getOrDefault("name", "HQL Grill");
        String location = body.getOrDefault("location", "Downtown");
        Status status = Status.valueOf(body.getOrDefault("status", "ACTIVE"));
        LocalDate date = LocalDate.parse(body.getOrDefault("date", LocalDate.now().toString()));

        Restaurant created = restaurantService.insert(name, date, status, location);
        return new ResponseEntity<>(Map.of(
                "message", "Inserted successfully",
                "id", created.getId(),
                "name", created.getName(),
                "status", created.getStatus().name()
        ), HttpStatus.OK);
    }

    /**
     * Execute HQL update using named parameters:
     * Update name and status where id = :id
     */
    @PostMapping("/update")
    public ResponseEntity<?> update(@RequestBody Map<String, String> body) {
        Long id = Long.parseLong(body.get("id"));
        String newName = body.get("name");
        Status newStatus = Status.valueOf(body.get("status"));

        int updated = restaurantService.updateNameAndStatusByIdHql(id, newName, newStatus);
        return new ResponseEntity<>(Map.of(
                "message", updated > 0 ? "HQL update successful" : "No rows updated (invalid id?)",
                "rowsUpdated", updated
        ), HttpStatus.OK);
    }
}

