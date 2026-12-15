package org.auladevsuperior.dscatalog.services.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.auladevsuperior.dscatalog.controllers.exception.FieldMessage;
import org.auladevsuperior.dscatalog.dto.UserInsertDTO;
import org.auladevsuperior.dscatalog.entities.User;
import org.auladevsuperior.dscatalog.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;

public class UserInsertValidator implements ConstraintValidator<UserInsertValid, UserInsertDTO> {

   @Autowired
   private UserRepository repository;

   @Override
   public void initialize(UserInsertValid ann) {
   }

   @Override
   public boolean isValid(UserInsertDTO dto, ConstraintValidatorContext context) {

      List<FieldMessage> list = new ArrayList<>();

      User user = repository.findByEmail(dto.getEmail());

      if(user != null){
         list.add(new FieldMessage("email.", "Email já existe"));
      }

      for (FieldMessage e : list) {
         context.disableDefaultConstraintViolation();
         context.buildConstraintViolationWithTemplate(e.getMessage()).addPropertyNode(e.getFieldName())
               .addConstraintViolation();
      }
      return list.isEmpty();
   }
}
