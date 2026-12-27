package org.auladevsuperior.dscatalog.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.auladevsuperior.dscatalog.services.validation.UserInsertValid;

@UserInsertValid
public class UserInsertDTO extends UserDTO {

   @NotBlank(message = "Campo obrigatório")
   @Size(min = 8, message = "Deve ter no mínimo 8 caracteres")
   private String password;

   public UserInsertDTO() {
      super();
   }

   public String getPassword() {
      return password;
   }

   public void setPassword(String password) {
      this.password = password;
   }
}
