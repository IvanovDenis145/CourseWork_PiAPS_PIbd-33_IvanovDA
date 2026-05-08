package org.example.API;

import org.example.Config.Constants;
import org.example.Entities.UserEntity;
import org.example.Service.ChangePasswordRq;
import org.example.Service.UserRq;
import org.example.Service.UserRs;
import org.example.Service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping(Constants.API_URL + "/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserRs> getAll() {
        return userService.getAll().stream().map(UserRs::from).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public UserRs get(@PathVariable UUID id) {
        return UserRs.from(userService.getEntity(id));
    }

    @PostMapping
    public UserRs create(@RequestBody @Valid UserRq rq) {
        UserEntity user = userService.create(rq.username(), rq.email(), rq.password(), rq.role());
        return UserRs.from(user);
    }

    @PutMapping("/{id}")
    public UserRs update(@PathVariable UUID id, @RequestBody @Valid UserRq rq) {
        UserEntity user = userService.update(id, rq.username(), rq.email(), rq.role(), rq.enabled());
        return UserRs.from(user);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        userService.delete(id);
    }

    @PatchMapping("/{id}/change-password")
    public void changePassword(@PathVariable UUID id, @RequestBody @Valid ChangePasswordRq rq) {
        userService.changePassword(id, rq.newPassword());
    }
}