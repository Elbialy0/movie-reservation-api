package MovieReservation.movieReservation.service;

import MovieReservation.movieReservation.exceptions.UsernameNotFoundException;
import MovieReservation.movieReservation.model.Role;
import MovieReservation.movieReservation.model.User;
import MovieReservation.movieReservation.repository.RoleRepo;
import MovieReservation.movieReservation.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleService {
    private final RoleRepo roleRepo;
    private final UserRepo userRepo;

    public void addAdmin(Long userId) {
        User user = userRepo.findById(userId).orElseThrow(()->
                new UsernameNotFoundException("User not found"));
        List<Role> roles = user.getRoles();
        roles.add(roleRepo.findById(2L).get());
        user.setRoles(roles);

    }
}
