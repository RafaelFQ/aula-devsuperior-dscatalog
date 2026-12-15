package org.auladevsuperior.dscatalog.dto;

import org.auladevsuperior.dscatalog.services.validation.UserInsertValid;

@UserInsertValid
public class UserInsertDTO extends UserDTO {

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
