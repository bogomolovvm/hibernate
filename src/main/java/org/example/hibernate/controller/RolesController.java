package org.example.hibernate.controller;

import jakarta.annotation.security.RolesAllowed;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RolesController {

    @GetMapping("/roles/read")
    @Secured("ROLE_READ")
    public ResponseEntity<?> readOnly() {
        return ResponseEntity.ok("Read only controller");
    }


    @GetMapping("/roles/write")
    @RolesAllowed("ROLE_WRITE")
    public ResponseEntity<?> writeOnly() {
        return ResponseEntity.ok("Write only controller");
    }

    @GetMapping("/roles/write-delete")
    @PreAuthorize("hasRole('ROLE_WRITE') or hasRole('ROLE_DELETE')")
    public ResponseEntity<?> writeOrDelete() {
        return ResponseEntity.ok("Write or delete controller");
    }

    @GetMapping("/roles/by-username")
    public ResponseEntity<?> username(@RequestParam String username) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth != null && !(auth instanceof AnonymousAuthenticationToken) && auth.isAuthenticated()) {
            String usernameFromContext = auth.getName();
            if (username.equals(usernameFromContext)) {

                return ResponseEntity.ok(usernameFromContext);
            }
        }
        return ResponseEntity.badRequest().build();
    }
}
