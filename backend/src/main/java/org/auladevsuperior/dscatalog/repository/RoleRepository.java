package org.auladevsuperior.dscatalog.repository;

import org.auladevsuperior.dscatalog.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

   Role findByAuthority(String authority);

}
