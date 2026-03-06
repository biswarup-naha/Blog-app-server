package com.biswarup.blogapp.services;

import com.biswarup.blogapp.dto.UserDTO;
import com.biswarup.blogapp.model.User;
import com.biswarup.blogapp.repository.UserRepository;
import com.biswarup.blogapp.utils.ResourceNotFoundException;
import com.biswarup.blogapp.utils.UserRole;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {
    private final UserRepository repo;
    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public List<UserDTO> getAllUsers() {
        List<User> users= repo.findAll();
        return users.stream().map(user -> new UserDTO(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getRole(),
                user.getBirthDate(),
                user.getActive(),
                user.getLastLogin(),
                user.getCreatedAt(),
                user.getUpdatedAt()
        )).toList();
    }

    public UserDTO getUserById(Long id) {
        User user = repo.findById(id).orElse(null);
        if (user == null) return null;
        return new UserDTO(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getRole(),
                user.getBirthDate(),
                user.getActive(),
                user.getLastLogin(),
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }

    public UserDTO createUser(@NonNull User user) {
        if(user.getRole()== UserRole.admin){
            user.setActive(true);
        }
        repo.save(user);
        return new UserDTO(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getRole(),
                user.getBirthDate(),
                user.getActive(),
                user.getLastLogin(),
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }

    public UserDTO updateUser(Long id, User user) {
        User existing = repo.findById(id).orElse(null);
        if(existing == null) throw new ResourceNotFoundException("User not found");
        repo.save(user);
        return new UserDTO(                user.getId(),
                 user.getFirstName(),
                 user.getLastName(),
                 user.getEmail(),
                 user.getRole(),
                 user.getBirthDate(),
                 user.getActive(),
                 user.getLastLogin(),
                 user.getCreatedAt(),
                 user.getUpdatedAt()
        );
    }

    public void hardDeleteUser(Long id) {
        repo.deleteById(id);
    }

    public void softDeleteUser(Long id) {
        User deletedUser = repo.findById(id).orElseThrow(()->new ResourceNotFoundException("User not found"));
        deletedUser.setActive(false);
    }
}
