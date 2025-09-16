package MovieReservation.movieReservation.controller;

import MovieReservation.movieReservation.model.Role;
import MovieReservation.movieReservation.repository.RoleRepo;
import MovieReservation.movieReservation.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/role")
public class RoleController {

    private final RoleService roleService;

    @PostMapping("/add-admin/{user-id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> addAdmin(@PathVariable("user-id") Long userId) {

        roleService.addAdmin(userId);
        return ResponseEntity.ok().build();
    }
}
