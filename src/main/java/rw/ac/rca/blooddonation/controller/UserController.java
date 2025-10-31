package rw.ac.rca.blooddonation.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import rw.ac.rca.blooddonation.dto.ApiResponse;
import rw.ac.rca.blooddonation.dto.auth.AdminCreateUserRequest;
import rw.ac.rca.blooddonation.model.auth.User;
import rw.ac.rca.blooddonation.model.enums.RoleType;
import rw.ac.rca.blooddonation.service.UserService;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Page<User>>> getAllUsers(
            @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
        Page<User> users = userService.getAllUsers(pageable);
        return ResponseEntity.ok(ApiResponse.success("Users retrieved successfully", users));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<ApiResponse<User>> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        return ResponseEntity.ok(ApiResponse.success("User found", user));
    }

    @GetMapping("/email/{email}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<User>> getUserByEmail(@PathVariable String email) {
        User user = userService.getUserByEmail(email);
        return ResponseEntity.ok(ApiResponse.success("User found", user));
    }

    @GetMapping("/province/code/{code}")
    @PreAuthorize("hasAnyRole('ADMIN', 'BLOOD_BANK_STAFF')")
    public ResponseEntity<ApiResponse<List<User>>> getUsersByProvinceCode(@PathVariable String code) {
        List<User> users = userService.getUsersByProvinceCode(code);
        return ResponseEntity.ok(ApiResponse.success("Users in province retrieved", users));
    }

    @GetMapping("/province/name/{name}")
    @PreAuthorize("hasAnyRole('ADMIN', 'BLOOD_BANK_STAFF')")
    public ResponseEntity<ApiResponse<List<User>>> getUsersByProvinceName(@PathVariable String name) {
        List<User> users = userService.getUsersByProvinceName(name);
        return ResponseEntity.ok(ApiResponse.success("Users in province retrieved", users));
    }

    @GetMapping("/village/{villageId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'BLOOD_BANK_STAFF')")
    public ResponseEntity<ApiResponse<List<User>>> getUsersByVillage(@PathVariable Long villageId) {
        List<User> users = userService.getUsersByVillage(villageId);
        return ResponseEntity.ok(ApiResponse.success("Users in village retrieved", users));
    }

    @GetMapping("/exists/email/{email}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Boolean>> checkUserExistsByEmail(@PathVariable String email) {
        Boolean exists = userService.existsByEmail(email);
        return ResponseEntity.ok(ApiResponse.success("Check completed", exists));
    }

    @PostMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<User>> createUserWithRoles(
            @Valid @RequestBody AdminCreateUserRequest request) {
        User user = userService.createUserWithRoles(request);
        return ResponseEntity.ok(ApiResponse.success("User created successfully", user));
    }

    @PostMapping("/{userId}/roles/{roleType}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<User>> addRoleToUser(
            @PathVariable Long userId,
            @PathVariable RoleType roleType) {
        User user = userService.addRoleToUser(userId, roleType);
        return ResponseEntity.ok(ApiResponse.success("Role added to user", user));
    }

    @DeleteMapping("/{userId}/roles/{roleType}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<User>> removeRoleFromUser(
            @PathVariable Long userId,
            @PathVariable RoleType roleType) {
        User user = userService.removeRoleFromUser(userId, roleType);
        return ResponseEntity.ok(ApiResponse.success("Role removed from user", user));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok(ApiResponse.success("User deleted successfully", null));
    }
}
