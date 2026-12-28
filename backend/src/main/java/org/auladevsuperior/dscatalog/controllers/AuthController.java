package org.auladevsuperior.dscatalog.controllers;

import jakarta.validation.Valid;
import org.auladevsuperior.dscatalog.dto.*;
import org.auladevsuperior.dscatalog.services.AuthService;
import org.auladevsuperior.dscatalog.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping(value = "/auth")
public class AuthController {

   @Autowired
   private AuthService authService;

   @PostMapping(value = "/recover-token")
   public ResponseEntity<Void> createRecoverToken(@Valid @RequestBody EmailDTO body){
      authService.createRecoverToken(body);
      return ResponseEntity.noContent().build();
   }

   @PutMapping(value = "/new-password")
   public ResponseEntity<Void> saveNewPassword(@Valid @RequestBody NewPasswordDTO body){
      authService.saveNewPassword(body);
      return ResponseEntity.noContent().build();
   }
}
